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
import cn.populartech.popular.warehouse.service.impl.GSnStatusServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.GSnStatusEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Parameter;

import javax.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;


/**
 * 成品编号
 *
 * @author pig
 * @date 2023-05-22 15:37:32
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/gSnStatus" )
@Tag(description = "成品编号管理" , name = "成品编号" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class GSnStatusController {

    private final GSnStatusServiceImpl gSnStatusService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param gSnStatus 成品编号
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_view')" )
    public R<Page<GSnStatusEntity>> getgSnStatusPage(Page page, GSnStatusEntity gSnStatus) {
        LambdaQueryWrapper<GSnStatusEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(gSnStatusService.page(page, wrapper));
    }
//
//
////    /**
////     * 通过id查询成品编号
////     * @param ${pk.attrName} id
////     * @return R
////     */
////    @Operation(summary = "通过id查询" , description = "通过id查询" )
////    @GetMapping("/{${pk.attrName}}" )
////    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_view')" )
////    public R<GSnStatusEntity> getById(@PathVariable("${pk.attrName}" ) ${pk.attrType} ${pk.attrName}) {
////        return R.ok(gSnStatusService.getById(${pk.attrName}));
////    }
//
//    /**
//     * 新增成品编号
//     * @param gSnStatus 成品编号
//     * @return R
//     */
//    @Operation(summary = "新增成品编号" , description = "新增成品编号" )
//    @SysLog("新增成品编号" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_add')" )
//    public R<Boolean> save(@Valid @RequestBody GSnStatusEntity gSnStatus) {
//        check(gSnStatus);
//        return R.ok(gSnStatusService.save(gSnStatus));
//    }
//
//    /**
//     * 修改成品编号
//     * @param gSnStatus 成品编号
//     * @return R
//     */
//    @Operation(summary = "修改成品编号" , description = "修改成品编号" )
//    @SysLog("修改成品编号" )
//    @PutMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_edit')" )
//    public R<Boolean> updateById(@Valid  @RequestBody GSnStatusEntity gSnStatus) {
//        checkId(gSnStatus);
//        check(gSnStatus);
//        return R.ok(gSnStatusService.updateById(gSnStatus));
//    }
//
//    private void checkId(GSnStatusEntity gSnStatus) {
//	CheckRecordExist.check(gSnStatus,
//			GSnStatusEntity::getId,
//			gSnStatusService::getById);
//    }
//
//    private void check(GSnStatusEntity gSnStatus) {
//        // TODO 添加校验逻辑
//    }
//
//
//    /**
//     * 通过id删除成品编号
//     * @param ids ${pk.attrName}列表
//     * @return R
//     */
//    @Operation(summary = "通过id删除成品编号" , description = "通过id删除成品编号" )
//    @SysLog("通过id删除成品编号" )
//    @DeleteMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_del')" )
//    public R<Boolean> removeById(@RequestBody ${pk.attrType}[] ids) {
//        return R.ok(gSnStatusService.removeBatchByIds(CollUtil.toList(ids)));
//    }
//
//
//    /**
//     * 获取成品编号的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取成品编号的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<GSnStatusEntity, Object> getName = GSnStatusEntity::getName;
//		SFunction<GSnStatusEntity, Object> getId = GSnStatusEntity::getId;
//		LambdaQueryChainWrapper<GSnStatusEntity> wrapper = gSnStatusService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}
//
//
//    /**
//     * 导出excel 表格
//     * @param gSnStatus 查询条件
//     * @return excel 文件流
//     */
//    @Operation(summary = "导出成品编号" , description = "导出成品编号" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('warehouse_gSnStatus_export')" )
//    public List<GSnStatusEntity> export(GSnStatusEntity gSnStatus) {
//        return gSnStatusService.list(Wrappers.query(gSnStatus));
//    }
}