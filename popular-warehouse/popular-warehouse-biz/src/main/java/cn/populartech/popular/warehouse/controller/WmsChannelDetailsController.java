package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsChannelDetailsEntity;
import cn.populartech.popular.warehouse.service.WmsChannelDetailsService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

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

/**
 * 渠道商品数量
 *
 * @author popular
 * @date 2025-02-22 16:45:35
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsChannelDetails" )
@Tag(description = "wmsChannelDetails" , name = "渠道商品数量管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsChannelDetailsController {

    private final WmsChannelDetailsService wmsChannelDetailsService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsChannelDetails 渠道商品数量
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_view')" )
    public R getWmsChannelDetailsPage(@ParameterObject Page page,@ParameterObject WmsChannelDetailsEntity wmsChannelDetails) {
        return R.ok(wmsChannelDetailsService.getWmsChannelDetailsPage(page, wmsChannelDetails));
    }


    /**
     * 通过id查询渠道商品数量
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsChannelDetailsService.getById(id));
    }

    /**
     * 新增渠道商品数量
     * @param wmsChannelDetails 渠道商品数量
     * @return R
     */
    @Operation(summary = "新增渠道商品数量" , description = "新增渠道商品数量" )
    @SysLog("新增渠道商品数量" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_add')" )
    public R save(@RequestBody WmsChannelDetailsEntity wmsChannelDetails) {
		PopularUser user = SecurityUtils.getUser();
		wmsChannelDetails.setCreateUser(user.getId().intValue());
		wmsChannelDetails.setCreateTime(LocalDateTime.now());
        return R.ok(wmsChannelDetailsService.save(wmsChannelDetails));
    }

    /**
     * 修改渠道商品数量
     * @param wmsChannelDetails 渠道商品数量
     * @return R
     */
    @Operation(summary = "修改渠道商品数量" , description = "修改渠道商品数量" )
    @SysLog("修改渠道商品数量" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_edit')" )
    public R updateById(@RequestBody WmsChannelDetailsEntity wmsChannelDetails) {
		PopularUser user = SecurityUtils.getUser();
		wmsChannelDetails.setUpdateTime(LocalDateTime.now());
        return R.ok(wmsChannelDetailsService.updateById(wmsChannelDetails));
    }

    /**
     * 通过id删除渠道商品数量
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除渠道商品数量" , description = "通过id删除渠道商品数量" )
    @SysLog("通过id删除渠道商品数量" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsChannelDetailsService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsChannelDetails 查询条件
     * @return excel 文件流
     */
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('wms_wmsChannelDetails_export')" )
//    public List<WmsChannelDetailsEntity> export(WmsChannelDetailsEntity wmsChannelDetails) {
//        return wmsChannelDetailsService.list(Wrappers.query(wmsChannelDetails));
//    }
}