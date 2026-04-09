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

import cn.populartech.popular.warehouse.util.CheckRecordExist;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageResp;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailSaveOrderUpdateReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.mapper.WmsOrderMapper;
import cn.populartech.popular.warehouse.mapper.WmsStockMapper;
import cn.populartech.popular.warehouse.service.SysPartService;
import cn.populartech.popular.warehouse.service.WmsLocationService;
import cn.populartech.popular.warehouse.service.WmsPdTmpService;
import cn.populartech.popular.warehouse.service.WmsWarehouseService;
import cn.populartech.popular.warehouse.service.impl.WmsOrderDetailServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsOrderServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsOrderTypeLinkMvtServiceImpl;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.Wrapper;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-17 16:45:46
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsorderdetail" )
@Tag(description = "单据管理-项次", name = "单据管理-项次")
public class WmsOrderDetailController {

	private static Logger logger = LoggerFactory.getLogger(WmsOrderDetailController.class);
    private final WmsOrderDetailServiceImpl wmsOrderDetailService;
	private final WmsOrderServiceImpl wmsOrderService;

	private final SysPartService sysPartService;

	private final WmsWarehouseService wmsWarehouseService;

	private final WmsLocationService wmsLocationService;

	private final WmsOrderTypeLinkMvtServiceImpl wmsOrderTypeLinkMvtService;

	private final WmsPdTmpService tmpService;

	@Autowired
	private final WmsOrderMapper orderMapper;

	private final WmsStockMapper stockMapper;


