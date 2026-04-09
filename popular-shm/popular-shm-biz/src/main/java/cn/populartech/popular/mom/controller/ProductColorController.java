package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.ProductColorHtService;
import cn.populartech.popular.mom.service.ProductShapeService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductColorService;
import org.checkerframework.checker.units.qual.A;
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
 * 颜色信息表
 *
 * @author popular
 * @date 2025-12-15 15:41:25
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productColor" )
@Tag(description = "productColor" , name = "颜色信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductColorController {

    private final  ProductColorService productColorService;

    @Autowired
    private ProductColorHtService htService;

    @Autowired
    private ProductShapeService shapeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productColor 颜色信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productColor_view')" )
    public R getProductColorPage(@ParameterObject Page page,@ParameterObject ProductColorEntity productColor) {
        LambdaQueryWrapper<ProductColorEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StrUtil.isNotBlank(productColor.getColorCode()),ProductColorEntity::getColorCode, productColor.getColorCode());
        wrapper.eq(StrUtil.isNotBlank(productColor.getEnabled()),ProductColorEntity::getEnabled, productColor.getEnabled());
        wrapper.eq(StrUtil.isNotBlank(productColor.getColorName()),ProductColorEntity::getColorName, productColor.getColorName());
        wrapper.eq(null !=productColor.getBrandId(),ProductColorEntity::getBrandId, productColor.getBrandId());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,ProductColorEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(ProductColorEntity::getCreateTime);
        return R.ok(productColorService.page(page, wrapper));
    }


    /**
     * 通过id查询颜色信息表
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_productColor_view')" )
    public R getById(@PathVariable("id" ) Long id) {
        return R.ok(productColorService.getById(id));
    }


    @GetMapping("/getColorList")
    public List getColorList(@RequestParam("colorName") Object colorName) {
        PopularUser user = SecurityUtils.getUser();
        ProductColorEntity brandEntity = new ProductColorEntity();
        brandEntity.setTenantId(user.getTenantId());
        QueryWrapper<ProductColorEntity> wrapper = Wrappers.query(brandEntity);
        wrapper.last("ORDER BY create_time desc  OFFSET 0 ROWS     FETCH NEXT 1000 ROWS ONLY");
        List<Map<String, Object>> list = new ArrayList<>();
        if(null !=colorName&& !"".equals(colorName)){
            wrapper.like("color_code",colorName).or().like("color_name",colorName);
            if(colorName.toString().matches("\\d+")){
                wrapper.or().eq("color_id",Long.parseLong(colorName.toString()));
            }
        }
        list.addAll(productColorService.listMaps(wrapper));
        return list;
    }


    @GetMapping("/getColorListByShapeId")
    public R getColorListByShapeId(@ParameterObject ProductShapeEntity shapeEntity) {
        PopularUser user = SecurityUtils.getUser();
        LambdaQueryWrapper<ProductShapeEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(null !=shapeEntity.getShapeId(),ProductShapeEntity::getShapeId, shapeEntity.getShapeId());
        wrapper.eq(StrUtil.isNotBlank(shapeEntity.getEnabled()),ProductShapeEntity::getEnabled, "Y");
        wrapper.orderByDesc(ProductShapeEntity::getCreateTime);
        List<ProductShapeEntity> list = shapeService.list(wrapper);

        if(null != list && list.size()>0){
            Long brandId= list.get(0).getBrandId();
            LambdaQueryWrapper<ProductColorEntity> wrapper1 = Wrappers.lambdaQuery();
            wrapper1.eq(null !=brandId,ProductColorEntity::getBrandId, brandId);
            wrapper1.eq(true,ProductColorEntity::getEnabled, "Y");
            wrapper1.orderByAsc(ProductColorEntity::getCreateTime);
            List<ProductColorEntity> colorList =  productColorService.list(wrapper1);
            return R.ok(colorList);
        }else{
            Map map = I18Utils.getMessageI18Info("exception_size_003");
            return R.failed(map);
        }
    }



    /**
     * 新增颜色信息表
     * @param productColor 颜色信息表
     * @return R
     */
    @Operation(summary = "新增颜色信息表" , description = "新增颜色信息表" )
    @SysLog("新增颜色信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productColor_add')" )
    public R save(@RequestBody ProductColorEntity productColor) {
        if(StringUtils.isEmpty(productColor.getColorCode())){
            Map map = I18Utils.getMessageI18Info("exception_color_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductColorEntity queryModel = new ProductColorEntity();
        queryModel.setColorCode(productColor.getColorCode());
        queryModel.setBrandId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductColorEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductColorEntity> list = productColorService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_color_002");
            return R.failed(map);
        }

        productColor.setColorId(null);
        productColor.setTenantId(user.getTenantId());
        productColor.setDeptId(user.getDeptId());
        productColor.setCreateBy(user.getUsername());
        productColor.setCreateTime(LocalDateTime.now());
        productColorService.save(productColor);
        ProductColorHtEntity htEntity = new ProductColorHtEntity();
        BeanUtils.copyProperties(productColor,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改颜色信息表
     * @param productColor 颜色信息表
     * @return R
     */
    @Operation(summary = "修改颜色信息表" , description = "修改颜色信息表" )
    @SysLog("修改颜色信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productColor_edit')" )
    public R updateById(@RequestBody ProductColorEntity productColor) {
        PopularUser user = SecurityUtils.getUser();
        productColor.setUpdateBy(user.getUsername());
        productColor.setUpdateTime(LocalDateTime.now());
        ProductColorHtEntity htEntity = new ProductColorHtEntity();
        BeanUtils.copyProperties(productColor,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productColorService.updateById(productColor));
    }

    /**
     * 通过id删除颜色信息表
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除颜色信息表" , description = "通过id删除颜色信息表" )
    @SysLog("通过id删除颜色信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productColor_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productColorService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param productColor 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productColor_export')" )
    public List<ProductColorEntity> export(ProductColorEntity productColor) {
        return productColorService.list(Wrappers.query(productColor));
    }
}