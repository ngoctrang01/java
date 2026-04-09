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
package cn.populartech.popular.warehouse.service.impl;


import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageResp;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageResp;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.*;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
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
@Service
public class WmsOrderDetailServiceImpl extends ServiceImpl<WmsOrderDetailMapper, WmsOrderDetail> {

	@Autowired
	private WmsOrderDetailHtMapper wmsOrderDetailHtMapper;

	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;

	@Autowired
	private WmsOrderMapper orderMapper;

	@Autowired
	private WmsPdTmpMapper wmsPdTmpMapper;

	@Autowired
	private WmsStockMapper stockMapper;


	public boolean saveInfo(WmsOrderDetail wmsOrderDetail) {
		Integer id = wmsOrderDetail.getId();
		if (id != null){
			throw new CheckedException("请不要传入id");
		}
		PopularUser user = SecurityUtils.getUser();
		wmsOrderDetail.setTenantId(user.getTenantId().intValue());
		wmsOrderDetail.setEnabled("Y");
		if(null ==wmsOrderDetail.getWarehouseId() || 0 ==wmsOrderDetail.getWarehouseId()){
			wmsOrderDetail.setWarehouseId(90);
		}
		return save(wmsOrderDetail);
	}

	public boolean updateWmsOrderDetailById(WmsOrderDetail wmsOrderDetail) {
		saveToHtById(wmsOrderDetail.getId());
		updateById(wmsOrderDetail);
		return true;
	}

	private void saveToHtById(Integer id) {
		WmsOrderDetailHt wmsOrderDetailHt = new WmsOrderDetailHt();
		BeanUtils.copyProperties(getById(id),wmsOrderDetailHt);
		wmsOrderDetailHtMapper.insert(wmsOrderDetailHt);
	}