	@Operation(summary = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_view_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R getWmsOrderDetailPage(Page page, @Valid WmsOrderDetailPageReq req) {
		//Page<WmsOrderDetailPageResp> pageResp = ;
    	return R.ok(wmsOrderDetailService.getIPage(page, req));
    }


	@Operation(summary = "通过id查询" )
    @GetMapping("/{orderType}/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_view_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#orderType))" )
    public R getById(@PathVariable("id" ) Integer id, @PathVariable("orderType" ) String orderType) {
		WmsOrderDetail byId = wmsOrderDetailService.getById(id);
		checkOrderType(id, orderType, byId);
		return R.ok(byId);
    }


	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping("/saveInfo")
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_add_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R save(@Valid @RequestBody WmsOrderDetailSaveOrderUpdateReq req) {
		req.setEnabled("Y");
		this.check(req);
        return R.ok(wmsOrderDetailService.saveInfo(req));
    }

	private void check(WmsOrderDetailSaveOrderUpdateReq req) {
		Integer orderId = req.getOrderId();
		WmsOrder byId = wmsOrderService.getById(orderId);
		if (byId == null){
			throw new RuntimeException("单据不存在");
		}
		String orderNo = byId.getOrderNo();
		req.setOrderNo(orderNo);

		String orderType = wmsOrderTypeLinkMvtService.getById(byId.getOrderTypeId()).getOrderType();

		if (!orderType.equals(req.getOrderType())){
			throw new RuntimeException("单据类型不匹配");
		}

		boolean needWarehouseId = OrderTypeEnum.isOrderDetailHasWarehouseIdOrderType(orderType) && req.getSourceWhid() == null;

		if (needWarehouseId){
			throw new RuntimeException("仓库ID不能为空");
		}

		boolean needTargetWarehourseId = OrderTypeEnum.isOrderDetailHasTargetWarehouseIdOrderType(orderType) && req.getTargetWhid() == null;

		if (needTargetWarehourseId){
			throw new RuntimeException("目标仓库ID不能为空");
		}

		//CheckRecordExist.check(req,
		//		WmsOrderDetail::getPartId,
		//		sysPartService::getById);

		CheckRecordExist.checkIfExits(req,
				WmsOrderDetail::getSourceWhid,
				wmsWarehouseService::getById);

		CheckRecordExist.checkIfExits(req,
				WmsOrderDetail::getTargetWhid,
				wmsWarehouseService::getById);

		CheckRecordExist.checkIfExits(req,
				WmsOrderDetail::getSourceLocid,
				wmsLocationService::getById);

		CheckRecordExist.checkIfExits(req,
				WmsOrderDetail::getTargetLocid,
				wmsLocationService::getById);

		boolean repeat = wmsOrderDetailService
				.lambdaQuery()
				.ne(req.getId() != null, WmsOrderDetail::getId, req.getId())
				.eq(WmsOrderDetail::getOrderId, req.getOrderId())
				.eq(WmsOrderDetail::getItemSeq, req.getItemSeq())
				.count() > 0;

		if (repeat){
			throw new RuntimeException("项次重复");
		}

		boolean repeatPartId = wmsOrderDetailService
				.lambdaQuery()
				.ne(req.getId() != null, WmsOrderDetail::getId, req.getId())
				.eq(WmsOrderDetail::getOrderId, req.getOrderId())
				.eq(WmsOrderDetail::getPartId, req.getPartId())
				.count() > 0;

		if (repeatPartId){
			throw new RuntimeException("料号重复");
		}

	}

	private void checkId(WmsOrderDetail wmsOrderDetail) {
		CheckRecordExist.check(wmsOrderDetail,
				WmsOrderDetail::getId,
				wmsOrderDetailService::getById);
	}



	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping("updateById")
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_edit_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public R updateById(@RequestBody WmsOrderDetailSaveOrderUpdateReq req) {
		checkId(req);
		//check(req);
        return R.ok(wmsOrderDetailService.updateWmsOrderDetailById(req));
    }


	@Operation(summary = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{orderType}/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_del_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#orderType))" )
    public R removeById(@PathVariable Integer id, @PathVariable("orderType" ) String orderType) {
		checkOrderType(id, orderType, null);
		return R.ok(wmsOrderDetailService.removeWmsOrderDetailById(id));
    }

	private void checkOrderType(Integer id, String orderType, WmsOrderDetail detail) {
		if (detail == null){
			detail = wmsOrderDetailService.getById(id);
		}
		WmsOrder wmsOrder = wmsOrderService.getById(detail.getOrderId());

		WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt = wmsOrderTypeLinkMvtService.getById(wmsOrder.getOrderTypeId());

		if (!wmsOrderTypeLinkMvt.getOrderType().equals(orderType)){
			throw new RuntimeException("单据类型不匹配");
		}
	}


    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_orderdetail_export_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
    public List<WmsOrderDetailPageResp> export(@Valid WmsOrderDetailPageReq req) {
		Page<WmsOrderDetailPageResp> pageRespPage = new Page<>();
		pageRespPage.setPages(100000L);
		Page<WmsOrderDetailPageResp> pageResp = wmsOrderDetailService.getPage(pageRespPage, req);
		return pageResp.getRecords();
    }

	@Operation(summary = "新增" )
	@SysLog("新增" )
	@PostMapping("/saveDetailInfo")
	public R saveDetailInfo( @RequestBody JSONObject req) throws Exception{
		logger.info(">>>>>>>>>" + req.toJSONString());
		PopularUser user = SecurityUtils.getUser();
		WmsOrder whereBean = new WmsOrder();
		whereBean.setOrderNo(req.getString("orderNo"));
		QueryWrapper<WmsOrder> wrapper = Wrappers.query(whereBean);
		List<WmsOrder> listBean = wmsOrderService.list(wrapper);
		if (null != listBean && listBean.size() > 0){
			throw new Exception("该盘点单号已存在，请检查！");
		}

		WmsOrder order = new WmsOrder();
		order.setOrderNo(req.getString("orderNo"));
		order.setEnabled("Y");
		order.setType(Integer.valueOf(req.getString("type")));
		order.setPdType(req.getString("pdType"));
		order.setStatus("0");
		Integer[] wasIds = new Integer[]{};
		Integer[] loIds = new Integer[]{};
		if (null != req.get("wasIds") && req.getJSONArray("wasIds").size() > 0){
			//StringBuffer sb = new StringBuffer();
			List<Integer> wasList = new ArrayList<>();
			for (int i = 0; i < req.getJSONArray("wasIds").size(); i++) {
				//sb.append(req.getJSONArray("wasIds").get(i)).append(",");
				wasList.add(req.getJSONArray("wasIds").getIntValue(i));
			}
			//order.setWarehouseId(sb.substring(0, sb.length() - 1));
			wasIds = wasList.toArray(new Integer[wasList.size()]);
		}
		if (null != req.get("loIds") && req.getJSONArray("loIds").size() > 0){
			//StringBuffer sb = new StringBuffer();
			List<Integer> loList = new ArrayList<>();
			for (int i = 0; i < req.getJSONArray("loIds").size(); i++) {
				//sb.append(req.getJSONArray("loIds").get(i)).append(",");
				loList.add(req.getJSONArray("loIds").getIntValue(i));
			}
			//order.setLocationId(sb.substring(0, sb.length() - 1));
			loIds = loList.toArray(new Integer[loList.size()]);
		}
		//List<WmsOrderDetail> list = new ArrayList<>();
		List<Integer> list = null;
		Integer[] arry = new Integer[]{};

		WmsOrderTypeLinkMvtEntity where = new WmsOrderTypeLinkMvtEntity();
		where.setOrderType(req.getString("orderType"));
		QueryWrapper mvt = Wrappers.query(where);
		WmsOrderTypeLinkMvtEntity orderTypeLinkMvt = wmsOrderTypeLinkMvtService.getOne(mvt);

		order.setOrderTypeId(orderTypeLinkMvt.getOrderTypeId());

		if (order.getType() == 2){
			//JSONArray array = req.getJSONArray("partId");
			list = req.getObject("partId", List.class);
			arry = list.toArray(new Integer[list.size()]);
			//for (int i = 0; i < array.size(); i++) {
			//	WmsOrderDetail detail = new WmsOrderDetail();
			//	detail.setPartId(array.getInteger(i));
			//	detail.setEnabled("Y");
			//	detail.setCreateTime(LocalDateTime.now());
			//	detail.setUpdateUserid(user.getId().intValue());
			//	detail.setUpdateTime(LocalDateTime.now());
			//	detail.setTenantId(user.getTenantId().intValue());
			//	list.add(detail);
			//}
		}
		order.setUpdateUserid(user.getId().intValue());
		order.setUpdateTime(LocalDateTime.now());
		if (null == order.getOrderId()) {
			//order.setStatus(req.getString("status"));
			order.setCreateUserid(user.getId().intValue());
			order.setCreateTime(LocalDateTime.now());
			order.setTenantId(user.getTenantId().intValue());
			wmsOrderDetailService.saveOrderAndDetail(order, wasIds, loIds, arry);
		} else {
			wmsOrderDetailService.updateOrderAndDetail(order, wasIds, loIds, arry);
		}
		return R.ok();
	}

	@Operation(summary = "修改" )
	@SysLog("修改" )
	@PostMapping("/updateDetailInfo")
	public R updateDetailInfo(@RequestParam("id") String detail, @RequestParam("orderId") String orderId) throws Exception {
		wmsOrderDetailService.updateDetailAndTmp(detail, orderId);
		return R.ok();
	}

	@Operation(summary = "修改" )
	@SysLog("修改" )
	@PostMapping("/submitLockStatus")
	public R submitLockStatus(@RequestBody JSONObject obj) throws Exception {
		logger.info(obj.toJSONString());
		//if (StringUtils.isNotEmpty(obj.getString("jdeNo"))){
		//	WmsStockEntity where = new WmsStockEntity();
		//	where.setJdeNo(obj.getString("jdeNo"));
		//	QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(where);
		//	WmsStockEntity entity = new WmsStockEntity();
		//	if (obj.getInteger("lockStatus") == 0){
		//		entity.setLockStatus("1");
		//	} else {
		//		entity.setLockStatus("");
		//	}
		//	stockMapper.update(entity, queryWrapper);
		//} else {
		WmsStockEntity where = new WmsStockEntity();
		where.setSysLotNo(obj.getString("sysLotNo"));
		QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(where);
		queryWrapper.ne("lock_status", "2").or().isNull("lock_status");
	//	queryWrapper.or().in("lock_status", "1").or().in("lock_status", "3").or().isNull("lock_status");
		WmsStockEntity entity = new WmsStockEntity();
		if (obj.getInteger("lockStatus") == 0){
			entity.setLockStatus("1");
		} else {
			entity.setLockStatus("");
		}
		stockMapper.update(entity, queryWrapper);
		//}
		return R.ok();
	}
}
