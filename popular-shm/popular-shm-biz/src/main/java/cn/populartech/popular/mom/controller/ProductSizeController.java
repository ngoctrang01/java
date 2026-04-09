package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.ProductShapeEntity;
import cn.populartech.popular.mom.entity.ProductShapeHtEntity;
import cn.populartech.popular.mom.entity.ProductSizeHtEntity;
import cn.populartech.popular.mom.service.ProductShapeService;
import cn.populartech.popular.mom.service.ProductSizeHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.ProductSizeEntity;
import cn.populartech.popular.mom.service.ProductSizeService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 尺码信息表
 *
 * @author popular
 * @date 2025-12-15 14:57:58
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productSize" )
@Tag(description = "productSize" , name = "尺码信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductSizeController {

    private final  ProductSizeService productSizeService;

    @Autowired
    private ProductSizeHtService htService;
    @Autowired
    private ProductShapeService shapeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productSize 尺码信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productSize_view')" )
    public R getProductSizePage(@ParameterObject Page page,@ParameterObject ProductSizeEntity productSize) {
        LambdaQueryWrapper<ProductSizeEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StrUtil.isNotBlank(productSize.getSizeCode()),ProductSizeEntity::getSizeCode, productSize.getSizeCode());
        wrapper.like(StrUtil.isNotBlank(productSize.getSizeName()),ProductSizeEntity::getSizeName, productSize.getSizeName());
        wrapper.eq(null !=productSize.getBrandId(),ProductSizeEntity::getBrandId, productSize.getBrandId());
        wrapper.eq(StrUtil.isNotBlank(productSize.getEnabled()),ProductSizeEntity::getEnabled, productSize.getEnabled());
        wrapper.like(StrUtil.isNotBlank(productSize.getDescription()),ProductSizeEntity::getDescription, productSize.getDescription());
        wrapper.like(StrUtil.isNotBlank(productSize.getDescription2()),ProductSizeEntity::getDescription2, productSize.getDescription2());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,ProductSizeEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(ProductSizeEntity::getCreateTime);
        return R.ok(productSizeService.page(page, wrapper));
    }


    /**
     * 通过id查询尺码信息表
     * @param sizeId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{sizeId}" )
    @PreAuthorize("@pms.hasPermission('mom_productSize_view')" )
    public R getById(@PathVariable("sizeId" ) Long sizeId) {
        return R.ok(productSizeService.getById(sizeId));
    }

    /**
     * 新增尺码信息表
     * @param productSize 尺码信息表
     * @return R
     */
    @Operation(summary = "新增尺码信息表" , description = "新增尺码信息表" )
    @SysLog("新增尺码信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productSize_add')" )
    public R save(@RequestBody ProductSizeEntity productSize) {
        if(StringUtils.isEmpty(productSize.getSizeCode())){
            Map map = I18Utils.getMessageI18Info("exception_size_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductSizeEntity queryModel = new ProductSizeEntity();
        queryModel.setSizeCode(productSize.getSizeCode());
        queryModel.setBrandId(productSize.getBrandId());
        queryModel.setSizeId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductSizeEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductSizeEntity> list = productSizeService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_size_002");
            return R.failed(map);
        }
        productSize.setSizeId(null);
        productSize.setTenantId(user.getTenantId());
        productSize.setDeptId(user.getDeptId());
        productSize.setCreateBy(user.getUsername());
        productSize.setCreateTime(LocalDateTime.now());
        productSizeService.save(productSize);
        ProductSizeHtEntity htEntity = new ProductSizeHtEntity();
        BeanUtils.copyProperties(productSize,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改尺码信息表
     * @param productSize 尺码信息表
     * @return R
     */
    @Operation(summary = "修改尺码信息表" , description = "修改尺码信息表" )
    @SysLog("修改尺码信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productSize_edit')" )
    public R updateById(@RequestBody ProductSizeEntity productSize) {
        PopularUser user = SecurityUtils.getUser();
        productSize.setUpdateBy(user.getUsername());
        productSize.setUpdateTime(LocalDateTime.now());
        ProductSizeHtEntity htEntity = new ProductSizeHtEntity();
        BeanUtils.copyProperties(productSize,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productSizeService.updateById(productSize));
    }

    /**
     * 通过id删除尺码信息表
     * @param ids sizeId列表
     * @return R
     */
    @Operation(summary = "通过id删除尺码信息表" , description = "通过id删除尺码信息表" )
    @SysLog("通过id删除尺码信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productSize_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productSizeService.removeBatchByIds(CollUtil.toList(ids)));
    }

    @GetMapping("/getSizeList" )
    public R getSizeList(@ParameterObject ProductSizeEntity productSize) {
        LambdaQueryWrapper<ProductSizeEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(null !=productSize.getBrandId(),ProductSizeEntity::getBrandId, productSize.getBrandId());
        wrapper.eq(StrUtil.isNotBlank(productSize.getEnabled()),ProductSizeEntity::getEnabled, productSize.getEnabled());
        wrapper.like(StrUtil.isNotBlank(productSize.getSizeCode()),ProductSizeEntity::getSizeCode, productSize.getSizeCode());
        wrapper.orderByAsc(ProductSizeEntity::getSort);
        List<ProductSizeEntity> list = productSizeService.list(wrapper);
        return R.ok(list);
    }


    @GetMapping("/getSizeListByShape" )
    public R getSizeListByShape(@ParameterObject ProductShapeEntity shapeEntity) {
        LambdaQueryWrapper<ProductShapeEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(null !=shapeEntity.getShapeId(),ProductShapeEntity::getShapeId, shapeEntity.getShapeId());
        wrapper.eq(StrUtil.isNotBlank(shapeEntity.getEnabled()),ProductShapeEntity::getEnabled, "Y");
        wrapper.orderByDesc(ProductShapeEntity::getCreateTime);
        List<ProductShapeEntity> list = shapeService.list(wrapper);
        if(null != list && list.size()>0){
            Long brandId= list.get(0).getBrandId();
            LambdaQueryWrapper<ProductSizeEntity> wrapper1 = Wrappers.lambdaQuery();
            wrapper1.eq(null !=brandId,ProductSizeEntity::getBrandId, brandId);
            wrapper1.eq(true,ProductSizeEntity::getEnabled, "Y");
            wrapper1.orderByAsc(ProductSizeEntity::getSort);
            List<ProductSizeEntity> sizeList =  productSizeService.list(wrapper1);
            return R.ok(sizeList);
        }else{
            Map map = I18Utils.getMessageI18Info("exception_size_003");
            return R.failed(map);
        }

    }

    @GetMapping("/getSizeListAndShape" )
    public R getSizeListAndShape() {
            return R.ok(productSizeService.getSizeListAndShape());
    }

    /**
     * 导出excel 表格
     * @param productSize 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productSize_export')" )
    public List<ProductSizeEntity> export(ProductSizeEntity productSize) {
        return productSizeService.list(Wrappers.query(productSize));
    }
}