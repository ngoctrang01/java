package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.ProductArtHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductArtService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 部位信息表
 *
 * @author popular
 * @date 2025-12-15 16:18:07
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productArt" )
@Tag(description = "productArt" , name = "部位信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductArtController {

    private final  ProductArtService productArtService;

    @Autowired
    private ProductArtHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productArt 部位信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productArt_view')" )
    public R getProductArtPage(@ParameterObject Page page,@ParameterObject ProductArtEntity productArt) {
        LambdaQueryWrapper<ProductArtEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StrUtil.isNotBlank(productArt.getArtCode()),ProductArtEntity::getArtCode, productArt.getArtCode());
        wrapper.like(StrUtil.isNotBlank(productArt.getArtName()),ProductArtEntity::getArtName, productArt.getArtName());
        wrapper.eq(StrUtil.isNotBlank(productArt.getEnabled()),ProductArtEntity::getEnabled, productArt.getEnabled());
        wrapper.eq(null !=productArt.getBrandId(),ProductArtEntity::getBrandId, productArt.getBrandId());
        wrapper.like(StrUtil.isNotBlank(productArt.getDescription()),ProductArtEntity::getDescription, productArt.getDescription());
        wrapper.like(StrUtil.isNotBlank(productArt.getDescription2()),ProductArtEntity::getDescription2, productArt.getDescription2());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,ProductArtEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(ProductArtEntity::getCreateTime);
        return R.ok(productArtService.page(page, wrapper));
    }


    /**
     * 通过id查询部位信息表
     * @param artId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{artId}" )
    @PreAuthorize("@pms.hasPermission('mom_productArt_view')" )
    public R getById(@PathVariable("artId" ) Long artId) {
        return R.ok(productArtService.getById(artId));
    }

    /**
     * 新增部位信息表
     * @param productArt 部位信息表
     * @return R
     */
    @Operation(summary = "新增部位信息表" , description = "新增部位信息表" )
    @SysLog("新增部位信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productArt_add')" )
    public R save(@RequestBody ProductArtEntity productArt) {
        if(StringUtils.isEmpty(productArt.getArtCode())){
            Map map = I18Utils.getMessageI18Info("exception_art_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductArtEntity queryModel = new ProductArtEntity();
        queryModel.setArtCode(productArt.getArtCode());
        queryModel.setArtId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductArtEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductArtEntity> list = productArtService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_brand_002");
            return R.failed(map);
        }

        productArt.setArtId(null);
        productArt.setTenantId(user.getTenantId());
        productArt.setDeptId(user.getDeptId());
        productArt.setCreateBy(user.getUsername());
        productArt.setCreateTime(LocalDateTime.now());
        productArtService.save(productArt);
        ProductArtHtEntity htEntity = new ProductArtHtEntity();
        BeanUtils.copyProperties(productArt,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改部位信息表
     * @param productArt 部位信息表
     * @return R
     */
    @Operation(summary = "修改部位信息表" , description = "修改部位信息表" )
    @SysLog("修改部位信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productArt_edit')" )
    public R updateById(@RequestBody ProductArtEntity productArt) {
        PopularUser user = SecurityUtils.getUser();
        productArt.setUpdateBy(user.getUsername());
        productArt.setUpdateTime(LocalDateTime.now());
        ProductArtHtEntity htEntity = new ProductArtHtEntity();
        BeanUtils.copyProperties(productArt,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productArtService.updateById(productArt));
    }

    /**
     * 通过id删除部位信息表
     * @param ids artId列表
     * @return R
     */
    @Operation(summary = "通过id删除部位信息表" , description = "通过id删除部位信息表" )
    @SysLog("通过id删除部位信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productArt_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productArtService.removeBatchByIds(CollUtil.toList(ids)));
    }


    @GetMapping("/getArtList")
    public List getArtList(@RequestParam("artName") Object artName) {
        PopularUser user = SecurityUtils.getUser();
        ProductArtEntity brandEntity = new ProductArtEntity();
        brandEntity.setTenantId(user.getTenantId());
        QueryWrapper<ProductArtEntity> wrapper = Wrappers.query(brandEntity);
        wrapper.last("ORDER BY create_time desc  OFFSET 0 ROWS     FETCH NEXT 1000 ROWS ONLY");
        List<Map<String, Object>> list = new ArrayList<>();
        if(null !=artName && !"".equals(artName)){
            wrapper.like("art_name",artName).or().like("art_code",artName);
            if(artName.toString().matches("\\d+")){
                wrapper.or().eq("art_id",Long.parseLong(artName.toString()));
            }
        }

        list.addAll(productArtService.listMaps(wrapper));
        return list;
    }

    /**
     * 导出excel 表格
     * @param productArt 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productArt_export')" )
    public List<ProductArtEntity> export(ProductArtEntity productArt) {
        return productArtService.list(Wrappers.query(productArt));
    }
}