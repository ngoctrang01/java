package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.ProductRecipeDetailHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductRecipeDetailService;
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
import java.util.List;
import java.util.Map;

/**
 * 配方表详情
 *
 * @author popular
 * @date 2025-12-15 20:55:42
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productRecipeDetail" )
@Tag(description = "productRecipeDetail" , name = "配方表详情管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductRecipeDetailController {

    private final  ProductRecipeDetailService productRecipeDetailService;

    @Autowired
    private ProductRecipeDetailHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productRecipeDetail 配方表详情
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_view')" )
    public R getProductRecipeDetailPage(@ParameterObject Page page,@ParameterObject ProductRecipeDetailEntity productRecipeDetail) {
        LambdaQueryWrapper<ProductRecipeDetailEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(null !=productRecipeDetail.getRecipeId(),ProductRecipeDetailEntity::getRecipeId, productRecipeDetail.getRecipeId());
        wrapper.orderByDesc(ProductRecipeDetailEntity::getCreateTime);
        return R.ok(productRecipeDetailService.page(page, wrapper));
    }


    /**
     * 通过id查询配方表详情
     * @param detailId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{detailId}" )
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_view')" )
    public R getById(@PathVariable("detailId" ) Long detailId) {
        return R.ok(productRecipeDetailService.getById(detailId));
    }

    /**
     * 新增配方表详情
     * @param productRecipeDetail 配方表详情
     * @return R
     */
    @Operation(summary = "新增配方表详情" , description = "新增配方表详情" )
    @SysLog("新增配方表详情" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_add')" )
    public R save(@RequestBody ProductRecipeDetailEntity productRecipeDetail) {
        PopularUser user = SecurityUtils.getUser();
        ProductRecipeDetailEntity queryModel = new ProductRecipeDetailEntity();
        queryModel.setRecipeId(productRecipeDetail.getRecipeId());
        queryModel.setItemPartId(productRecipeDetail.getItemPartId());
        QueryWrapper<ProductRecipeDetailEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductRecipeDetailEntity> list = productRecipeDetailService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_RecipeDetail_001");
            return R.failed(map);
        }
        productRecipeDetail.setDetailId(null);
        productRecipeDetail.setCreateBy(user.getUsername());
        productRecipeDetail.setCreateTime(LocalDateTime.now());
        productRecipeDetailService.save(productRecipeDetail);
        ProductRecipeDetailHtEntity htEntity = new ProductRecipeDetailHtEntity();
        BeanUtils.copyProperties(productRecipeDetail,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改配方表详情
     * @param productRecipeDetail 配方表详情
     * @return R
     */
    @Operation(summary = "修改配方表详情" , description = "修改配方表详情" )
    @SysLog("修改配方表详情" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_edit')" )
    public R updateById(@RequestBody ProductRecipeDetailEntity productRecipeDetail) {
        PopularUser user = SecurityUtils.getUser();
        productRecipeDetail.setUpdateBy(user.getUsername());
        productRecipeDetail.setUpdateTime(LocalDateTime.now());
        ProductRecipeDetailHtEntity htEntity = new ProductRecipeDetailHtEntity();
        BeanUtils.copyProperties(productRecipeDetail,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productRecipeDetailService.updateById(productRecipeDetail));
    }

    /**
     * 通过id删除配方表详情
     * @param ids detailId列表
     * @return R
     */
    @Operation(summary = "通过id删除配方表详情" , description = "通过id删除配方表详情" )
    @SysLog("通过id删除配方表详情" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productRecipeDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param productRecipeDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productRecipeDetail_export')" )
    public List<ProductRecipeDetailEntity> export(ProductRecipeDetailEntity productRecipeDetail) {
        return productRecipeDetailService.list(Wrappers.query(productRecipeDetail));
    }


}