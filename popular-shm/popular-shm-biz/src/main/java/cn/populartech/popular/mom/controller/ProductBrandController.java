package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.ProductBrandHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductBrandService;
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
 * 品牌信息表
 *
 * @author popular
 * @date 2025-12-11 15:48:27
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productBrand" )
@Tag(description = "productBrand" , name = "品牌信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductBrandController {

    private final  ProductBrandService productBrandService;

    @Autowired
    private ProductBrandHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productBrand 品牌信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productBrand_view')" )
    public R getProductBrandPage(@ParameterObject Page page,@ParameterObject ProductBrandEntity productBrand) {
        LambdaQueryWrapper<ProductBrandEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StrUtil.isNotBlank(productBrand.getBrandName()),ProductBrandEntity::getBrandName, productBrand.getBrandName());
        wrapper.like(StrUtil.isNotBlank(productBrand.getBrandCode()),ProductBrandEntity::getBrandCode, productBrand.getBrandCode());
        wrapper.eq(StrUtil.isNotBlank(productBrand.getEnabled()),ProductBrandEntity::getEnabled, productBrand.getEnabled());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,ProductBrandEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(ProductBrandEntity::getCreateTime);
        return R.ok(productBrandService.page(page, wrapper));
    }


    /**
     * 通过id查询品牌信息表
     * @param brandId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{brandId}" )
    @PreAuthorize("@pms.hasPermission('mom_productBrand_view')" )
    public R getById(@PathVariable("brandId" ) Long brandId) {
        return R.ok(productBrandService.getById(brandId));
    }

    /**
     * 新增品牌信息表
     * @param productBrand 品牌信息表
     * @return R
     */
    @Operation(summary = "新增品牌信息表" , description = "新增品牌信息表" )
    @SysLog("新增品牌信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrand_add')" )
    public R save(@RequestBody ProductBrandEntity productBrand) {
        if(StringUtils.isEmpty(productBrand.getBrandCode())){
            Map map = I18Utils.getMessageI18Info("exception_brand_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductBrandEntity queryModel = new ProductBrandEntity();
        queryModel.setBrandCode(productBrand.getBrandCode());
        queryModel.setBrandId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductBrandEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductBrandEntity> list = productBrandService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_brand_002");
            return R.failed(map);
        }

        productBrand.setBrandId(null);
        productBrand.setTenantId(user.getTenantId());
        productBrand.setDeptId(user.getDeptId());
        productBrand.setCreateBy(user.getUsername());
        productBrand.setCreateTime(LocalDateTime.now());
        productBrandService.save(productBrand);
        ProductBrandHtEntity htEntity = new ProductBrandHtEntity();
        BeanUtils.copyProperties(productBrand,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改品牌信息表
     * @param productBrand 品牌信息表
     * @return R
     */
    @Operation(summary = "修改品牌信息表" , description = "修改品牌信息表" )
    @SysLog("修改品牌信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrand_edit')" )
    public R updateById(@RequestBody ProductBrandEntity productBrand) {
        PopularUser user = SecurityUtils.getUser();
        productBrand.setUpdateBy(user.getUsername());
        productBrand.setUpdateTime(LocalDateTime.now());
        ProductBrandHtEntity htEntity = new ProductBrandHtEntity();
        BeanUtils.copyProperties(productBrand,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productBrandService.updateById(productBrand));
    }

    /**
     * 通过id删除品牌信息表
     * @param ids brandId列表
     * @return R
     */
    @Operation(summary = "通过id删除品牌信息表" , description = "通过id删除品牌信息表" )
    @SysLog("通过id删除品牌信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrand_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productBrandService.removeBatchByIds(CollUtil.toList(ids)));
    }


    @GetMapping("/getBrandList")
    public List getBrandList(@RequestParam("brandName") Object brandName) {
        PopularUser user = SecurityUtils.getUser();
        ProductBrandEntity brandEntity = new ProductBrandEntity();
        brandEntity.setTenantId(user.getTenantId());
        QueryWrapper<ProductBrandEntity> wrapper = Wrappers.query(brandEntity);
        //wrapper.last("limit 100");
        List<Map<String, Object>> list = new ArrayList<>();
        if(null !=brandName){
            wrapper.like("brand_code",brandName).or().like("brand_name",brandName);
        }
        list.addAll(productBrandService.listMaps(wrapper));
        return list;
    }

    /**
     * 导出excel 表格
     * @param productBrand 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productBrand_export')" )
    public List<ProductBrandEntity> export(ProductBrandEntity productBrand) {
        return productBrandService.list(Wrappers.query(productBrand));
    }
}