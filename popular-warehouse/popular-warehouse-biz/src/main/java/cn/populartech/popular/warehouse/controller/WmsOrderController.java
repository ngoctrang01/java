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

import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.warehouse.util.CheckRecordExist;
import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.WmsOrderPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderPageResp;
import cn.populartech.popular.warehouse.dto.WmsOrderSaveOrderUpdateReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.service.SysCustomerService;
import cn.populartech.popular.warehouse.service.SysVendorService;
import cn.populartech.popular.warehouse.service.WmsPdTmpService;
import cn.populartech.popular.warehouse.service.impl.WmsOrderDetailServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsOrderServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsOrderTypeLinkMvtServiceImpl;
import cn.populartech.popular.warehouse.util.WmsUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsorder" )
@Tag(description = "单据管理", name = "单据管理")
public class WmsOrderController {

    private final WmsOrderServiceImpl wmsOrderService;
	private final WmsOrderTypeLinkMvtServiceImpl wmsOrderTypeLinkMvtService;

	private final SysVendorService sysVendorService;

	private final SysCustomerService sysCustomerService;

	@Autowired
	private final WmsOrderDetailServiceImpl detailService;

	@Autowired
	private final WmsPdTmpService wmsPdTmpService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req
     * @return
     */
	@Operation(summary = "分页查询" )
	@GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_order_view_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R<Page<WmsOrderPageResp>> getWmsOrderPage(Page page, @Valid WmsOrderPageReq req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId().intValue());
		return R.ok(wmsOrderService.getBaseMapper().getPage(page, req));
    }


    /**
     * 通过id查询
     * @param orderId id
     * @return R
     */
	@Operation(summary = "通过id查询" )
    @GetMapping("/{orderType}/{orderId}" )
    @PreAuthorize("@pms.hasPermission('wms_order_view_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#orderType))" )
    public R<WmsOrder> getById(@PathVariable("orderId" ) Integer orderId, @PathVariable("orderType" ) String orderType) {
		checkOrderIdAndOrderType(orderId, orderType);
		return R.ok(wmsOrderService.getById(orderId));
    }

    /**
     * 新增
     * @param req
     * @return R
     */
	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping("/saveInfo" )
    @PreAuthorize("@pms.hasPermission('wms_order_add_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R save(@Valid @RequestBody WmsOrderSaveOrderUpdateReq req) throws Exception {
//		try{
//			check(req);
//		}catch (Exception e){
//			return  R.failed(e.getMessage());
//		}
		PopularUser user = SecurityUtils.getUser();
		WmsOrder queryModel = new WmsOrder();
		queryModel.setTenantId(user.getTenantId().intValue());
		queryModel.setOrderNo(req.getOrderNo());
		QueryWrapper<WmsOrder> queryWrapper = Wrappers.query(queryModel);
		List<WmsOrder> list = wmsOrderService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("杂发单号重复，请修改单号！");
		}
		req.setTenantId(user.getTenantId().intValue());
		return R.ok(wmsOrderService.saveInfo(req));
    }


	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('wms_order_edit_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R updateById(@RequestBody @Valid WmsOrderSaveOrderUpdateReq req) {
//		try{
//			checkId(req);
//			check(req);
//		}catch (Exception e){
//			return  R.failed(e.getMessage());
//		}
        return R.ok(wmsOrderService.updateWmsOrderById(req));
    }

	private void check(WmsOrderSaveOrderUpdateReq wmsOrder) {
		try {
			boolean ifTrue = WmsUtil.isContainChinese(wmsOrder.getOrderNo());
			if (ifTrue) {
				throw new CheckedException("单据编号不能含有中文字符");
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		Integer orderTypeId = wmsOrder.getOrderTypeId();
		WmsOrderTypeLinkMvtEntity byId = wmsOrderTypeLinkMvtService.getById(orderTypeId);
		if (byId==null){
			throw new CheckedException("单据单据类型不存在");
		}

		String orderType = byId.getOrderType();

		if (!orderType.equals(wmsOrder.getOrderType())){
			throw new CheckedException("单据类型不匹配");
		}

		if (OrderTypeEnum.isOrderVendorType(orderType) && wmsOrder.getVendorId() == null){
			throw new CheckedException("请选择供应商");
		}

		CheckRecordExist.checkIfExits(wmsOrder,
				WmsOrder::getVendorId,
				sysVendorService::getById);

		CheckRecordExist.checkIfExits(wmsOrder,
				WmsOrder::getCustomsId,
				sysCustomerService::getById);

//		if (OrderTypeEnum.isOrderRelationOrderType(orderType) && StringUtils.isBlank(wmsOrder.getRelationOrder())){
//			throw new CheckedException("请输入关联单号");
//		}

		wmsOrderService.lambdaQuery()
				.ne(wmsOrder.getOrderId() != null, WmsOrder::getOrderId, wmsOrder.getOrderId())
				.eq(WmsOrder::getOrderNo, wmsOrder.getOrderNo())
				.oneOpt()
				.ifPresent(e->{
				throw new CheckedException("单据编号已存在");
		});

	}

	private void checkId(WmsOrder wmsOrder) {
		CheckRecordExist.check(wmsOrder,
				WmsOrder::getOrderId,
				wmsOrderService::getById);
	}


	@Operation(summary = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{orderType}/{orderId}" )
    @PreAuthorize("@pms.hasPermission('wms_order_del_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#orderType))" )
    public R removeById(@PathVariable Integer orderId ,@PathVariable("orderType" ) String orderType) {
		checkOrderIdAndOrderType(orderId, orderType);
		WmsOrderDetail where = new WmsOrderDetail();
		where.setOrderId(orderId);
		QueryWrapper<WmsOrderDetail> wrapper = Wrappers.query(where);
		detailService.remove(wrapper);

		WmsPdTmpEntity tmpEntity = new WmsPdTmpEntity();
		tmpEntity.setOrderId(orderId+"");
		QueryWrapper<WmsPdTmpEntity> tmpWrapper = Wrappers.query(tmpEntity);
		wmsPdTmpService.remove(tmpWrapper);

		return R.ok(wmsOrderService.removeWmsOrderById(orderId));
    }

	private void checkOrderIdAndOrderType(Integer orderId, String orderType) {
		WmsOrder byId = wmsOrderService.getById(orderId);
		WmsOrderTypeLinkMvtEntity orderTypeLinkMvt = wmsOrderTypeLinkMvtService.getById(byId.getOrderTypeId());
		if (orderTypeLinkMvt == null){
			throw new CheckedException("单据单据类型不存在");
		}

		if (!orderTypeLinkMvt.getOrderType().equals(orderType)){
			throw new CheckedException("单据类型不匹配");
		}
	}

	/**
	 * 获取所有供应商
	 */
	@Operation(summary = "获取所有供应商" )
	@GetMapping("/getVenDor" )
    public R<List> getVenDor(){
		return R.ok(wmsOrderService.getVenDor());
	}



	@Operation(summary = "导出excel 表格" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_order_export_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public List<WmsOrderPageResp> export(@Valid WmsOrderPageReq req) {
		Page<WmsOrderPageResp> objectPage = new Page<>();
		objectPage.setPages(100000L);
		return wmsOrderService.getBaseMapper().getPage(objectPage, req).getRecords();
    }
}