	public Map removeWmsOrderDetailById(Integer id) {
		Map returnMap = new HashMap();
		try {
			saveToHtById(id);
			removeById(id);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
	}


	public Page<WmsOrderDetailPageResp> getPage(Page page, WmsOrderDetailPageReq req) {
		Page<WmsOrderDetailPageResp> pageRespPage = getBaseMapper().getPage(page, req);
		if (CollectionUtils.isNotEmpty(pageRespPage.getRecords())) {
			pageRespPage.getRecords().forEach(item -> {
				WmsOrderDetailTrackPageReq trackPageReq = new WmsOrderDetailTrackPageReq();
				trackPageReq.setPartId(item.getPartId());
				trackPageReq.setOrderNo(item.getOrderNo());
				trackPageReq.setOrderSource(WmsOrderTrackServiceImpl.COMMON_ORDER_SOURCE);
				Page<WmsOrderDetailTrackPageResp> respPage = wmsOrderTrackService.getWmsOrderDetailTrackPage(new Page<>(1,Integer.MAX_VALUE,false), trackPageReq);
				List<WmsOrderDetailTrackPageResp> records = respPage.getRecords();
				item.setList(records);
			});
		}
		return pageRespPage;
	}

	@DSTransactional
	public void saveOrderAndDetail(WmsOrder order, Integer[] wasIds, Integer[] loIds, Integer[] detail){
		orderMapper.insert(order);
		if (null != wasIds && wasIds.length > 0) {
			orderMapper.insertPdWarehouse(order.getOrderId(),wasIds);
		}
		if (null != loIds && loIds.length > 0) {
			orderMapper.insertPdLocation(order.getOrderId(),loIds);
		}
		List<Map> list = orderMapper.selectGroupByDetail(order, wasIds, loIds, detail);
		for (int i = 0; i < list.size(); i++) {
			WmsOrderDetail d = new WmsOrderDetail();
			d.setOrderId(order.getOrderId());
			d.setOrderNo((String) list.get(i).get("LOT_NO"));
			d.setPartId((Integer) list.get(i).get("PART_ID"));
			d.setIssueQty((BigDecimal) list.get(i).get("totalNum"));
			d.setWarehouseId((Integer) list.get(i).get("WAREHOUSE_ID"));
			//d.setLocationId((Integer) list.get(i).get("LOCATION_ID"));
			d.setWorkOrder((String) list.get(i).get("jde_no"));
			if (order.getOrderTypeId() == 100185) {
				d.setStatus(3);
			}
			baseMapper.insert(d);
			WmsStockEntity where = new WmsStockEntity();
			where.setPartId((Integer) list.get(i).get("PART_ID"));
			where.setLotNo((String) list.get(i).get("LOT_NO"));
			where.setWarehouseId((long) list.get(i).get("WAREHOUSE_ID"));
			where.setLocationId((Integer) list.get(i).get("LOCATION_ID"));
			where.setStatus(1);
			QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
			List<WmsStockEntity> entityList = stockMapper.selectList(wrapper);
			List<Integer> integerList = new ArrayList<>();
			for (WmsStockEntity entity:entityList) {
				integerList.add(entity.getId());
				//entity.setStatus(3);
				//stockMapper.updateById(entity);
			}
			Integer[] array = integerList.toArray(new Integer[integerList.size()]);
			orderMapper.insertPdTmp(order.getOrderId(),order.getCreateUserid(), array, d.getId()+"");
		}
	}

	@DSTransactional
	public void updateOrderAndDetail(WmsOrder order, Integer[] wasIds, Integer[] loIds, Integer[] detail){
		orderMapper.updateById(order);

		if (null != wasIds && wasIds.length > 0) {
			orderMapper.delPdWarehouse(order.getOrderId());
			orderMapper.insertPdWarehouse(order.getOrderId(),wasIds);
		}
		if (null != loIds && loIds.length > 0) {
			orderMapper.delPdLocation(order.getOrderId());
			orderMapper.insertPdLocation(order.getOrderId(),loIds);
		}

		orderMapper.deleteDetail(order.getOrderId());
		orderMapper.deletePdTmp(order.getOrderId());
		List<Map> list = orderMapper.selectGroupByDetail(order, wasIds, loIds, detail);
		for (int i = 0; i < list.size(); i++) {
			WmsOrderDetail d = new WmsOrderDetail();
			d.setOrderId(order.getOrderId());
			d.setOrderNo((String) list.get(i).get("LOT_NO"));
			d.setPartId((Integer) list.get(i).get("PART_ID"));
			d.setIssueQty((BigDecimal) list.get(i).get("totalNum"));
			d.setWarehouseId((Integer) list.get(i).get("WAREHOUSE_ID"));
			//d.setLocationId((Integer) list.get(i).get("LOCATION_ID"));
			d.setWorkOrder((String) list.get(i).get("jde_no"));
			if (order.getOrderTypeId() == 100185) {
				d.setStatus(3);
			}
			baseMapper.insert(d);
			WmsStockEntity where = new WmsStockEntity();
			where.setPartId((Integer) list.get(i).get("PART_ID"));
			where.setLotNo((String) list.get(i).get("LOT_NO"));
			where.setWarehouseId((long) list.get(i).get("WAREHOUSE_ID"));
			where.setLocationId((Integer) list.get(i).get("LOCATION_ID"));
			where.setStatus(1);
			QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
			List<WmsStockEntity> entityList = stockMapper.selectList(wrapper);
			List<Integer> integerList = new ArrayList<>();
			for (WmsStockEntity entity:entityList) {
				integerList.add(entity.getId());
			}
			Integer[] array = integerList.toArray(new Integer[integerList.size()]);
			orderMapper.insertPdTmp(order.getOrderId(),order.getCreateUserid(), array, d.getId()+"");
		}
	}

	@DSTransactional
	public void updateDetailAndTmp(String detail, String orderId) throws Exception{
		if (StringUtils.isNotEmpty(detail)) {
			WmsOrderDetail deta = baseMapper.selectById(Integer.valueOf(detail));

			WmsPdTmpEntity tmpWhere = new WmsPdTmpEntity();
			tmpWhere.setOrderId(deta.getOrderId()+"");
			QueryWrapper<WmsPdTmpEntity> wrapper = Wrappers.query(tmpWhere);
			List<WmsPdTmpEntity> tmpList = wmsPdTmpMapper.selectList(wrapper);
			//int totalNum = 0;
			for (int i = 0; i < tmpList.size(); i++) {
				if (tmpList.get(i).getPdNum().intValue() ==0){
					WmsStockEntity entity = new WmsStockEntity();
					entity.setId(Integer.valueOf(tmpList.get(i).getStockId()));
					//entity.setQty(tmpList.get(i).getPdNum());
					entity.setStatus(7);
					stockMapper.updateById(entity);
				} else {
					//totalNum = Integer.valueOf(tmpList.get(i).getPdNum());
					WmsStockEntity entity = new WmsStockEntity();
					entity.setId(Integer.valueOf(tmpList.get(i).getStockId()));
					entity.setQty(tmpList.get(i).getPdNum());
					entity.setStatus(1);
					stockMapper.updateById(entity);
				}
			}
			//deta.setIssueQty(deta.getActualQty());
			deta.setStatus(4);
			baseMapper.updateById(deta);
		} else if (StringUtils.isNotEmpty(orderId)){
			WmsOrderDetail where = new WmsOrderDetail();
			where.setOrderId(Integer.valueOf(orderId));
			QueryWrapper<WmsOrderDetail> wrappers = Wrappers.query(where);
			List<WmsOrderDetail> list = baseMapper.selectList(wrappers);
			if (null != list && list.size() > 0){
				for (WmsOrderDetail d : list) {
					WmsOrderDetail deta = baseMapper.selectById(Integer.valueOf(d.getId()));

					WmsPdTmpEntity tmpWhere = new WmsPdTmpEntity();
					tmpWhere.setOrderId(deta.getOrderId()+"");
					tmpWhere.setDetailId(d.getId()+"");
					QueryWrapper<WmsPdTmpEntity> wrapper = Wrappers.query(tmpWhere);
					List<WmsPdTmpEntity> tmpList = wmsPdTmpMapper.selectList(wrapper);
					//int totalNum = 0;
					for (int i = 0; i < tmpList.size(); i++) {
						WmsStockEntity entity = new WmsStockEntity();
						if (tmpList.get(i).getPdNum().intValue() ==0){
							entity.setStatus(7);
						}else{
							entity.setStatus(1);
						}
						//totalNum = Integer.valueOf(tmpList.get(i).getPdNum());
						entity.setId(Integer.valueOf(tmpList.get(i).getStockId()));
						entity.setQty(tmpList.get(i).getPdNum());
						stockMapper.updateById(entity);
					}
					//deta.setIssueQty(deta.getActualQty());
					deta.setStatus(4);
					baseMapper.updateById(deta);
				}
			}
		}
	}



	public IPage getIPage(Page page, WmsOrderDetailPageReq req) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId", user.getTenantId().intValue());
		paramMap.put("orderId", req.getOrderId());
		paramMap.put("partNo", req.getPartNo());
		paramMap.put("warehouseName", req.getWarehouseName());
		paramMap.put("status", req.getStatus());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if (0 == pageSize) {
			pageSize = 10;
		}
		long start = (current - 1) * pageSize;
		paramMap.put("start", start);
		paramMap.put("end", start + pageSize);
		List<Map> modeList = orderMapper.getWmsOrderDetail(paramMap);
		int count = orderMapper.getWmsOrderDetailCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}

	@DSTransactional
	public void updateStock(Map map, WmsOrderDetail detail){
		baseMapper.updateById(detail);
		orderMapper.updateStock(map);

	}

}
