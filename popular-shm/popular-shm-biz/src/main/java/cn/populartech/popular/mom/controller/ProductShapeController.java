package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.ProductShapeHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductShapeService;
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
 * 型体信息表
 *
 * @author popular
 * @date 2025-12-15 10:58:43
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productShape" )
@Tag(description = "productShape" , name = "型体信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductShapeController {

    private final  ProductShapeService productShapeService;
    @Autowired
    private ProductShapeHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productShape 型体信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productShape_view')" )
    public R getProductShapePage(@ParameterObject Page page,@ParameterObject ProductShapeEntity productShape) {
        return R.ok(productShapeService.getProductShapePage(page, productShape));
    }


    /**
     * 通过id查询型体信息表
     * @param shapeId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{shapeId}" )
    @PreAuthorize("@pms.hasPermission('mom_productShape_view')" )
    public R getById(@PathVariable("shapeId" ) Long shapeId) {
        return R.ok(productShapeService.getById(shapeId));
    }

    /**
     * 新增型体信息表
     * @param productShape 型体信息表
     * @return R
     */
    @Operation(summary = "新增型体信息表" , description = "新增型体信息表" )
    @SysLog("新增型体信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productShape_add')" )
    public R save(@RequestBody ProductShapeEntity productShape) {
        if(StringUtils.isEmpty(productShape.getShapeCode())){
            Map map = I18Utils.getMessageI18Info("exception_shape_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductShapeEntity queryModel = new ProductShapeEntity();
        queryModel.setShapeCode(productShape.getShapeCode());
        queryModel.setShapeId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductShapeEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductShapeEntity> list = productShapeService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_shape_002");
            return R.failed(map);
        }
        productShape.setShapeId(null);
        productShape.setTenantId(user.getTenantId());
        productShape.setDeptId(user.getDeptId());
        productShape.setCreateBy(user.getUsername());
        productShape.setCreateTime(LocalDateTime.now());
        productShapeService.save(productShape);
        ProductShapeHtEntity htEntity = new ProductShapeHtEntity();
        BeanUtils.copyProperties(productShape,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改型体信息表
     * @param productShape 型体信息表
     * @return R
     */
    @Operation(summary = "修改型体信息表" , description = "修改型体信息表" )
    @SysLog("修改型体信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productShape_edit')" )
    public R updateById(@RequestBody ProductShapeEntity productShape) {
        PopularUser user = SecurityUtils.getUser();
        productShape.setUpdateBy(user.getUsername());
        productShape.setUpdateTime(LocalDateTime.now());
        ProductShapeHtEntity htEntity = new ProductShapeHtEntity();
        BeanUtils.copyProperties(productShape,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productShapeService.updateById(productShape));
    }


    @GetMapping("/getShapeList")
    public List getArtList(@RequestParam("shapeName") Object shapeName) {
        PopularUser user = SecurityUtils.getUser();
        ProductShapeEntity brandEntity = new ProductShapeEntity();
        brandEntity.setTenantId(user.getTenantId());
        brandEntity.setLossNumber(null);
        QueryWrapper<ProductShapeEntity> wrapper = Wrappers.query(brandEntity);
        List<Map<String, Object>> list = new ArrayList<>();
        if(null !=shapeName){
            wrapper.like("shape_code",shapeName).or().like("shape_name",shapeName);
        }
        list.addAll(productShapeService.listMaps(wrapper));
        return list;
    }

    @GetMapping("/getShapeListByBrandId")
    public List getShapeListByBrandId(@RequestParam("brandId") Object brandId) {
        PopularUser user = SecurityUtils.getUser();
        ProductShapeEntity brandEntity = new ProductShapeEntity();
        brandEntity.setTenantId(user.getTenantId());
        QueryWrapper<ProductShapeEntity> wrapper = Wrappers.query(brandEntity);
        if(null !=brandId){
            wrapper.eq("shape_id",brandId).or().eq("brand_id",brandId);
        }
        return  productShapeService.list(wrapper);
    }


    /**
     * 通过id删除型体信息表
     * @param ids shapeId列表
     * @return R
     */
    @Operation(summary = "通过id删除型体信息表" , description = "通过id删除型体信息表" )
    @SysLog("通过id删除型体信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productShape_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productShapeService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param productShape 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productShape_export')" )
    public List<ProductShapeEntity> export(ProductShapeEntity productShape) {
        return productShapeService.list(Wrappers.query(productShape));
    }
}