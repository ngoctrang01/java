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


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.dto.WmsReelPageReq;
import cn.populartech.popular.warehouse.dto.WmsReelPageResp;
import cn.populartech.popular.warehouse.dto.WmsReelSplitReq;
import cn.populartech.popular.warehouse.entity.WmsReelEntity;
import cn.populartech.popular.warehouse.service.impl.WmsReelServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 料卷管理
 *
 * @author pig
 * @date 2023-05-09 11:14:24
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsReel" )
@Tag(description = "料卷管理管理" , name = "料卷管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsReelController {

    private final WmsReelServiceImpl wmsReelService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req 料卷管理
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_view')" )
    public R<Page<WmsReelPageResp>> getwmsReelPage(Page page, WmsReelPageReq req) {
        return R.ok(wmsReelService.getBaseMapper().page(page, req));
    }


    /**
     * 通过id查询料卷管理
     * @param id id
     * @return R
     */
    @Operation(summary = "通过reelNo查询" , description = "通过reelNo查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_view')" )
    public R<WmsReelEntity> getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsReelService.getById(id));
    }






//    /**
//     * 新增料卷管理
//     * @param wmsReel 料卷管理
//     * @return R
//     */
//    @Operation(summary = "新增料卷管理" , description = "新增料卷管理" )
//    @SysLog("新增料卷管理" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_add')" )
//    public R<Boolean> save(@Valid @RequestBody WmsReelEntity wmsReel) {
//        check(wmsReel);
//        return R.ok(wmsReelService.save(wmsReel));
//    }
//
//    /**
//     * 修改料卷管理
//     * @param wmsReel 料卷管理
//     * @return R
//     */
//    @Operation(summary = "修改料卷管理" , description = "修改料卷管理" )
//    @SysLog("修改料卷管理" )
//    @PutMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_edit')" )
//    public R<Boolean> updateById(@Valid  @RequestBody WmsReelEntity wmsReel) {
//        checkId(wmsReel);
//        check(wmsReel);
//        return R.ok(wmsReelService.updateById(wmsReel));
//    }
//
//    private void checkId(WmsReelEntity wmsReel) {
//	CheckRecordExist.check(wmsReel,
//			WmsReelEntity::getReelNo,
//			wmsReelService::getById);
//    }
//
//    private void check(WmsReelEntity wmsReel) {
//        // TODO 添加校验逻辑
//    }


//    /**
//     * 通过id删除料卷管理
//     * @param reelNos reelNo列表
//     * @return R
//     */
//    @Operation(summary = "通过reelNo删除料卷管理" , description = "通过reelNo删除料卷管理" )
//    @SysLog("通过id删除料卷管理" )
//    @DeleteMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_del')" )
//    public R<Boolean> removeById(@RequestBody String[] reelNos) {
//        return R.ok(wmsReelService.removeBatchByIds(CollUtil.toList(reelNos)));
//    }


    /**
     * 获取料卷编号-用于下拉选择
     * 可选代码，如果不需要可以删掉
     * @param reelNo
     * @return R
     */
	@GetMapping("/getOption" )
	@Operation(summary = "获取料卷编号-用于下拉选择-只返回前100条" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入料卷编号") @RequestParam(value = "reelNo",required = false) Object reelNo) {
		SFunction<WmsReelEntity, Object> getReelNo = WmsReelEntity::getReelNo;
		SFunction<WmsReelEntity, Object> getId = WmsReelEntity::getId;
		LambdaQueryChainWrapper<WmsReelEntity> wrapper = wmsReelService.lambdaQuery();
		wrapper.last("limit 100");
		if(null != reelNo){
			wrapper.like(getReelNo,reelNo);
		}
		wrapper.select(getReelNo,getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getReelNo.apply(e),getId.apply(e))).collect(Collectors.toList()));
	}

//
//    /**
//     * 导出excel 表格
//     * @param wmsReel 查询条件
//     * @return excel 文件流
//     */
//    @Operation(summary = "导出料卷管理" , description = "导出料卷管理" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('warehouse_wmsReel_export')" )
//    public List<WmsReelEntity> export(WmsReelEntity wmsReel) {
//        return wmsReelService.list(Wrappers.query(wmsReel));
//    }
}