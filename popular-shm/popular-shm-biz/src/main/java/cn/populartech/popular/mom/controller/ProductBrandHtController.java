package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.ProductBrandHtEntity;
import cn.populartech.popular.mom.service.ProductBrandHtService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 品牌历史记录
 *
 * @author popular
 * @date 2025-12-11 15:55:47
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productBrandHt" )
@Tag(description = "productBrandHt" , name = "品牌历史记录管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductBrandHtController {

    private final  ProductBrandHtService productBrandHtService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productBrandHt 品牌历史记录
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_view')" )
    public R getProductBrandHtPage(@ParameterObject Page page,@ParameterObject ProductBrandHtEntity productBrandHt) {
        LambdaQueryWrapper<ProductBrandHtEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(productBrandHtService.page(page, wrapper));
    }


    /**
     * 通过id查询品牌历史记录
     * @param brandId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{brandId}" )
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_view')" )
    public R getById(@PathVariable("brandId" ) Long brandId) {
        return R.ok(productBrandHtService.getById(brandId));
    }

    /**
     * 新增品牌历史记录
     * @param productBrandHt 品牌历史记录
     * @return R
     */
    @Operation(summary = "新增品牌历史记录" , description = "新增品牌历史记录" )
    @SysLog("新增品牌历史记录" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_add')" )
    public R save(@RequestBody ProductBrandHtEntity productBrandHt) {
        return R.ok(productBrandHtService.save(productBrandHt));
    }

    /**
     * 修改品牌历史记录
     * @param productBrandHt 品牌历史记录
     * @return R
     */
    @Operation(summary = "修改品牌历史记录" , description = "修改品牌历史记录" )
    @SysLog("修改品牌历史记录" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_edit')" )
    public R updateById(@RequestBody ProductBrandHtEntity productBrandHt) {
        return R.ok(productBrandHtService.updateById(productBrandHt));
    }

    /**
     * 通过id删除品牌历史记录
     * @param ids brandId列表
     * @return R
     */
    @Operation(summary = "通过id删除品牌历史记录" , description = "通过id删除品牌历史记录" )
    @SysLog("通过id删除品牌历史记录" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productBrandHtService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param productBrandHt 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productBrandHt_export')" )
    public List<ProductBrandHtEntity> export(ProductBrandHtEntity productBrandHt) {
        return productBrandHtService.list(Wrappers.query(productBrandHt));
    }
}