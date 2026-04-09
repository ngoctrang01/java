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
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.api.feign.ShmRemoteService;
import cn.populartech.popular.warehouse.dto.WmsOrderInputPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderOutPageReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.WmsOrderInputHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsOrderOutHtMapper;
import cn.populartech.popular.warehouse.service.OutOrderScanInfoService;
import cn.populartech.popular.warehouse.service.WmsOrderInputService;
import cn.populartech.popular.warehouse.service.WmsOrderOutService;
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
@RequestMapping("/wmsOrder/out" )
@Tag(description = "出库管理", name = "出库管理")
public class WmsOrderOutController {

    private final WmsOrderOutService wmsOrderOutService;
    private final WmsOrderOutHtMapper wmsOrderOutHtMapper;
	private final ShmRemoteService shmRemoteService;
	private final OutOrderScanInfoService outOrderScanInfoService;
	@Operation(summary = "分页查询" )
	@GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_order_out_view')")
    public R<Page<WmsOrderOut>> getWmsOrderPage(@ParameterObject Page page,@ParameterObject WmsOrderOutPageReq req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId().intValue());
		LambdaQueryWrapper<WmsOrderOut> wrapper = new LambdaQueryWrapper<>();
		wrapper.like(StringUtils.isNotBlank(req.getOutOrderNo()),WmsOrderOut::getOutOrderNo,req.getOutOrderNo());
		wrapper.eq(StringUtils.isNotBlank(req.getStatus()),WmsOrderOut::getStatus,req.getStatus());
		wrapper.eq(StringUtils.isNotBlank(req.getEnabled()),WmsOrderOut::getEnabled,req.getEnabled());
		wrapper.eq(WmsOrderOut::getTenantId,req.getTenantId());
		wrapper.orderByDesc(WmsOrderOut::getCreateTime);
		return R.ok(wmsOrderOutService.page(page, wrapper));
	}
	/**
	 * 新增
	 * @param req
	 * @return R
	 */
	@Operation(summary = "新增")
	@SysLog("新增")
	@PostMapping("/saveInfo")
	@PreAuthorize("@pms.hasPermission('wms_order_out_add')")
	public R save(@Valid @RequestBody WmsOrderOut req) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		LambdaQueryWrapper<WmsOrderOut> wrapper = new LambdaQueryWrapper<>();
		wrapper.eq(WmsOrderOut::getOutOrderNo,req.getOutOrderNo());
		long count = wmsOrderOutService.count(wrapper);
		if(count>0){
			return R.failed("出库单号重复，请修改单号！");
		}
		req.setTenantId(user.getTenantId());
		req.setCreateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setCreateTime(LocalDateTime.now());
		WmsOrderOutHt wmsOrderOutHt = new WmsOrderOutHt();
		BeanUtils.copyProperties(req,wmsOrderOutHt);
		wmsOrderOutHt.setOperation("add");
		wmsOrderOutHtMapper.insert(wmsOrderOutHt);
		return R.ok(wmsOrderOutService.save(req));
	}


	@Operation(summary = "修改")
	@SysLog("修改")
	@PutMapping("/updateById")
	@PreAuthorize("@pms.hasPermission('wms_order_out_edit')" )
	public R updateById(@RequestBody @Valid WmsOrderOut req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId());
		req.setUpdateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setUpdateTime(LocalDateTime.now());
		WmsOrderOutHt wmsOrderOutHt = new WmsOrderOutHt();
		BeanUtils.copyProperties(req,wmsOrderOutHt);
		wmsOrderOutHt.setOperation("update");
		wmsOrderOutHtMapper.insert(wmsOrderOutHt);
		return R.ok(wmsOrderOutService.updateById(req));
	}

	/**
	 * 通过id删除
	 * @param outId id
	 * @return R
	 */
	@Operation(summary = "通过id删除" )
	@SysLog("通过id删除" )
	@DeleteMapping("/{outId}" )
	@PreAuthorize("@pms.hasPermission('wms_order_out_del')" )
	public R removeById(@PathVariable Integer outId) {
		wmsOrderOutService.saveHtById(outId);
		return R.ok(wmsOrderOutService.removeById(outId));
	}


	/**
	 * 通过id查询
	 * @param outId id
	 * @return R
	 */
	@Operation(summary = "通过id查询" )
	@GetMapping("/{outId}" )
	@PreAuthorize("@pms.hasPermission('wms_order_out_view')" )
	public R getById(@PathVariable("outId" ) Integer outId) {
		return R.ok(wmsOrderOutService.getById(outId));
	}


	/**
	 * 获取出库下拉
	 * @return R
	 */
	@Operation(summary = "获取出库下拉" )
	@GetMapping("pullDownInfo" )
	@PreAuthorize("@pms.hasPermission('wms_order_out_view')" )
	public R pullDown() {
		return R.ok(wmsOrderOutService.pullDownInfo());
	}

	/**
	 * 出库扫描
	 * @return R
	 */
	@Operation(summary = "出库扫描" )
	@GetMapping("scan/{cartonNo}" )
	@PreAuthorize("@pms.hasPermission('wms_order_out_add')" )
	public R scan(@PathVariable("cartonNo" ) String cartonNo) {
		//查询派单是否已经扫描
		LambdaQueryWrapper<OutOrderScanInfo> wrapper = new LambdaQueryWrapper<>();
		wrapper.eq(OutOrderScanInfo::getCartonNo,cartonNo);
		long count = outOrderScanInfoService.count(wrapper);
		if(count>0){
			return R.failed("条码订单已扫描！");
		}
		//查询派单
		OrderRcStatusEntity orderRcStatusEntity = shmRemoteService.getInfoBySerialNumber(cartonNo);
		if(orderRcStatusEntity==null){
			return R.failed("条码订单不存在！");
		}
		OutOrderScanInfo outOrderScanInfo = new OutOrderScanInfo();
		PopularUser user = SecurityUtils.getUser();
		outOrderScanInfo.setCartonNo(cartonNo);
		outOrderScanInfo.setStatus("1");
		outOrderScanInfo.setCreateBy(user.getNickname());
		outOrderScanInfo.setDeptId(user.getDeptId());
		outOrderScanInfo.setTenantId(user.getTenantId());
		outOrderScanInfoService.save(outOrderScanInfo);
		return R.ok(orderRcStatusEntity);
	}
	/**
	 * 出库提交
	 * @return R
	 */
	@Operation(summary = "出库提交" )
	@PostMapping("submit" )
	@PreAuthorize("@pms.hasPermission('wms_order_out_add')" )
	public R submit() {
		wmsOrderOutService.submit();
		return R.ok();
	}
}
