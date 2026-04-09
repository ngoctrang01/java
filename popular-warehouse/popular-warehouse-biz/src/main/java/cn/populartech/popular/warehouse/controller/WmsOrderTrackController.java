/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */

package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageResp;
import cn.populartech.popular.warehouse.service.impl.WmsOrderTrackServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import cn.populartech.popular.warehouse.util.CheckRecordExist;

import javax.validation.Valid;


/**
 * 单据扫码记录
 *
 * @author pig
 * @date 2023-05-06 22:44:53
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsOrderTrack" )
@Tag(description = "单据扫码记录管理" , name = "单据扫码记录" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsOrderTrackController {

    private final WmsOrderTrackServiceImpl wmsOrderTrackService;

//    /**
//     * 分页查询
//     * @param page 分页对象
//     * @param wmsOrderTrack 单据扫码记录
//     * @return
//     */
//    @Operation(summary = "分页查询" , description = "分页查询" )
//    @GetMapping("/page" )
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_view')" )
//    public R<Page<WmsOrderTrackEntity>> getWmsOrderTrackPage(Page page, WmsOrderTrackEntity wmsOrderTrack) {
//        LambdaQueryWrapper<WmsOrderTrackEntity> wrapper = Wrappers.lambdaQuery();
//        return R.ok(wmsOrderTrackService.page(page, wrapper));
//    }

	@Operation(summary = "单据子表内嵌查询扫描记录" , description = "单据子表内嵌查询扫描记录" )
	@GetMapping("/orderDetail/page" )
	@PreAuthorize("@pms.hasPermission('wms_wmsOrderDetailTrack_view')" )
	public R<Page<WmsOrderDetailTrackPageResp>> getWmsOrderDetailTrackPage(Page page, @Valid WmsOrderDetailTrackPageReq req) {
		Page<WmsOrderDetailTrackPageResp> respPage = wmsOrderTrackService.getWmsOrderDetailTrackPage(page, req);
		return R.ok(respPage);
	}


//    /**
//     * 通过id查询单据扫码记录
//     * @param groupId id
//     * @return R
//     */
//    @Operation(summary = "通过id查询" , description = "通过id查询" )
//    @GetMapping("/{groupId}" )
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_view')" )
//    public R<WmsOrderTrackEntity> getById(@PathVariable("groupId" ) Integer groupId) {
//        return R.ok(wmsOrderTrackService.getById(groupId));
//    }

//    /**
//     * 新增单据扫码记录
//     * @param wmsOrderTrack 单据扫码记录
//     * @return R
//     */
//    @Operation(summary = "新增单据扫码记录" , description = "新增单据扫码记录" )
//    @SysLog("新增单据扫码记录" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_add')" )
//    public R<Boolean> save(@Valid @RequestBody WmsOrderTrackEntity wmsOrderTrack) {
//        check(wmsOrderTrack);
//        return R.ok(wmsOrderTrackService.save(wmsOrderTrack));
//    }
//
//    /**
//     * 修改单据扫码记录
//     * @param wmsOrderTrack 单据扫码记录
//     * @return R
//     */
//    @Operation(summary = "修改单据扫码记录" , description = "修改单据扫码记录" )
//    @SysLog("修改单据扫码记录" )
//    @PutMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_edit')" )
//    public R<Boolean> updateById(@Valid  @RequestBody WmsOrderTrackEntity wmsOrderTrack) {
//        checkId(wmsOrderTrack);
//        check(wmsOrderTrack);
//        return R.ok(wmsOrderTrackService.updateById(wmsOrderTrack));
//    }

    private void checkId(WmsOrderTrackEntity wmsOrderTrack) {
	CheckRecordExist.check(wmsOrderTrack,
			WmsOrderTrackEntity::getGroupId,
			wmsOrderTrackService::getById);
    }

    private void check(WmsOrderTrackEntity wmsOrderTrack) {
        // TODO 添加校验逻辑
    }


    /**
     * 通过id删除单据扫码记录
     * @param ids groupId列表
     * @return R
     */
//    @Operation(summary = "通过id删除单据扫码记录" , description = "通过id删除单据扫码记录" )
//    @SysLog("通过id删除单据扫码记录" )
//    @DeleteMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_del')" )
//    public R<Boolean> removeById(@RequestBody Integer[] ids) {
//        return R.ok(wmsOrderTrackService.removeBatchByIds(CollUtil.toList(ids)));
//    }


//    /**
//     * 获取单据扫码记录的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取单据扫码记录的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<WmsOrderTrackEntity, Object> getName = WmsOrderTrackEntity::getName;
//		SFunction<WmsOrderTrackEntity, Object> getId = WmsOrderTrackEntity::getId;
//		LambdaQueryChainWrapper<WmsOrderTrackEntity> wrapper = wmsOrderTrackService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}


    /**
     * 导出excel 表格
     * @param wmsOrderTrack 查询条件
     * @return excel 文件流
     */
//    @Operation(summary = "导出单据扫码记录" , description = "导出单据扫码记录" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTrack_export')" )
//    public List<WmsOrderTrackEntity> export(WmsOrderTrackEntity wmsOrderTrack) {
//        return wmsOrderTrackService.list(Wrappers.query(wmsOrderTrack));
//    }
}