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
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.service.impl.WmsOrderTypeLinkMvtServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsOrderTypeLinkMvtEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Parameter;
import cn.populartech.popular.warehouse.util.CheckRecordExist;
import javax.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;


/**
 * 单据类型
 *
 * @author pig
 * @date 2023-05-05 16:09:44
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsOrderTypeLinkMvt" )
@Tag(description = "单据类型管理" , name = "单据类型" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsOrderTypeLinkMvtController {

    private final WmsOrderTypeLinkMvtServiceImpl wmsOrderTypeLinkMvtService;

//    /**
//     * 分页查询
//     * @param page 分页对象
//     * @param wmsOrderTypeLinkMvt 单据类型
//     * @return
//     */
//    @Operation(summary = "分页查询" , description = "分页查询" )
//    @GetMapping("/page" )
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_view')" )
//    public R<Page<WmsOrderTypeLinkMvtEntity>> getwmsOrderTypeLinkMvtPage(Page page, WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//        LambdaQueryWrapper<WmsOrderTypeLinkMvtEntity> wrapper = Wrappers.lambdaQuery();
//        return R.ok(wmsOrderTypeLinkMvtService.page(page, wrapper));
//    }
//
//
//    /**
//     * 通过id查询单据类型
//     * @param ${pk.attrName} id
//     * @return R
//     */
//    @Operation(summary = "通过id查询" , description = "通过id查询" )
//    @GetMapping("/{${pk.attrName}}" )
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_view')" )
//    public R<WmsOrderTypeLinkMvtEntity> getById(@PathVariable("${pk.attrName}" ) ${pk.attrType} ${pk.attrName}) {
//        return R.ok(wmsOrderTypeLinkMvtService.getById(${pk.attrName}));
//    }
//
//    /**
//     * 新增单据类型
//     * @param wmsOrderTypeLinkMvt 单据类型
//     * @return R
//     */
//    @Operation(summary = "新增单据类型" , description = "新增单据类型" )
//    @SysLog("新增单据类型" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_add')" )
//    public R<Boolean> save(@Valid @RequestBody WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//        check(wmsOrderTypeLinkMvt);
//        return R.ok(wmsOrderTypeLinkMvtService.save(wmsOrderTypeLinkMvt));
//    }
//
//    /**
//     * 修改单据类型
//     * @param wmsOrderTypeLinkMvt 单据类型
//     * @return R
//     */
//    @Operation(summary = "修改单据类型" , description = "修改单据类型" )
//    @SysLog("修改单据类型" )
//    @PutMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_edit')" )
//    public R<Boolean> updateById(@Valid  @RequestBody WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//        checkId(wmsOrderTypeLinkMvt);
//        check(wmsOrderTypeLinkMvt);
//        return R.ok(wmsOrderTypeLinkMvtService.updateById(wmsOrderTypeLinkMvt));
//    }
//
//    private void checkId(WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//	CheckRecordExist.check(wmsOrderTypeLinkMvt,
//			WmsOrderTypeLinkMvtEntity::getId,
//			wmsOrderTypeLinkMvtService::getById);
//    }
//
//    private void check(WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//        // TODO 添加校验逻辑
//    }
//
//
//    /**
//     * 通过id删除单据类型
//     * @param ids ${pk.attrName}列表
//     * @return R
//     */
//    @Operation(summary = "通过id删除单据类型" , description = "通过id删除单据类型" )
//    @SysLog("通过id删除单据类型" )
//    @DeleteMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_del')" )
//    public R<Boolean> removeById(@RequestBody ${pk.attrType}[] ids) {
//        return R.ok(wmsOrderTypeLinkMvtService.removeBatchByIds(CollUtil.toList(ids)));
//    }
//
//
//    /**
//     * 获取单据类型的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取单据类型的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<WmsOrderTypeLinkMvtEntity, Object> getName = WmsOrderTypeLinkMvtEntity::getName;
//		SFunction<WmsOrderTypeLinkMvtEntity, Object> getId = WmsOrderTypeLinkMvtEntity::getId;
//		LambdaQueryChainWrapper<WmsOrderTypeLinkMvtEntity> wrapper = wmsOrderTypeLinkMvtService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wmsOrderTypeLinkMvtService.list(wrapper).stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}

//
//    /**
//     * 导出excel 表格
//     * @param wmsOrderTypeLinkMvt 查询条件
//     * @return excel 文件流
//     */
//    @Operation(summary = "导出单据类型" , description = "导出单据类型" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsOrderTypeLinkMvt_export')" )
//    public List<WmsOrderTypeLinkMvtEntity> export(WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt) {
//        return wmsOrderTypeLinkMvtService.list(Wrappers.query(wmsOrderTypeLinkMvt));
//    }

	@Operation(summary = "单据类型选择" , description = "单据类型选择" )
	@GetMapping("/orderTypeSelection" )
	public R<List<SelectOption>> orderTypeSelection(@Parameter(description = "类型 原材料收料=0101,原材料退料=0505,工单发料(产线发料)=0401, 工单退料=0302，杂收单=0303，杂发单=0403,成品入库单=0312,成品出库单=0411，盘点单=0701,调拨单=0321") @RequestParam String orderType){
		PopularUser user = SecurityUtils.getUser();
		LambdaQueryChainWrapper<WmsOrderTypeLinkMvtEntity> eq = wmsOrderTypeLinkMvtService.lambdaQuery().eq(WmsOrderTypeLinkMvtEntity::getOrderType, orderType)
				.eq(WmsOrderTypeLinkMvtEntity::getTenantId, user.getTenantId().intValue());
		return R.ok(eq.list().stream().map(e->new SelectOption(e.getMvtDesc(),e.getOrderTypeId())).collect(Collectors.toList()));
	}
}