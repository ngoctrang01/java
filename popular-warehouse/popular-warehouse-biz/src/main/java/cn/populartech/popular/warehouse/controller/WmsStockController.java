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

import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.dto.*;
import cn.populartech.popular.warehouse.entity.WmsRtnoEntity;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import org.apache.commons.collections4.CollectionUtils;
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
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wms_stock" )
@Tag(description = "库存管理" , name = "库存管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsStockController {

    private final WmsStockServiceImpl wmsStockService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param query 禁用与解禁
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    //@PreAuthorize("@pms.hasPermission('wms_wms_stock_view')" )
    public R<Page<WmsStockPageResp>> getWmsStockPage(Page page, WmsStockPageReq query) {
		return R.ok(wmsStockService.getBaseMapper().page(page, query));
    }

	@Operation(summary = "盘点分页查询" , description = "盘点分页查询" )
	@PostMapping("/getPdPage" )
	public R<Page<WmsStockPageResp>> getPdPage(Page page, WmsStockPageReq query) {
		return R.ok(wmsStockService.getBaseMapper().pagePdPage(page, query, 0));
	}


	/**
	 * 拆分出来的料卷，在料卷编号后面加上-1，-2，-3，-4，-5
	 * @param req
	 * @return
	 */
	@Operation(summary = "料卷拆分" , description = "料卷拆分" )
	@SysLog("料卷拆分" )
	@PutMapping("/split")
	@PreAuthorize("@pms.hasPermission('warehouse_wmsReel_split')" )
	public R<Boolean> split(@Valid @RequestBody WmsReelSplitReq req) {
		return R.ok(wmsStockService.split(req));
	}


	/**
	 * 拆分出来的料卷，在料卷编号后面加上-1，-2，-3，-4，-5
	 * @param req
	 * @return
	 */
	@Operation(summary = "料卷合并" , description = "料卷合并" )
	@SysLog("料卷合并" )
	@PutMapping("/merge")
	@PreAuthorize("@pms.hasPermission('warehouse_wmsReel_merge')" )
	public R<Boolean> merge(@Valid @RequestBody WmsReelMergeReq req) {
		return R.ok(wmsStockService.merge(req));
	}

	private void checkSplit(WmsReelSplitReq wmsReel) {

	}


    /**
     * 通过id查询库存
     * @param  id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wms_stock_view')" )
    public R<WmsStockDetail> getById(@PathVariable("id" ) Integer id) {
		WmsStockDetail byId = wmsStockService.getBaseMapper().getDetailById(id);
		return R.ok(byId);
    }

	@Operation(summary = "通过id查询" , description = "通过id查询" )
	@GetMapping("/reelNo/{reelNo}" )
	@PreAuthorize("@pms.hasPermission('wms_wms_stock_view')" )
	public R<WmsStockDetail> getById(@PathVariable("reelNo" ) String reelNo) {
		WmsStockEntity one = wmsStockService.lambdaQuery().eq(WmsStockEntity::getReelNo, reelNo).one();
		if (one==null){
			return R.failed("料卷不存在");
		}
		return R.ok(wmsStockService.getBaseMapper().getDetailById(one.getId()));
	}

//    /**
//     * 新增禁用与解禁
//     * @param wmsStock 禁用与解禁
//     * @return R
//     */
//    @Operation(summary = "新增禁用与解禁" , description = "新增禁用与解禁" )
//    @SysLog("新增禁用与解禁" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('wms_wms_stock_add')" )
//    public R<Boolean> save(@Valid @RequestBody WmsStockEntity wmsStock) {
//        check(wmsStock);
//        return R.ok(wmsStockService.save(wmsStock));
//    }
//
//    /**
//     * 修改禁用与解禁
//     * @param wmsStock 禁用与解禁
//     * @return R
//     */
    @Operation(summary = "修改禁用与解禁" , description = "修改禁用与解禁" )
    @SysLog("修改禁用与解禁" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wms_stock_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody WmsStockEntity wmsStock) {
        //eckId(wmsStock);
        //check(wmsStock);
        return R.ok(wmsStockService.updateById(wmsStock));
    }
//
//    private void checkId(WmsStockEntity wmsStock) {
//	CheckRecordExist.check(wmsStock,
//			WmsStockEntity::getReelNo,
//			wmsStockService::getById);
//    }

    private void check(WmsStockEntity wmsStock) {
        // TODO 添加校验逻辑
    }

	/**
	 * 禁用
	 * @param ids reelNo列表
	 * @return R
	 */
	@Operation(summary = "禁用" , description = "禁用 传入 reelNo 集合" )
	@SysLog("禁用" )
	@PutMapping("/disable")
	@PreAuthorize("@pms.hasPermission('wms_wms_stock_disable')" )
	public R<Boolean> disableById(@RequestBody List<Integer> ids) {
		if (CollectionUtils.isNotEmpty(ids)){
			wmsStockService.disableById(ids);
			return R.ok();

		}
		return R.failed("请传入reelNo 集合");
	}

	/**
	 * 禁用
	 * @param ids reelNo列表
	 * @return R
	 */
	@Operation(summary = "启用" , description = "启用 传入 reelNo 集合" )
	@SysLog("启用" )
	@PutMapping("/enable")
	@PreAuthorize("@pms.hasPermission('wms_wms_stock_enable')" )
	public R<Boolean> enabledById(@RequestBody List<Integer> ids) {
		if (CollectionUtils.isNotEmpty(ids)){
			wmsStockService.enabledById(ids);
			return R.ok();
		}
		return R.failed("请传入reelNo 集合");
	}

    /**
     * 通过id删除禁用与解禁
     * @param ids reelNo列表
     * @return R
     */
    @Operation(summary = "通过id删除" , description = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wms_stock_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
		wmsStockService.removeByIdsAndToHt(CollUtil.toList(ids));
        return R.ok();
    }

	/**
	 * 用于下拉选择
	 * @param query
	 * @return R
	 */
	@GetMapping("/getSelectOption" )
	@Operation(summary = "库存卷号下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "id或者卷号") @RequestParam(value = "query",required = false) Object query) {
		SFunction<WmsStockEntity, Object> getReelNo = WmsStockEntity::getReelNo;
		SFunction<WmsStockEntity, Object> getId = WmsStockEntity::getId;
		LambdaQueryChainWrapper<WmsStockEntity> wrapper = wmsStockService.lambdaQuery();
		wrapper.last("limit 100");
		if(null != query){
			wrapper.like(getReelNo,query);
			wrapper.or().eq(getId,query);
		}
		wrapper.select(getReelNo, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getReelNo.apply(e),getId.apply(e))).collect(Collectors.toList()));
	}

    /**
     * 导出excel 表格
     * @param wmsStock 查询条件
     * @return excel 文件流
     */

}