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
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.dto.WmsOutDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOutDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import cn.populartech.popular.warehouse.entity.WmsInputDetailHt;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import cn.populartech.popular.warehouse.entity.WmsOutDetailHt;
import cn.populartech.popular.warehouse.mapper.WmsOutDetailHtMapper;
import cn.populartech.popular.warehouse.service.impl.WmsInputDetailServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsOutDetailServiceImpl;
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

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wms/outDetail" )
@Tag(description = "出库详情", name = "出库详情")
public class WmsOutDetailController {

    private final WmsOutDetailServiceImpl wmsOutDetailServiceImpl;
	private final WmsOutDetailHtMapper wmsOutDetailHtMapper;
	@Operation(summary = "分页查询" )
	@GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_outDetail_view')")
    public R<Page<WmsOutDetailPageResp>> getWmsOrderPage(@ParameterObject Page page,@ParameterObject WmsOutDetailPageReq req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId().intValue());
		return R.ok(wmsOutDetailServiceImpl.getBaseMapper().getPage(page, req));
	}
	/**
	 * 新增
	 * @param req
	 * @return R
	 */
	@Operation(summary = "新增")
	@SysLog("新增")
	@PostMapping("/saveInfo")
	@PreAuthorize("@pms.hasPermission('wms_outDetail_add')")
	public R save(@Valid @RequestBody WmsOutDetail req) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId());
		req.setCreateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setCreateTime(LocalDateTime.now());
		WmsOutDetailHt wmsOutDetailHt = new WmsOutDetailHt();
		BeanUtils.copyProperties(req, wmsOutDetailHt);
		wmsOutDetailHt.setOperation("add");
		wmsOutDetailHtMapper.insert(wmsOutDetailHt);
		return R.ok(wmsOutDetailServiceImpl.save(req));
	}


	@Operation(summary = "修改")
	@SysLog("修改")
	@PutMapping("/updateById")
	@PreAuthorize("@pms.hasPermission('wms_outDetail_edit')" )
	public R updateById(@RequestBody @Valid WmsOutDetail req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId());
		req.setUpdateBy(user.getNickname());
		req.setDeptId(user.getDeptId());
		req.setUpdateTime(LocalDateTime.now());
		WmsOutDetailHt wmsOutDetailHt = new WmsOutDetailHt();
		BeanUtils.copyProperties(req, wmsOutDetailHt);
		wmsOutDetailHt.setOperation("update");
		wmsOutDetailHtMapper.insert(wmsOutDetailHt);
		return R.ok(wmsOutDetailServiceImpl.updateById(req));
	}

	/**
	 * 通过id删除
	 * @param outDetailId id
	 * @return R
	 */
	@Operation(summary = "通过id删除" )
	@SysLog("通过id删除" )
	@DeleteMapping("/{outDetailId}" )
	@PreAuthorize("@pms.hasPermission('wms_outDetail_del')" )
	public R removeById(@PathVariable Integer outDetailId) {
		WmsOutDetail byId = wmsOutDetailServiceImpl.getById(outDetailId);
		WmsOutDetailHt wmsOutDetailHt = new WmsOutDetailHt();
		BeanUtils.copyProperties(byId, wmsOutDetailHt);
		wmsOutDetailHt.setOperation("delete");
		wmsOutDetailHtMapper.insert(wmsOutDetailHt);
		return R.ok(wmsOutDetailServiceImpl.removeById(outDetailId));
	}




	/**
	 * 通过id查询
	 * @param outDetailId id
	 * @return R
	 */
	@Operation(summary = "通过id查询" )
	@GetMapping("/{outDetailId}" )
	@PreAuthorize("@pms.hasPermission('wms_outDetail_view')" )
	public R getById(@PathVariable("outDetailId" ) Integer outDetailId) {
		return R.ok(wmsOutDetailServiceImpl.getById(outDetailId));
	}
	/**
	 * 根据入库单获取入库详情
	 * @param outId id
	 * @return R
	 */
	@Operation(summary = "根据入库单获取入库详情" )
	@GetMapping("/getDetailByInputId/{outId}" )
	@PreAuthorize("@pms.hasPermission('wms_inputDetail_view')" )
	public R getDetailByInputId(@PathVariable("outId" ) Long outId) {
		return R.ok(wmsOutDetailServiceImpl.getDetailByInputId(outId));
	}
}
