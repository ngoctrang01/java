package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.impl.ProductRecioeInfoHtServiceImpl;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.ProductRecipeInfoService;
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
 * 配方信息表
 *
 * @author popular
 * @date 2025-12-15 20:25:36
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/productRecipeInfo" )
@Tag(description = "productRecipeInfo" , name = "配方信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class ProductRecipeInfoController {

    private final  ProductRecipeInfoService productRecipeInfoService;

    @Autowired
    private ProductRecioeInfoHtServiceImpl htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param productRecipeInfo 配方信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_view')" )
    public R getProductRecipeInfoPage(@ParameterObject Page page,@ParameterObject ProductRecipeInfoEntity productRecipeInfo) {
        LambdaQueryWrapper<ProductRecipeInfoEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StrUtil.isNotBlank(productRecipeInfo.getRecipeCode()),ProductRecipeInfoEntity::getRecipeCode, productRecipeInfo.getRecipeCode());
        wrapper.like(StrUtil.isNotBlank(productRecipeInfo.getRecipeName()),ProductRecipeInfoEntity::getRecipeName, productRecipeInfo.getRecipeName());
        wrapper.eq(StrUtil.isNotBlank(productRecipeInfo.getEnabled()),ProductRecipeInfoEntity::getEnabled, productRecipeInfo.getEnabled());
        wrapper.eq(null !=productRecipeInfo.getBrandId(),ProductRecipeInfoEntity::getBrandId, productRecipeInfo.getBrandId());
        wrapper.eq(null !=productRecipeInfo.getPartId(),ProductRecipeInfoEntity::getPartId, productRecipeInfo.getPartId());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,ProductRecipeInfoEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(ProductRecipeInfoEntity::getCreateTime);
        return R.ok(productRecipeInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询配方信息表
     * @param recipeId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{recipeId}" )
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_view')" )
    public R getById(@PathVariable("recipeId" ) Long recipeId) {
        return R.ok(productRecipeInfoService.getById(recipeId));
    }

    /**
     * 新增配方信息表
     * @param productRecipeInfo 配方信息表
     * @return R
     */
    @Operation(summary = "新增配方信息表" , description = "新增配方信息表" )
    @SysLog("新增配方信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_add')" )
    public R save(@RequestBody ProductRecipeInfoEntity productRecipeInfo) {
        if(StringUtils.isEmpty(productRecipeInfo.getRecipeCode())){
            Map map = I18Utils.getMessageI18Info("exception_code_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        ProductRecipeInfoEntity queryModel = new ProductRecipeInfoEntity();
        queryModel.setRecipeCode(productRecipeInfo.getRecipeCode());
        queryModel.setRecipeId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<ProductRecipeInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<ProductRecipeInfoEntity> list = productRecipeInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }
        productRecipeInfo.setRecipeId(null);
        productRecipeInfo.setTenantId(user.getTenantId());
        productRecipeInfo.setDeptId(user.getDeptId());
        productRecipeInfo.setCreateBy(user.getUsername());
        productRecipeInfo.setCreateTime(LocalDateTime.now());
        productRecipeInfoService.save(productRecipeInfo);
        ProductRecioeInfoHtEntity htEntity = new ProductRecioeInfoHtEntity();
        BeanUtils.copyProperties(productRecipeInfo,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改配方信息表
     * @param productRecipeInfo 配方信息表
     * @return R
     */
    @Operation(summary = "修改配方信息表" , description = "修改配方信息表" )
    @SysLog("修改配方信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_edit')" )
    public R updateById(@RequestBody ProductRecipeInfoEntity productRecipeInfo) {
        PopularUser user = SecurityUtils.getUser();
        productRecipeInfo.setUpdateBy(user.getUsername());
        productRecipeInfo.setUpdateTime(LocalDateTime.now());
        ProductRecioeInfoHtEntity htEntity = new ProductRecioeInfoHtEntity();
        BeanUtils.copyProperties(productRecipeInfo,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(productRecipeInfoService.updateById(productRecipeInfo));
    }

    /**
     * 通过id删除配方信息表
     * @param ids recipeId列表
     * @return R
     */
    @Operation(summary = "通过id删除配方信息表" , description = "通过id删除配方信息表" )
    @SysLog("通过id删除配方信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(productRecipeInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param productRecipeInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_productRecipeInfo_export')" )
    public List<ProductRecipeInfoEntity> export(ProductRecipeInfoEntity productRecipeInfo) {
        return productRecipeInfoService.list(Wrappers.query(productRecipeInfo));
    }
}