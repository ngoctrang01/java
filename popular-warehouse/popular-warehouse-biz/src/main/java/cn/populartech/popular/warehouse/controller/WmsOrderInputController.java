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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.api.feign.ShmRemoteService;
import cn.populartech.popular.warehouse.dto.WmsInputDetailScanReq;
import cn.populartech.popular.warehouse.dto.WmsOrderInputPageReq;
import cn.populartech.popular.warehouse.entity.OrderRcStatusEntity;
import cn.populartech.popular.warehouse.entity.WmsOrderInputEntity;
import cn.populartech.popular.warehouse.entity.WmsOrderInputHt;
import cn.populartech.popular.warehouse.entity.WmsStock;
import cn.populartech.popular.warehouse.mapper.WmsOrderInputHtMapper;
import cn.populartech.popular.warehouse.service.ShmStockService;
import cn.populartech.popular.warehouse.service.WmsInputDetailService;
import cn.populartech.popular.warehouse.service.WmsOrderInputService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsOrder/input" )
@Tag(description = "入库管理", name = "入库管理")
public class WmsOrderInputController {

    private final WmsOrderInputService wmsOrderInputService;
    private final ShmStockService shmStockService;
    private final ShmRemoteService shmRemoteService;
    private final WmsInputDetailService wmsInputDetailService;
	private final WmsOrderInputHtMapper wmsOrderInputHtMapper;
	@Operation(summary = "分页查询" )
	@GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_order_input_view')")
    public R<Page<WmsOrderInputEntity>> getWmsOrderPage(@ParameterObject Page page,@ParameterObject WmsOrderInputPageReq req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId().intValue());
		LambdaQueryWrapper<WmsOrderInputEntity> wrapper = new LambdaQueryWrapper<>();
		wrapper.like(StringUtils.isNotBlank(req.getInputOrderNo()),WmsOrderInputEntity::getInputOrderNo,req.getInputOrderNo());
		wrapper.eq(StringUtils.isNotBlank(req.getStatus()),WmsOrderInputEntity::getStatus,req.getStatus());
		wrapper.eq(StringUtils.isNotBlank(req.getEnabled()),WmsOrderInputEntity::getEnabled,req.getEnabled());
		wrapper.eq(WmsOrderInputEntity::getTenantId,req.getTenantId());
		wrapper.orderByDesc(WmsOrderInputEntity::getCreateTime);
		return R.ok(wmsOrderInputService.page(page, wrapper));
	}
	/**
	 * 新增
	 * @param req
	 * @return R
	 */
	@Operation(summary = "新增")
	@SysLog("新增")
	@PostMapping("/saveInfo")
	@PreAuthorize("@pms.hasPermission('wms_order_input_add')")
	public R save(@Valid @RequestBody WmsOrderInputEntity req) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		LambdaQueryWrapper<WmsOrderInputEntity> wrapper = new LambdaQueryWrapper<>();
		wrapper.eq(WmsOrderInputEntity::getInputOrderNo,req.getInputOrderNo());
		long count = wmsOrderInputService.count(wrapper);
		if(count>0){
			return R.failed("入库单号重复，请修改单号！");
		}
		req.setTenantId(user.getTenantId());
		req.setCreateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setCreateTime(LocalDateTime.now());
		WmsOrderInputHt wmsOrderInputHt = new WmsOrderInputHt();
		BeanUtils.copyProperties(req,wmsOrderInputHt);
		wmsOrderInputHt.setOperation("add");
		wmsOrderInputHtMapper.insert(wmsOrderInputHt);
		return R.ok(wmsOrderInputService.save(req));
	}


	@Operation(summary = "修改")
	@SysLog("修改")
	@PutMapping("/updateById")
	@PreAuthorize("@pms.hasPermission('wms_order_input_edit')" )
	public R updateById(@RequestBody @Valid WmsOrderInputEntity req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId());
		req.setUpdateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setUpdateTime(LocalDateTime.now());
		WmsOrderInputHt wmsOrderInputHt = new WmsOrderInputHt();
		BeanUtils.copyProperties(req,wmsOrderInputHt);
		wmsOrderInputHt.setOperation("update");
		wmsOrderInputHtMapper.insert(wmsOrderInputHt);
		return R.ok(wmsOrderInputService.updateById(req));
	}

	/**
	 * 通过id删除
	 * @param inputId id
	 * @return R
	 */
	@Operation(summary = "通过id删除" )
	@SysLog("通过id删除" )
	@DeleteMapping("/{inputId}" )
	@PreAuthorize("@pms.hasPermission('wms_order_input_del')" )
	public R removeById(@PathVariable Integer inputId) {
		wmsOrderInputService.saveHtById(inputId);
		return R.ok(wmsOrderInputService.removeById(inputId));
	}




	/**
	 * 通过id查询
	 * @param inputId id
	 * @return R
	 */
	@Operation(summary = "通过id查询" )
	@GetMapping("/{inputId}" )
	@PreAuthorize("@pms.hasPermission('wms_order_input_view')" )
	public R getById(@PathVariable("inputId" ) Integer inputId) {
		return R.ok(wmsOrderInputService.getById(inputId));
	}


	/**
	 * 入库扫码
	 * @param wmsInputDetailScanReq id
	 * @return R
	 */
	@Operation(summary = "入库扫码" )
	@PostMapping("/scan" )
	@PreAuthorize("@pms.hasPermission('wms_order_input_scan')" )
	public R scan(@RequestBody WmsInputDetailScanReq wmsInputDetailScanReq) {
		long count = shmStockService.count(new LambdaQueryWrapper<WmsStock>().eq(WmsStock::getCartonNo, wmsInputDetailScanReq.getCartonNo()));
		if(count>0){
			return R.failed("条码已扫描！");
		}
		OrderRcStatusEntity orderRcStatusEntity = shmRemoteService.getInfoBySerialNumber(wmsInputDetailScanReq.getCartonNo());
		if(orderRcStatusEntity==null){
			return R.failed("条码订单不存在！");
		}
		//查询所有入库单详情记录
		wmsOrderInputService.handleInput(orderRcStatusEntity,wmsInputDetailScanReq);
		return R.ok(orderRcStatusEntity);
	}


	/**
	 * 获取入库下拉
	 * @return R
	 */
	@Operation(summary = "获取入库下拉" )
	@GetMapping("pullDownInfo" )
	@PreAuthorize("@pms.hasPermission('wms_order_input_view')" )
	public R pullDown() {
		return R.ok(wmsOrderInputService.pullDownInfo());
	}

	/**
	 * 入库提交
	 * @return R
	 */
	@Operation(summary = "入库提交" )
	@PostMapping("submit/{inputId}" )
	@PreAuthorize("@pms.hasPermission('wms_order_input_add')" )
	public R submit(@PathVariable Long inputId) {
		Integer remainder = wmsInputDetailService.getRemainder(inputId);
		if(remainder==null || remainder>0){
			return R.failed("入库数不足，不予提交");
		}
		wmsOrderInputService.submit(inputId);
		return R.ok();
	}

}
