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
import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.WmsReelMergeReq;
import cn.populartech.popular.warehouse.dto.WmsReelSplitReq;
import cn.populartech.popular.warehouse.dto.app.AppStockScanReq;
import cn.populartech.popular.warehouse.dto.app.AppStockScanResp;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.*;

import cn.populartech.popular.warehouse.service.WmsInspectService;
import cn.populartech.popular.warehouse.service.WmsLocationService;
import cn.populartech.popular.warehouse.util.QrcodeUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;

import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@Service
public class WmsStockServiceImpl extends ServiceImpl<WmsStockMapper, WmsStockEntity> {

	@Autowired
	private GSnStatusServiceImpl gSnStatusService;

	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;
	@Autowired
	private WmsStockSplitTrackServiceImpl wmsStockSplitTrackService;

	@Autowired
	private WmsLocationServiceImpl wmsLocationService;

	@Autowired
	private WmsWarehouseServiceImpl wmsWarehouseService;

	@Autowired
	private WmsOrderDetailServiceImpl detailService;

	@Autowired
	private WmsOrderServiceImpl orderService;

	@Autowired
	private WmsOutStockMapper outStockMapper;

	@Autowired
	private WmsPdTmpMapper tmpMapper;

	@Autowired
	private WmsLocationService locationService;

	@Autowired
	private WmsInspectService inspectService;

	@Autowired
	private WmsInspectRelMapper relMapper;

	@Autowired
	private WmsPackageRecordMapper packageMapper;
	@Autowired
	private  WmsStockHtMapper wmsStockHtMapper;

	@Autowired
	private  WmsRecheckHtMapper wmsRecheckHtMapper;



	public List<WmsStockEntity> getWmsStockByLocationId(Integer locationId) {
		return lambdaQuery().eq(WmsStockEntity::getLocationId, locationId).list();
	}

	@DSTransactional
	public Boolean split(@Valid WmsReelSplitReq req) {
		Integer id = req.getId();
		WmsStockEntity byId = getById(id);
		String reelNo = byId.getReelNo();
		checkBeforeSplit(req, byId);
		int numberPerReel = req.getQty() / req.getReelAmount();
		Integer maxIndex  =  wmsStockSplitTrackService.getMaxIndex(reelNo);
		if (maxIndex==null){
			maxIndex = 0;
		}
		for (Integer i = maxIndex+1; i <= req.getReelAmount()+maxIndex; i++) {
			String newReelNo = reelNo + "-" + i;
			WmsStockEntity wmsStockEntity = new WmsStockEntity();
			BeanUtils.copyProperties(byId, wmsStockEntity);
			wmsStockEntity.setReelNo(newReelNo);
			wmsStockEntity.setId(null);
			wmsStockEntity.setQty(new BigDecimal(numberPerReel));
			save(wmsStockEntity);
			WmsStockSplitTrackEntity wmsStockSplitTrackEntity = new WmsStockSplitTrackEntity();
			wmsStockSplitTrackEntity.setSplitIndex(i);
			wmsStockSplitTrackEntity.setReelNo(newReelNo);
			wmsStockSplitTrackEntity.setParentReelNo(reelNo);
			wmsStockSplitTrackService.save(wmsStockSplitTrackEntity);
		}
		WmsStockEntity update = new WmsStockEntity();
		update.setId(id);
		update.setQty(byId.getQty().subtract(new BigDecimal(req.getQty())));
		updateById(update);
		return Boolean.TRUE;
	}

	private void checkBeforeSplit(WmsReelSplitReq req, WmsStockEntity byId) {

		if (byId ==null){
			throw new CheckedException("记录不存在");
		}
		String reelNo = byId.getReelNo();
		boolean exits = wmsOrderTrackService.lambdaQuery().eq(WmsOrderTrackEntity::getReelNo, reelNo).count() > 0;
		if (!exits){
			throw new CheckedException("料卷还未收料，不能拆分");
		}
		boolean notCommit = wmsOrderTrackService.lambdaQuery().eq(WmsOrderTrackEntity::getReelNo, reelNo).ne(WmsOrderTrackEntity::getStatus,1).count() > 0;
		if (notCommit){
			throw new CheckedException("料卷还未提交，不能拆分");
		}
		if (byId.getQty().compareTo(new BigDecimal(req.getQty().intValue())) == -1){
			throw new CheckedException("拆分数量不能大于原数量");
		}
		if (req.getQty() % req.getReelAmount() != 0){
			throw new CheckedException("每卷拆分的数量必须为整数，当前除不尽");
		}
	}

	@DSTransactional
	public Boolean merge(WmsReelMergeReq req) {
		WmsStockEntity from = getById(req.getFromId());
		WmsStockEntity to = getById(req.getToId());

		if (req.getFromId().equals(req.getToId())){
			throw new CheckedException("不能合并到自己");
		}

		if (from == null || to == null){
			throw new CheckedException("记录不存在");
		}

		// 比对供应商 批次 datecode 要相同
		if (from.getVendorId() != null && !from.getVendorId().equals(to.getVendorId())){
			throw new CheckedException("供应商不同，不能合并");
		}
		if (from.getLotNo() != null && !from.getLotNo().equals(to.getLotNo())){
			throw new CheckedException("批次不同，不能合并");
		}
		if (from.getDatecode() != null && !from.getDatecode().equals(to.getDatecode())){
			throw new CheckedException("datecode不同，不能合并");
		}
		if (!from.getStatus().equals(to.getStatus())){
			throw new CheckedException("状态不相同，不能合并");
		}
		removeById(from);
		WmsStockEntity toUpdate = new WmsStockEntity();
		toUpdate.setId(to.getId());
		toUpdate.setQty(from.getQty().add(to.getQty()));
		this.updateById(toUpdate);
		return Boolean.TRUE;
	}

	@Override
	public boolean removeById(WmsStockEntity from) {
		getBaseMapper().saveToHtById(from.getId());
		return super.removeById(from.getId());
	}

	@Override
	public boolean updateById(WmsStockEntity toUpdate) {
		//getBaseMapper().saveToHtById(toUpdate.getId());
		return super.updateById(toUpdate);
	}

	@DSTransactional
	public AppStockScanResp changeLocation(AppStockScanReq req) {

		String locationNo = req.getLocationNo();
		if (StringUtils.isBlank(locationNo)){
			throw new CheckedException("请输入库位");
		}

		List<String> reelNos = getReelNos(req);

		if (CollectionUtils.isEmpty(reelNos)){
			throw new CheckedException("料卷不存在,请检查料卷是否存在");
		}

		AppStockScanResp appStockScanResp = null;
		for (String reelNo : reelNos) {
			WmsStockEntity byReelNo = getByReelNo(reelNo);
			if (byReelNo == null){
				throw new CheckedException("料卷不存在");
			}
			Integer oldLocationId = byReelNo.getLocationId();
			long warehouseId = byReelNo.getWarehouseId();
			WmsWarehouse byId = wmsWarehouseService.getById(warehouseId);
			if (byId == null){
				throw new CheckedException("仓库不存在");
			}
			WmsLocation newLocation = wmsLocationService.getLocationByNo(warehouseId, locationNo);
			if (newLocation == null){
				throw new CheckedException("储位不存在");
			}
			byReelNo.setLocationId(newLocation.getLocationId());
			updateById(byReelNo);

			if (appStockScanResp == null){
				appStockScanResp = new AppStockScanResp();
				appStockScanResp.setQrcodeMsg(req.getQrcodeMsg());
				WmsLocation oldLocation = wmsLocationService.getById(oldLocationId);
				appStockScanResp.setWarehouseName(byId.getWarehouseName());
				appStockScanResp.setSourceLocationName(oldLocation.getLocationName());
				appStockScanResp.setTargetLocationName(newLocation.getLocationName());
			}
		}
		return appStockScanResp;
	}

	@NotNull
	private List<String> getReelNos(AppStockScanReq req) {
		ReelQrcodeContent reelQrcodeContent = QrcodeUtils.parseReelQrcode(req.getQrcodeMsg());
		List<String> reelNos = new ArrayList<>();
		if (reelQrcodeContent.getReelType() == 1){
			reelNos.add(reelQrcodeContent.getReelNo());
		} else if (reelQrcodeContent.getReelType() == 2){
			reelNos = gSnStatusService.getByScanNo(reelQrcodeContent.getReelNo()).stream().map(e->e.getBoxNo()).collect(Collectors.toList());
		}
		return reelNos;
	}

	public WmsStockEntity getByReelNo(String reelNo) {
		return lambdaQuery().eq(WmsStockEntity::getReelNo, reelNo).one();
	}

	@DSTransactional
	public void appDisable(AppStockScanReq req) {
		List<String> reelNos = getReelNos(req);
		for (String reelNo : reelNos) {
			WmsStockEntity byReelNo = getByReelNo(reelNo);
			if (byReelNo == null){
				throw new CheckedException("料卷不存在");
			}
			byReelNo.setStatus(2);
			updateById(byReelNo);
		}
	}

	@DSTransactional
	public void appEnable(AppStockScanReq req) {
		List<String> reelNos = getReelNos(req);
		for (String reelNo : reelNos) {
			WmsStockEntity byReelNo = getByReelNo(reelNo);
			if (byReelNo == null){
				throw new CheckedException("料卷不存在");
			}
			byReelNo.setStatus(1);
			updateById(byReelNo);
		}
	}

	@DSTransactional
	public void enabledById(List<Integer> ids) {
		if (ids == null || ids.size() == 0){
			throw new CheckedException("请选择要启用的记录");
		}
		List<WmsStockEntity> list = listByIds(ids);
		for (WmsStockEntity wmsStockEntity : list) {
			wmsStockEntity.setStatus(0);
			updateById(wmsStockEntity);
		}
	}

	public void disableById(List<Integer> ids) {
		if (ids == null || ids.size() == 0){
			throw new CheckedException("请选择要禁用的记录");
		}
		List<WmsStockEntity> list = listByIds(ids);
		for (WmsStockEntity wmsStockEntity : list) {
			wmsStockEntity.setStatus(2);
			updateById(wmsStockEntity);
		}
	}

	@DSTransactional
	public void removeByIdsAndToHt(List<Integer> toList) {
		if (toList == null || toList.size() == 0){
			throw new CheckedException("请选择要删除的记录");
		}
		for (Integer id : toList) {
			getBaseMapper().deleteHtById(id);
		}
		removeByIds(toList);
	}


	@DSTransactional
	public int delStockTmpInfo(JSONObject object) throws Exception {
		String partNo = object.getString("partNo");
		String vendorNo = object.getString("vendorNo");
		String lotNo = object.getString("lotNo");
		String serialNumber = object.getString("serialNumber");
		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)) {
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		List<Map> htList = baseMapper.selectStockTmp(relNo, "0", null);
		if (null == htList && htList.size() <= 0){
			throw new Exception("该料号未被扫描！");
		}

		Integer id = (Integer) htList.get(0).get("id");
		baseMapper.delStockTmpInfo(id);
		return id;
	}

	@DSTransactional
	public List<Map> selectStockTmpList(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		//if (null != object && null != object.get("warehouseId") ){
			Integer warehouseId = object.getInteger("warehouseId");
			Integer locationId = object.getInteger("locationId");
			String type = object.getString("stockType");
			if (StringUtils.isBlank(type)){
				type = "C";
			}
			return baseMapper.selectStockTmpList(warehouseId, locationId, 0, user.getId().intValue(), type);
		//} else {
		//	throw new Exception("输入数据为空！");
		//}
	}

	@DSTransactional
	public JSONObject selectStockHisList(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		//if (null != object && null != object.get("warehouseId") && null != object.get("locationId")){
		Integer warehouseId = object.getInteger("warehouseId");
		Integer locationId = object.getInteger("locationId");

		String type = object.getString("type");

		if (StringUtils.isBlank(type)){
			type = "C";
		}

		JSONObject obj = new JSONObject();
			List<Map> list = baseMapper.selectStockTmpList(warehouseId, locationId, 2, user.getId().intValue(), type);
			if (null != list && list.size() > 0){
				for (int i = 0; i < list.size(); i++) {
					if (null == obj.get(list.get(i).get("partNo"))){
						List newList = new ArrayList();
						newList.add(list.get(i));
						obj.put((String) list.get(i).get("partNo"), newList);
					} else {
						((List)obj.get(list.get(i).get("partNo"))).add(list.get(i));
					}
				}
			}
			return obj;
		//} else {
		//	throw new Exception("输入数据为空！");
		//}
	}

	/**
	 * [{
	 * 	"serialNumber","流水号"
	 * 	"partId":"料号",
	 * 	"qty":"数量",
	 * 	"unit":"单位",
	 * 	"lotNo":"供应商批号",
	 * 	"produceDate":"生产日期",
	 * 	"datecode":"保质期",
	 * 	"vendorId":"供应商代码",
	 * 	"sendDate":"发货日期",
	 * 	"warehouseId":"仓库id",
	 * 	"locationId":"储位id",
	 * 	"remark":"备注"
	 * }]
	 * @param
	 * @return
	 */
	@DSTransactional
	public List<Map> saveMaterialInfo(JSONObject object) throws Exception {
		List<Map> list = new ArrayList<>();
		if (null != object && null != object.getJSONArray("data") && object.getJSONArray("data").size() > 0){
			PopularUser user = SecurityUtils.getUser();
			JSONArray array = object.getJSONArray("data");
			for (int i = 0; i < array.size(); i++) {
				WmsStockEntity entity = new WmsStockEntity();
				entity.setSerialNumber(array.getJSONObject(i).getString("serialNumber"));

				String partNo = array.getJSONObject(i).getString("partNo");
				List<Map> partList = baseMapper.selectPartByPartNo(partNo);
				if (null != partList && partList.size() > 0){
					entity.setPartId((Integer) partList.get(0).get("part_id"));
				} else {
					throw new Exception("根据该料号找不到数据，请检查!");
				}

				entity.setQty(array.getJSONObject(i).getBigDecimal("qty"));
				entity.setUnit(array.getJSONObject(i).getString("unit"));
				entity.setLotNo(array.getJSONObject(i).getString("lotNo"));
				String produceDate = array.getJSONObject(i).getString("produceDate");
				produceDate =produceDate.replaceAll("/","-");
				entity.setProduceDate(produceDate);
				entity.setDatecode(array.getJSONObject(i).getString("datecode"));
				entity.setStockType(array.getJSONObject(i).getString("stockType"));
				entity.setStationNo(array.getJSONObject(i).getString("weight"));
				entity.setSecureDate(array.getJSONObject(i).getString("secureDate"));
				entity.setJdeNo(array.getJSONObject(i).getString("jdeNo"));
				entity.setStatus(1);

				String vendorNo = array.getJSONObject(i).getString("vendorNo");
				List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);

				//获取仓库角色列表
				boolean isRole = false;
				List<Map> roleList = baseMapper.getSysDictListByDictType("Warehousing_role",user.getTenantId().intValue());
				if(null !=roleList && roleList.size()>0){
					List roleCodeList = new ArrayList();
					for(int l = 0 ;l<roleList.size();l++){
						roleCodeList.add(roleList.get(l).get("item_value"));
					}
					List<Map> mapList = baseMapper.getUserRoleByCodeList(user.getId().intValue(),roleCodeList);
					if(null != mapList &&mapList.size()>0){
						//包含有配置角色
						isRole=true;
					}
				}
				String maxProduceDate="";
				if (null != vendorList && vendorList.size() > 0){
					entity.setVendorId((Integer) vendorList.get(0).get("vendor_id"));
					 maxProduceDate = baseMapper.getMaxProduceDate((Integer) partList.get(0).get("part_id"),entity.getVendorId());
					//array.getJSONObject(i).getString("stockType").equals("C") &&
				}else{
					if(array.getJSONObject(i).getString("stockType").equals("C")){
						throw new Exception("供应商编码为空!");
					}
					 maxProduceDate = baseMapper.getMaxProduceDate((Integer) partList.get(0).get("part_id"),null);
				}
				if (!isRole&& StringUtils.isNotEmpty(maxProduceDate)
						&& StringUtils.isNotEmpty(array.getJSONObject(i).getString("produceDate"))
						&& maxProduceDate.compareTo(array.getJSONObject(i).getString("produceDate")) > 0){
					throw new Exception("该物料生产时间比库存物料时间早，请检查!");
				}
				entity.setSendDate(array.getJSONObject(i).getString("sendDate"));
				entity.setWarehouseId(array.getJSONObject(i).getLong("warehouseId"));
				entity.setLocationId(array.getJSONObject(i).getInteger("locationId"));
				entity.setRemark(array.getJSONObject(i).getString("remark"));
				entity.setTenantId(user.getTenantId().intValue());
				entity.setProductName(array.getJSONObject(i).getString("productName"));
				entity.setInstockTime(LocalDateTime.now());
				entity.setUpdateUserid(user.getId().intValue());
				entity.setUpdateTime(LocalDateTime.now());

				String relNo = "";

				if (StringUtils.isNotEmpty(vendorNo)) {
					relNo = partNo + "-" + vendorNo + "-" + entity.getLotNo() + "-" + entity.getSerialNumber();
				} else {
					relNo = partNo + "-" + (StringUtils.isEmpty(entity.getLotNo()) ?"null":entity.getLotNo()) + "-" + entity.getSerialNumber();
				}
				entity.setReelNo(relNo);
				List<Map> htList = baseMapper.selectStockTmp(entity.getReelNo(), "0", null);
				//List<Map> htListTen = baseMapper.selectStockTmp(entity.getReelNo(), null, user.getTenantId().intValue());
				WmsStockEntity wmsStockEntity = new WmsStockEntity();
				wmsStockEntity.setReelNo(relNo);
				wmsStockEntity.setTenantId(user.getTenantId().intValue());
				//wmsStockEntity.setStatus(1);
				QueryWrapper<WmsStockEntity> stockWrapper = Wrappers.query(wmsStockEntity);
				List<WmsStockEntity> stockEntities = baseMapper.selectList(stockWrapper);

				if ((null != htList && htList.size() > 0) ){
					throw new Exception("该材料已扫描过，请勿重复扫描！");
				}
				if(null != stockEntities && stockEntities.size() > 0){
					int status = stockEntities.get(0).getStatus();
					if(status ==2){
						// 已经出库 删除wms_stock表数据
						baseMapper.delete(stockWrapper);
					}else{
						throw new Exception("该材料已在库，请勿重新扫码！");
					}

				}

				entity.setStatus(0);
				baseMapper.insertStockInfo(entity);
				Map map = new HashMap();
				map.put(entity.getSerialNumber(), entity.getId());
				list.add(map);
			}
		}
		return list;
	}

	@DSTransactional
	public Map getStockInfo(JSONObject object) throws Exception {

		String relNo = "";
		String partNo = object.getString("partNo");
		String vendorNo = object.getString("vendorNo");
		String lotNo = object.getString("lotNo");
		String serialNumber = object.getString("serialNumber");

		if (StringUtils.isNotEmpty(vendorNo)) {
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" +(StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		Map map = baseMapper.getStockInfo(relNo);

		if (null == map || map.isEmpty()){
			throw new Exception("物料不在库存！");
		}

		return map;
	}

	@DSTransactional
	public List<Map> getInputStockList(JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		String type = jsonParam.getString("stockType");
		return inspectService.getInputStockList(user.getTenantId().intValue(), type);
	}

	@DSTransactional
	public void submitStockInfo(JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		Integer inspectId = jsonParam.getInteger("inspectId");
		Integer result = jsonParam.getInteger("result");
		String buLiang = jsonParam.getString("buLiang");

		WmsInspectEntity inspectEntity = inspectService.getById(inspectId);

		WmsInspectRelEntity where = new WmsInspectRelEntity();
		where.setInspectId(inspectId);
		QueryWrapper<WmsInspectRelEntity> wrapper = Wrappers.query(where);
		List<WmsInspectRelEntity> list = relMapper.selectList(wrapper);
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String formattedDate = currentDate.format(formatter);

		Long warehouseId = null;
		if (StringUtils.isNotEmpty(buLiang)){
			List<Map> maps = baseMapper.getWarehouseBeanByCode(buLiang);
			if (null != maps && maps.size() > 0) {
				warehouseId = (long) maps.get(0).get("WAREHOUSE_ID");
			}
		}
		String inspectType= inspectEntity.getInspectType();

		for (WmsInspectRelEntity e : list) {
			//WmsStockHtEntity stock = wmsStockHtMapper.selectById(e.getStockId());
			WmsStockEntity entity = new WmsStockEntity();
			//if (null == stock){
			//	continue;
			//}
			if (null == inspectEntity.getReCheck() || inspectEntity.getReCheck() == 1) {

				entity.setId(e.getStockId());
//				if (0 == result) {
//					entity.setStatus(2);
//				} else {
//					entity.setStatus(1);
//				}
				entity.setStatus(1);
				entity.setLevel(jsonParam.getString("level"));

				if (null != warehouseId){
					entity.setWarehouseId(warehouseId);
					if("IQC".equals(inspectType)){
						entity.setLocationId(4153);
					}else{
						entity.setLocationId(4182);
					}

				}

				//WmsStockEntity stockWhere = new WmsStockEntity();
				//stockWhere.setReelNo(stock.getReelNo());
				//QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(stockWhere);
				baseMapper.updateById(entity);
			} else {
				WmsRecheckHtEntity reHtWhere = wmsRecheckHtMapper.selectById(e.getStockId());
				WmsStockEntity stock = new WmsStockEntity();
				stock.setLockStatus("");
				stock.setStatus(1);
				if (0 == result){
					//stock.setStatus(2);
				} else {

					stock.setProduceDate(formattedDate);
				}
				if (null != warehouseId){
					stock.setWarehouseId(warehouseId);
					if("IQC".equals(inspectType)){
						entity.setLocationId(4153);
					}else{
						entity.setLocationId(4182);
					}
				}
				stock.setLevel(jsonParam.getString("level"));
				WmsStockEntity stockWhere =  new WmsStockEntity();
				stockWhere.setReelNo(reHtWhere.getReelNo());
				QueryWrapper<WmsStockEntity> whereQuery = Wrappers.query(stockWhere);
				baseMapper.update(stock, whereQuery);

				reHtWhere.setStatus(1);
				wmsRecheckHtMapper.updateById(reHtWhere);
			}
		}
		WmsInspectEntity inspect = new WmsInspectEntity();
		inspect.setInspectId(inspectId);
		inspect.setStatus(3);
		inspectService.updateById(inspect);
	}

	@DSTransactional
	public void saveToStockInfo(JSONObject object) throws Exception {
		if (null != object && null != object.get("data")){
			List<Integer> list = object.getObject("data", List.class);
			Integer[] arry = list.toArray(new Integer[list.size()]);

			WmsStockHtEntity whereStock = new WmsStockHtEntity();
			QueryWrapper<WmsStockHtEntity> stockWrapper = Wrappers.query(whereStock);
			stockWrapper.in("ID", list);
			List<WmsStockHtEntity> stockHtEntities =wmsStockHtMapper.selectList(stockWrapper);
			//List stockList = new ArrayList();

			//baseMapper.insertWmsStockTable(arry);
			PopularUser user = SecurityUtils.getUser();

//			WmsStockEntity whereStock = new WmsStockEntity();
//			QueryWrapper<WmsStockEntity> stockWrapper = Wrappers.query(whereStock);
//			stockWrapper.in("ID", list);
//			List<WmsStockEntity> stockEntities =baseMapper.selectList(stockWrapper);
			//if (stockEntities.get(0).getStockType().equals("C") || stockEntities.get(0).getStockType().equals("P"))
				LocalDateTime time1 = LocalDateTime.now();
				String dateStr = time1.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
				Map map = new HashMap();
				Map insertMap = new HashMap();
				for (WmsStockHtEntity e : stockHtEntities) {
					WmsStockEntity entity = new WmsStockEntity();
					BeanUtils.copyProperties(e,entity);
					entity.setId(null);
					if ("C".equals(e.getStockType())) {
						if (map.get(e.getPartId()) == null) {
							WmsStockEntity lotHt = new WmsStockEntity();
							lotHt.setPartId(entity.getPartId());
							lotHt.setVendorId(entity.getVendorId());
							lotHt.setLotNo(entity.getLotNo());
							QueryWrapper<WmsStockEntity> htEntityQueryWrapper = Wrappers.query(lotHt);
							htEntityQueryWrapper.notIn("ID", list);
							htEntityQueryWrapper.apply(" DATE(INSTOCK_TIME) = DATE(NOW())", null);

							List<WmsStockEntity> htEntities = baseMapper.selectList(htEntityQueryWrapper);
							if (null != htEntities && htEntities.size() > 0) {
								entity.setSysLotNo(htEntities.get(0).getSysLotNo());
							}
							if (StringUtils.isBlank(entity.getSysLotNo())){
								Integer count = baseMapper.selectStockTmpCount(user.getTenantId().intValue());
								int num = count + 1;
								String sysLotNo = "";
								if ((num + "").length() == 1) {
									sysLotNo = "YL" + dateStr + "0" + num;
								} else {
									sysLotNo = "YL" + dateStr + num;
								}
								entity.setSysLotNo(sysLotNo);
								map.put(e.getPartId(), sysLotNo);
							}
						} else {
							entity.setSysLotNo((String) map.get(e.getPartId()));
						}
					} else {
						entity.setSysLotNo(e.getLotNo());
					}
				//	baseMapper.updateById(e);
					//stockList.add();
					WmsInspectRelEntity relEntity = new WmsInspectRelEntity();

					WmsInspectEntity inspectEntity = new WmsInspectEntity();
					WmsInspectEntity where = new WmsInspectEntity();
					where.setInspectCode(StringUtils.isBlank(entity.getSysLotNo()) == true ? entity.getLotNo() : entity.getSysLotNo());
					QueryWrapper<WmsInspectEntity> queryWrapper = Wrappers.query(where);
					List<WmsInspectEntity> inspectList = inspectService.list(queryWrapper);
					if (null != inspectList && inspectList.size() > 0){
						if (null != inspectList.get(0) ){
							if (inspectList.get(0).getIsQualify() != null) {
								entity.setStatus(1);
								if (inspectList.get(0).getIsQualify() == 0){

								} else{
									List<Map> maps = baseMapper.getWarehouseBeanByCode("OQ01");
									if (null != maps && maps.size() > 0) {
										String inspectType = inspectList.get(0).getInspectType();
										entity.setWarehouseId((long)maps.get(0).get("WAREHOUSE_ID"));
										if("IQC".equals(inspectType)){
											entity.setLocationId(4153);
										}else{
											entity.setLocationId(4182);
										}
									}
								}
							}
							entity.setLevel(inspectList.get(0).getLevel());
							inspectEntity.setInspectCode(inspectList.get(0).getInspectCode());
							insertMap.put(inspectList.get(0).getInspectCode()+"_"+e.getPartId(), inspectList.get(0).getInspectId());
							relEntity.setInspectId(inspectList.get(0).getInspectId());
						}
					}
					baseMapper.insert(entity);
					relEntity.setStockId(entity.getId());

					if (StringUtils.isBlank(inspectEntity.getInspectCode())) {
						inspectEntity.setInspectCode(StringUtils.isBlank(entity.getSysLotNo()) == true ? entity.getLotNo() : entity.getSysLotNo());
					}
					inspectEntity.setPartId(e.getPartId() + "");
					if (stockHtEntities.get(0).getStockType().equals("C")) {
						inspectEntity.setInspectType("IQC");
						inspectEntity.setInspectProcess("IQC");
					} else {
						List<Map> partLit = baseMapper.selectPartByPartId(stockHtEntities.get(0).getPartId());
						if((int)(partLit.get(0).get("part_type"))==1){
							inspectEntity.setInspectType("QC");
						}else{
							inspectEntity.setInspectProcess("BQC");
						}

					}
					inspectEntity.setStatus(0);
					inspectEntity.setCreateBy(user.getId().intValue() + "");
					inspectEntity.setUpdateBy(user.getId().intValue() + "");
					inspectEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
					inspectEntity.setCreateTime(LocalDateTime.now());
					inspectEntity.setUpdateTime(LocalDateTime.now());
					inspectEntity.setReCheck(1);
					if (null == insertMap.get(inspectEntity.getInspectCode()+"_"+e.getPartId())) {
						inspectService.save(inspectEntity);
						insertMap.put(inspectEntity.getInspectCode()+"_"+e.getPartId(), inspectEntity.getInspectId());
						relEntity.setInspectId(inspectEntity.getInspectId());
					} else {
						relEntity.setInspectId((Integer) insertMap.get(inspectEntity.getInspectCode()+"_"+e.getPartId()));
					}
					relMapper.insert(relEntity);
				}
			//}

			baseMapper.delWmsStockTable(arry, 2);

			if (null != object.get("isPackage")){
				for (Integer ids : list) {
					WmsPackageRecordEntity entity = new WmsPackageRecordEntity();
					entity.setStockId(ids);
					entity.setCreateBy(user.getId().intValue() + "");
					entity.setUpdateBy(user.getId().intValue() + "");
					entity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
					entity.setCreateTime(LocalDateTime.now());
					entity.setUpdateTime(LocalDateTime.now());
					packageMapper.insert(entity);
				}
			}

			//WmsStockEntity where = new WmsStockEntity();
			//where.setStockType("C");
			//QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
			//wrapper.in("ID", list);
			//
			//WmsStockEntity entity = new WmsStockEntity();
			//entity.setStatus(1);
			//baseMapper.update(entity, wrapper);
		} else {
			throw new Exception("输入数据为空！");
		}

	}

	@DSTransactional
	public Map checkAllocateOrder(JSONObject object) throws Exception {
		Map resutl = new HashMap();
		if (null != object && null != object.get("index")){
			int index = object.getInteger("index");
			String partNo = object.getString("partNo");
			int partId = 0;
			List<Map> partList = baseMapper.selectPartByPartNo(partNo);
			if (null != partList && partList.size() > 0){
				partId = (Integer) partList.get(0).get("part_id");
			}

			String vendorNo = object.getString("vendorNo");
			//List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);

			String lotNo = object.getString("lotNo");
			String serialNumber = object.getString("serialNumber");

			WmsStockEntity where = new WmsStockEntity();
			String relNo = "";
			if (StringUtils.isNotEmpty(vendorNo)){
				relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
			} else {
				relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
			}

			where.setReelNo(relNo);
			QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);

			WmsStockEntity entity = baseMapper.selectOne(wrapper);
			if (null == entity){
				throw new Exception("该物料不在库存，请校验！");
			}

			resutl.put("resultCode", "1");
			resutl.put("resultMsg", "");
			resutl.put("partDesc", partList.get(0).get("part_desc"));

			//List<Map> list = baseMapper.getFifoByProduceDate(partId, entity.getWarehouseId());
			//int total = 0;
			//for (int i = 0; i < list.size(); i++) {
			//	total = total + ((Long) list.get(i).get("num")).intValue();
			//	String pdDate = (String) list.get(i).get("produceDate");
			//	if (pdDate.compareTo(entity.getProduceDate()) >= 0){
			//		if (total >= index){
			//			resutl.put("resultCode", "1");
			//			resutl.put("resultMsg", "");
			//			resutl.put("partDesc", partList.get(0).get("part_desc"));
			//			break;
			//		} else {
			//			resutl.put("resultCode", "0");
			//			resutl.put("resultMsg", "该材料不是最先入库的，请选择最先入库材料");
			//		}
			//	} else {
			//		resutl.put("resultCode", "0");
			//		resutl.put("resultMsg", "该材料不是最先入库的，请选择最先入库材料");
			//	}
			//}

		} else {
			throw new Exception("输入数据为空！");
		}
		return resutl;
	}

	@DSTransactional
	public void saveAllocateInfo(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		if (null != object && null != object.get("data")){
			Long warehouseId = object.getLong("warehouseId");
			long oldWarehouseId = object.getLong("oldWarehouseId");
			Integer locationId = object.getInteger("locationId");
			Integer type = object.getInteger("type");
			JSONArray array = object.getJSONArray("data");

			if (type == 1){
				Map<String, JSONObject> map = new HashMap<>();
				for (int i = 0; i < array.size(); i++) {
					String partNo = array.getJSONObject(i).getString("partNo");
					String vendorNo = array.getJSONObject(i).getString("vendorNo");
					String lotNo = array.getJSONObject(i).getString("lotNo");
					String serialNumber = array.getJSONObject(i).getString("serialNumber");
					WmsStockEntity where = new WmsStockEntity();
					String relNo = "";
					if (StringUtils.isNotEmpty(vendorNo)){
						relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
					} else {
						relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
					}
					where.setReelNo(relNo);
					QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
					WmsStockEntity entity = baseMapper.selectOne(wrapper);

					if (entity.getStatus() == 0){
						throw new Exception("该物料未入库，请检查！");
					}

					if (entity.getStatus() == 2){
						throw new Exception("该物料已出库，请检查！");
					}

					if (entity.getWarehouseId().intValue() != oldWarehouseId){
						List<Map> wList = baseMapper.getWarehouseBean(oldWarehouseId);
						String name = "";
						if (null != wList && wList.size() > 0){
							name = (String) wList.get(0).get("WAREHOUSE_NAME");
						}
						throw new Exception("该物料不在仓库[" + name + "],请检查！");
					}
					if("3".equals(entity.getLockStatus())){
						throw new Exception("操作中的物料不允许调拨");
					}
//					if(StringUtils.isNotEmpty(entity.getLockStatus())&&(oldWarehouseId.intValue()!=20||oldWarehouseId!=22){
//
//					}

					if (warehouseId == oldWarehouseId){
						throw new Exception("该料:"+lotNo+",已在调入仓库下！");
					}

					if (map.get(entity.getPartId()) == null){
						List<Integer> list = new ArrayList<>();
						list.add(entity.getId());
						JSONObject obj = new JSONObject();
						obj.put("list", list);
						obj.put("size", 1);
						obj.put("warehouseId", entity.getWarehouseId());
						obj.put("partId", entity.getPartId());
						map.put(entity.getPartId()+"", obj);
					} else {
						JSONObject obj = map.get(entity.getPartId());
						((List)obj.get("list")).add(relNo);
						obj.put("size", obj.getInteger("size") + 1);
						obj.put("warehouseId", entity.getWarehouseId());
						map.put(entity.getPartId()+"", obj);
					}
				}

				Set<Map.Entry<String, JSONObject>> set = map.entrySet();
				StringBuffer sb = new StringBuffer();
				List<Map> excludeStatusList = baseMapper.getSysDictListByDictType("exclude_transfer_status",user.getTenantId().intValue());
				List statusList = new ArrayList();
				if(null!=excludeStatusList && excludeStatusList.size()>0){
					for(int i = 0;i<excludeStatusList.size();i++){
						statusList.add(excludeStatusList.get(i).get("item_value"));
					}
				}
				List<Map> excludeWarehouseList = baseMapper.getSysDictListByDictType("exclude_transfer_warehouse",user.getTenantId().intValue());
				List warehouseList = new ArrayList();
				if(null !=excludeWarehouseList&& excludeWarehouseList.size()>0){
					for(int i=0;i<excludeWarehouseList.size();i++){
						warehouseList.add(excludeWarehouseList.get(i).get("item_value"));
					}
				}
				List<Map> warehouser= baseMapper.getWarehouseBean(warehouseId);
				List<Map> oldWarhouser = baseMapper.getWarehouseBean(oldWarehouseId);
				for(Map.Entry<String, JSONObject> items : set) {
					JSONObject obj = items.getValue();
					WmsStockEntity where = new WmsStockEntity();
					where.setStatus(1);
					QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
					wrapper.in("id", (List) obj.get("list"));
					wrapper.orderByAsc("produce_Date");
					List<WmsStockEntity> maxDate = baseMapper.selectList(wrapper);
					List<Map> stockMaxDate = baseMapper.selectMaxDateByStock(obj.getInteger("partId"), obj.getInteger("size"), oldWarehouseId,
							statusList,null,null);
					String failDate = "";
					WmsStockEntity faileMap = null;

					if (warehouseList.contains(oldWarhouser.get(0).get("WAREHOUSE_NO"))||"OQ01".equals(warehouser.get(0).get("WAREHOUSE_NO"))
					||"W".equals(maxDate.get(0).getStockType())) {

					} else {
						for (int i = 0; i < maxDate.size(); i++) {
							if (!((String) maxDate.get(i).getProduceDate()).equals(((String) stockMaxDate.get(i).get("produce_Date")))) {
								//获取到失败的日期
								failDate = (String) stockMaxDate.get(i).get("produce_Date");
								faileMap = maxDate.get(i);
								break;
							}
						}
						//循环 获取提交日期为失败的日期
						if (!StringUtils.isEmpty(failDate)) {
							Map subMap = new HashMap();
							for (int i = 0; i < maxDate.size(); i++) {
								String subDate = (String) maxDate.get(i).getProduceDate();
								if (failDate.equals(subDate)) {
									//subList.add(maxDate.get(i));
									subMap.put(maxDate.get(i).getReelNo(), maxDate.get(i));
								}
							}
							List<Map> dataList = new ArrayList();
							//循环获取数据库日期为失败日期的记录
							for (int i = 0; i < stockMaxDate.size(); i++) {
								String dbDate = (String) stockMaxDate.get(i).get("produce_Date");
								if (failDate.equals(dbDate)) {
									dataList.add(stockMaxDate.get(i));
								}
							}
							//比较获取数据库内日期未提交的数据
							String jdeNo = null !=faileMap.getJdeNo()?faileMap.getJdeNo():faileMap.getSysLotNo();
							sb.append("JDE").append(jdeNo).append("/").append(faileMap.getSerialNumber()).append("有更早的替代料：");
							for (int i = 0; i < dataList.size(); i++) {
								String reelNo = (String) dataList.get(i).get("REEL_NO");
								if (subMap.containsKey(reelNo)) {
									continue;
								} else {
									//不包括 为未提交数据
									sb.append(dataList.get(i).get("jde_no")).append("/").append(dataList.get(i).get("serial_number"))
											.append("储位：").append(dataList.get(i).get("LOCATION_NO")).append("&&");
								}
							}
						}

					}
				}

				if (sb.length() > 0){
					throw new Exception(sb.toString());
				}
			}


			for (int i = 0; i < array.size(); i++) {
				String partNo = array.getJSONObject(i).getString("partNo");
				String vendorNo = array.getJSONObject(i).getString("vendorNo");
				String lotNo = array.getJSONObject(i).getString("lotNo");
				String serialNumber = array.getJSONObject(i).getString("serialNumber");
				WmsStockEntity where = new WmsStockEntity();

				String relNo = "";
				if (StringUtils.isNotEmpty(vendorNo)){
					relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
				} else {
					relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
				}
				where.setReelNo(relNo);
				QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);

				//保存轨迹历史表
				WmsStockEntity entity = baseMapper.selectOne(wrapper);

				if (null == locationId) {
					List<Map> locaList = baseMapper.getLocationByLocNo(warehouseId, null);
					if (null == locaList || locaList.size() < 1){
						throw new Exception("该仓库未配置储位，请检查!");
					}
					locationId = (Integer) locaList.get(0).get("locationId");
				}

				if (type == 2) {
					WmsLocation location = locationService.getById(locationId);
					if (entity.getWarehouseId().intValue() != location.getWarehouseId()) {
						throw new Exception("所在的储位与原储位不在同一仓库，请检查！");
					}
				}

				baseMapper.insertWmsAllocateTrack(entity.getId(), entity.getWarehouseId(), entity.getLocationId(),
													warehouseId, locationId, user.getTenantId().intValue(), user.getId().intValue(), type, 1);

				//更新仓库id、储位id
				if (null != warehouseId){
					entity.setWarehouseId(warehouseId);
				}
				entity.setLocationId(locationId);
				baseMapper.updateById(entity);
			}
		} else {
			throw new Exception("输入数据为空！");
		}
	}

	@DSTransactional
	public List<Map> getOldLocation(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		String partNo = object.getString("partNo");
		String vendorNo = object.getString("vendorNo");
		String lotNo = object.getString("lotNo");
		String serialNumber = object.getString("serialNumber");
		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		return baseMapper.getOldLocation(relNo);

	}

	@DSTransactional
	public List<Map> getAllocateHisInfo(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		//if (null != object && null != object.get("partNo")){
			String partNo = object.getString("partNo");
			String vendorNo = object.getString("vendorNo");
			String lotNo = object.getString("lotNo");
			String serialNumber = object.getString("serialNumber");
			Integer type = object.getInteger("type");

		Integer warehouseId = object.getInteger("lotNo");

			WmsStockEntity where = new WmsStockEntity();
		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
			where.setReelNo(relNo);
			QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
			WmsStockEntity entity = baseMapper.selectOne(wrapper);
			if (type == 1) {

				if (null != entity) {
					return baseMapper.selectWmsAllocateTrackNew(entity.getId(), partNo, warehouseId, null, type, 1);
				} else {
					return baseMapper.selectWmsAllocateTrackNew(null, partNo, warehouseId, null, type, 1);
				}
			} else {
				if (null != entity) {
					return baseMapper.selectWmsAllocateTrack(entity.getId(), partNo, warehouseId, null, type, 1);
				} else {
					return baseMapper.selectWmsAllocateTrack(null, partNo, warehouseId, null, type, 1);
				}
			}
		//} else {
		//	throw new Exception("输入数据为空！");
		//}
	}

	@DSTransactional
	public List<Map> getWmsOrderList(String orderType){
		Integer[] status = new Integer[]{0,1};
		return baseMapper.getWmsOrderList(orderType, status);
	}

	@DSTransactional
	public List<Map> getLocation(JSONObject jsonObject) throws Exception {
		Integer warehouseId = null;
		String locationNo = null;
		if (null != jsonObject) {
			warehouseId = jsonObject.getInteger("warehouseId");
			locationNo = jsonObject.getString("locationNo");
		}
		List<Map> list = baseMapper.getLocationByLocNo(warehouseId, locationNo);
		if(null== list ||list.size()==0){
			throw new Exception("未配置储位："+locationNo);
		}
		return list;
	}

	@DSTransactional
	public List<Map> selectStockMap(JSONObject jsonObject){
		List<Map> list = new ArrayList<>();
		if (null != jsonObject && StringUtils.isNotBlank(jsonObject.getString("partNo"))
					&& StringUtils.isNotBlank(jsonObject.getString("lotNo"))
					&& StringUtils.isNotBlank(jsonObject.getString("vendorNo"))
					&& StringUtils.isNotBlank(jsonObject.getString("serialNumber"))) {
			String partNo = jsonObject.getString("partNo");
			String lotNo = jsonObject.getString("lotNo");
			String vendorNo = jsonObject.getString("vendorNo");
			String serialNumber = jsonObject.getString("serialNumber");
			return baseMapper.selectStockMap(partNo, lotNo, vendorNo, serialNumber);
		}
		return list;
	}

	@DSTransactional
	public List<Object> getWmsOrderDetailList(JSONObject jsonObject){
		if (null != jsonObject && null != jsonObject.getInteger("orderId")) {
			Integer type = jsonObject.getInteger("type");
			if (type == 1){
				List list = baseMapper.getPdOrderDetail(jsonObject.getInteger("orderId"), null);
				return list;
			} else {
				//WmsOrderDetail detail = new WmsOrderDetail();
				//detail.setOrderId(jsonObject.getInteger("orderId"));
				//QueryWrapper<WmsOrderDetail> wrapper = Wrappers.query(detail);
				List list = baseMapper.getOrderDetail(jsonObject.getInteger("orderId"));
				return list;
			}
		}
		return new ArrayList<>();
	}

	@DSTransactional
	public List saveWmsOrderDetail(JSONObject jsonObject) throws Exception {

		if (null != jsonObject && (null != jsonObject.getInteger("detailId") || null != jsonObject.getInteger("orderId"))) {
			Integer detailId = jsonObject.getInteger("detailId");
			Integer orderId = jsonObject.getInteger("orderId");

			String orderType = jsonObject.getString("orderType");

			//WmsOrderDetail entity = detailService.getById(detailId);

			BigDecimal inputNum = jsonObject.getBigDecimal("qty");
			BigDecimal num = jsonObject.getBigDecimal("num");
			//WmsOrderDetail detail = detailService.getById(detailId);
			//detail.setId(detailId);
			//detail.setActualQty(detail.getActualQty() + inputNum);
			//detail.setStatus(1);

			String partNo = jsonObject.getString("partNo");
			String lotNo = jsonObject.getString("lotNo");
			String vendorNo = jsonObject.getString("vendorNo");
			String serialNumber = jsonObject.getString("serialNumber");

			WmsStockEntity where = new WmsStockEntity();
			String relNo = "";
			if (StringUtils.isNotEmpty(vendorNo)){
				relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
			} else {
				relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
			}
			where.setReelNo(relNo);
			QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
			WmsStockEntity stock = baseMapper.selectOne(wrapper);

			if (null == stock){
				throw new Exception("该料号未入库，请检查！");
			}

			WmsPdTmpEntity tmpEntity = new WmsPdTmpEntity();
			tmpEntity.setStockId(stock.getId()+"");
			tmpEntity.setOrderId(orderId+"");
			//tmpEntity.setStatus(1);
			QueryWrapper<WmsPdTmpEntity> tmpWrapper = Wrappers.query(tmpEntity);
			WmsPdTmpEntity tmp = tmpMapper.selectOne(tmpWrapper);

			if (tmp != null) {
				WmsOrder wmsOrder = orderService.getById(tmp.getOrderId());
				if (stock.getStatus() == 3 && wmsOrder.getOrderTypeId() != 100185) {
					throw new Exception("该料号在盘点中，不允许出仓！");
				}
				WmsOrderDetail detail = detailService.getById(tmp.getDetailId());

				WmsPdTmpEntity whereTmp = new WmsPdTmpEntity();
				whereTmp.setDetailId(tmp.getDetailId() + "");
				QueryWrapper<WmsPdTmpEntity> detailTmp = Wrappers.query(whereTmp);
				List<WmsPdTmpEntity> tmpEntities = tmpMapper.selectList(detailTmp);
				BigDecimal total = inputNum == null ? num : inputNum;
				for (int j = 0; j < tmpEntities.size(); j++) {
					//num = num + 1;
					total = total.add(tmpEntities.get(j).getPdNum());
					if ((stock.getId()+"").equals(tmpEntities.get(j).getStockId()) && tmpEntities.get(j).getPdNum().compareTo(new BigDecimal(0)) > 0){
						throw new Exception("该料号已盘点过，请勿重复扫描！");
					}
				}
				//total = total.add(tmp.getPdNum() == null ? new BigDecimal(0) : tmp.getPdNum());
				detail.setActualQty(total);
				if (detail.getIssueQty().compareTo(total) > 0) {
					detail.setStatus(0);
				} else if (detail.getIssueQty().compareTo(total) == 0) {
					detail.setStatus(2);
				} else {
					detail.setStatus(1);
				}
				detailService.updateById(detail);
				tmp.setStatus(1);
				tmp.setPdNum(inputNum.add(tmp.getPdNum() == null ? new BigDecimal(0) : tmp.getPdNum()));
				tmpMapper.updateById(tmp);
				return baseMapper.getPdOrderDetail(null, Integer.valueOf(tmp.getDetailId()));
			} else if (StringUtils.isNotEmpty(orderType) && "PD".equals(orderType)) {
				throw new Exception("该物料不在盘点范围内，请检查！");
			} else {
				WmsOrderDetail detail = detailService.getById(detailId);
				WmsOutStockEntity oneWhere = new WmsOutStockEntity();
				oneWhere.setType(2);
				oneWhere.setOrderId(detail.getOrderId()+"");
				oneWhere.setEnabled(1);
				oneWhere.setSerialNumber(relNo);
				QueryWrapper<WmsOutStockEntity> oneWrapper = Wrappers.query(oneWhere);
				WmsOutStockEntity entity = outStockMapper.selectOne(oneWrapper);
				if (null != entity){
					throw new Exception("该料号已经扫描过，请勿重复扫描！");
				}
				if (stock.getQty().compareTo(num) < 0){
					throw new Exception("库存不足，请检查！");
				}

				WmsOutStockEntity outWhere = new WmsOutStockEntity();
				outWhere.setType(2);
				outWhere.setOrderId(detail.getOrderId()+"");
				outWhere.setPartId(detail.getPartId()+"");
				outWhere.setEnabled(1);
				QueryWrapper<WmsOutStockEntity> outWrapper = Wrappers.query(outWhere);
				List<WmsOutStockEntity> outList = outStockMapper.selectList(outWrapper);
				BigDecimal total = num == null ? inputNum : num;
				if (null != outList && outList.size() > 0) {
					for (int i = 0; i < outList.size(); i++){
						total = total.add(outList.get(i).getInputNum());
					}
				}
				if (total.compareTo(detail.getIssueQty()) > 0){
					throw new Exception("出货量超出出货单数量，请检查！");
				}

				PopularUser user = SecurityUtils.getUser();
				WmsOutStockEntity inEntity = new WmsOutStockEntity();
				inEntity.setInputNum(num);
				inEntity.setCreateBy(user.getId().intValue()+"");
				inEntity.setUpdateBy(user.getId().intValue()+"");
				inEntity.setSerialNumber(relNo);
				inEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
				inEntity.setCreateTime(LocalDateTime.now());
				inEntity.setUpdateTime(LocalDateTime.now());
				inEntity.setStatus(1);
				inEntity.setEnabled(1);
				inEntity.setType(2);
				inEntity.setOrderId(detail.getOrderId()+"");

				inEntity.setPartId(stock.getPartId()+"");
				outStockMapper.insert(inEntity);
				detail.setActualQty(total);
				detailService.updateById(detail);
				stock.setLockStatus("3");
				baseMapper.updateById(stock);
			}
		}
		return null;
	}

	@DSTransactional
	public void delWmsOrderDetail(JSONObject jsonObject) throws Exception {

		if (null != jsonObject && null != jsonObject.getInteger("detailId")) {
			Integer detailId = jsonObject.getInteger("detailId");
			Integer orderId = jsonObject.getInteger("orderId");

			String partNo = jsonObject.getString("partNo");
			String lotNo = jsonObject.getString("lotNo");
			String vendorNo = jsonObject.getString("vendorNo");
			String serialNumber = jsonObject.getString("serialNumber");

			String relNo = "";
			if (StringUtils.isNotEmpty(vendorNo)) {
				relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
			} else {
				relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
			}
			WmsStockEntity stockWhere = new WmsStockEntity();
			stockWhere.setReelNo(relNo);
			QueryWrapper<WmsStockEntity> stockWrapper = Wrappers.query(stockWhere);
			WmsStockEntity stock = baseMapper.selectOne(stockWrapper);

			WmsPdTmpEntity tmpEntity = new WmsPdTmpEntity();
			tmpEntity.setStockId(stock.getId() + "");
			tmpEntity.setStatus(1);
			QueryWrapper<WmsPdTmpEntity> tmpWrapper = Wrappers.query(tmpEntity);
			WmsPdTmpEntity tmp = tmpMapper.selectOne(tmpWrapper);

			if (null != tmp) {
				if (null != orderId) {
					WmsPdTmpEntity entity = new WmsPdTmpEntity();
					entity.setPdNum(new BigDecimal(0));
					WmsPdTmpEntity where = new WmsPdTmpEntity();
					where.setOrderId(orderId + "");
					QueryWrapper<WmsPdTmpEntity> wrapper = Wrappers.query(where);
					tmpMapper.update(entity, wrapper);
				} else {
					WmsOrderDetail detail = detailService.getById(detailId);
					WmsPdTmpEntity tmpentity = new WmsPdTmpEntity();
					tmpentity.setPdNum(new BigDecimal(0));
					WmsPdTmpEntity tmpwhere = new WmsPdTmpEntity();
					tmpwhere.setOrderId(detail.getOrderId() + "");
					tmpwhere.setStockId(stock.getId() + "");
					QueryWrapper<WmsPdTmpEntity> tmpwrapper = Wrappers.query(tmpwhere);
					tmpMapper.update(tmpentity, tmpwrapper);
				}
			} else {
				WmsOrderDetail detail = detailService.getById(detailId);
				WmsOutStockEntity oneWhere = new WmsOutStockEntity();
				oneWhere.setType(2);
				oneWhere.setOrderId(detail.getOrderId()+"");
				oneWhere.setEnabled(1);
				oneWhere.setSerialNumber(relNo);
				QueryWrapper<WmsOutStockEntity> oneWrapper = Wrappers.query(oneWhere);
				WmsOutStockEntity entity = outStockMapper.selectOne(oneWrapper);
				if (null == entity){
					throw new Exception("该记录未扫描！");
				}

				WmsStockEntity stockWh = new WmsStockEntity();
				stockWh.setReelNo(relNo);
				stockWh.setStatus(1);
				QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(stockWh);
				WmsStockEntity st = baseMapper.selectOne(queryWrapper);
				if (null != st){
					st.setLockStatus("");
					baseMapper.updateById(st);
				}

				outStockMapper.deleteById(entity);
				detail.setActualQty(detail.getActualQty().subtract(entity.getInputNum()));
				detailService.updateById(detail);
			}
		}
	}


	@DSTransactional
	public List<Map> getOrderDetailHis(JSONObject jsonObject, String type){
		PopularUser user = SecurityUtils.getUser();
		List<Map> orderList = baseMapper.getWmsOrderList(type, new Integer[]{2});
		for (Map map : orderList) {
			map.put("detailList", baseMapper.getOrderDetail((Integer) map.get("orderId")));
		}
		return orderList;
	}

	@DSTransactional
	public void submitWmsOrderDetail(JSONObject jsonObject) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		if (null != jsonObject && null != jsonObject.get("orderId") ) {
			Integer orderId = jsonObject.getInteger("orderId");
			WmsOrder order = orderService.getById(orderId);
			WmsOrderDetail where = new WmsOrderDetail();
			where.setOrderId(orderId);
			QueryWrapper<WmsOrderDetail> wrapper = Wrappers.query(where);
			List<WmsOrderDetail> details = detailService.list(wrapper);

			if (null != order && null != order.getOrderTypeId() && order.getOrderTypeId() != 100185){

				for (int i = 0; i < details.size(); i++) {
					WmsOrderDetail detail = details.get(i);
					if (detail.getIssueQty().compareTo(detail.getActualQty()) != 0){
						throw new Exception("出货数量与应出数量不一致，请检查！");
					}
				}

				WmsOutStockEntity outWhere = new WmsOutStockEntity();
				outWhere.setType(2);
				outWhere.setOrderId(orderId+"");
				outWhere.setEnabled(1);
				QueryWrapper<WmsOutStockEntity> outWrapper = Wrappers.query(outWhere);
				List<WmsOutStockEntity> outList = outStockMapper.selectList(outWrapper);

				Map<String, JSONObject> map = new HashMap<>();
				for (int i = 0; i < outList.size(); i++) {
					WmsStockEntity wher = new WmsStockEntity();
					wher.setReelNo(outList.get(i).getSerialNumber());
					QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(wher);
					WmsStockEntity stock = baseMapper.selectOne(queryWrapper);
					if("1".equals(stock.getLockStatus())){
						throw new Exception("物料："+stock.getJdeNo()+"/"+stock.getSerialNumber()+"锁定状态不能出货!");
					}
					if("2".equals(stock.getLockStatus())){
						throw new Exception("物料："+stock.getJdeNo()+"/"+stock.getSerialNumber()+"过期不能出货!");
					}
					if (map.get(stock.getPartId()) == null){
						List<Integer> list = new ArrayList<>();
						list.add(outList.get(i).getOutId());
						JSONObject object = new JSONObject();
						object.put("list", list);
						object.put("size", 1);
						object.put("partId", stock.getPartId());
						map.put(stock.getPartId()+"", object);
					} else {
						JSONObject object = map.get(stock.getPartId());
						((List)object.get("list")).add(outList.get(i).getOutId());
						object.put("size", object.getInteger("size") + 1);
						map.put(stock.getPartId()+"", object);
					}
				}

				Set<Map.Entry<String, JSONObject>> set = map.entrySet();
				StringBuffer sb = new StringBuffer();

				List<Map> excludeStatusList = baseMapper.getSysDictListByDictType("exclude_shipment_status",user.getTenantId().intValue());
				List statusList = new ArrayList();
				if(null!=excludeStatusList && excludeStatusList.size()>0){
					for(int i = 0;i<excludeStatusList.size();i++){
						statusList.add(excludeStatusList.get(i).get("item_value"));
					}
				}
				List<Map> excludeWarehouseList = baseMapper.getSysDictListByDictType("exclude_shipment_warehouse",user.getTenantId().intValue());
				List warehouseList = new ArrayList();
				if(null !=excludeWarehouseList&& excludeWarehouseList.size()>0){
					for(int i=0;i<excludeWarehouseList.size();i++){
						List<Map> listware =baseMapper.getWarehouseBeanByCode((String)excludeWarehouseList.get(i).get("item_value"));
						if(null != listware && listware.size()>0){
							warehouseList.add(listware.get(0).get("WAREHOUSE_ID"));
						}
					}
				}

				for(Map.Entry<String, JSONObject> items : set) {
					JSONObject obj = items.getValue();
					List<Map> maxDate = baseMapper.selectMaxDate((List) obj.get("list"));
					List<Map> stockMaxDate = baseMapper.selectMaxDateByStock(obj.getInteger("partId"), obj.getInteger("size"), null,statusList
					,warehouseList,null);
					String failDate ="";
					Map faileMap = null;
					int flagnum = 0;
					for (int i = 0; i < maxDate.size(); i++) {
						if (!((String)maxDate.get(i).get("produce_Date")).equals(((String)stockMaxDate.get(i).get("produce_Date")))){
							//获取到失败的日期
							flagnum =i;
							failDate =(String )stockMaxDate.get(i).get("produce_Date");
							faileMap =maxDate.get(i);
							break;
						}
					}
					//循环 获取提交日期为失败的日期
					if(!StringUtils.isEmpty(failDate)){
						Map subMap = new HashMap();
						for(int i =0 ;i<maxDate.size();i++){
							String subDate= (String)maxDate.get(i).get("produce_Date");
							if(failDate.equals(subDate)){
								//subList.add(maxDate.get(i));
								subMap.put(maxDate.get(i).get("REEL_NO"),maxDate.get(i));
							}
						}
						List<Map> dataList = new ArrayList();
						//循环获取数据库日期为失败日期的记录
						for(int i = 0 ;i<stockMaxDate.size();i++){
							String dbDate= (String)stockMaxDate.get(i).get("produce_Date");
							if(failDate.equals(dbDate)){
								dataList.add(stockMaxDate.get(i));
							}
						}
						//比较获取数据库内日期未提交的数据
						String jdeNo = null !=faileMap.get("jde_no")?faileMap.get("jde_no").toString():faileMap.get("sys_lot_no").toString();
						sb.append("JDE").append(jdeNo).append("/").append(faileMap.get("serial_number")).append("有更早的替代料：");
						for(int i = 0;i<dataList.size();i++){
							String reelNo =(String) dataList.get(i).get("REEL_NO");
							if(subMap.containsKey(reelNo)){
								continue;
							}else{
								//不包括 为未提交数据
								sb.append(dataList.get(i).get("jde_no")).append("/").append(dataList.get(i).get("serial_number"))
										.append("储位：").append(dataList.get(i).get("LOCATION_NO")).append("&&");
							}
						}
					}
				}

				if (sb.length() > 0){
					throw new Exception(sb.toString());
				}

				//Map<String, BigDecimal> totalMap = new HashMap<>();
				for (WmsOutStockEntity out : outList) {
					out.setStatus(2);
					outStockMapper.updateById(out);
					WmsStockEntity whereStock = new WmsStockEntity();
					whereStock.setStatus(1);
					whereStock.setReelNo(out.getSerialNumber());
					QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(whereStock);
					List<WmsStockEntity> list = baseMapper.selectList(queryWrapper);
					if (null != list && list.size() > 0){
						if (out.getInputNum().compareTo(list.get(0).getQty()) < 0){
							list.get(0).setQty(list.get(0).getQty().subtract(out.getInputNum()));
							list.get(0).setLockStatus("");
							baseMapper.updateById(list.get(0));
						} else {
							list.get(0).setStatus(2);
							list.get(0).setLockStatus("");
							baseMapper.updateById(list.get(0));
						}
					} else {
						throw new Exception("数据有误，请联系管理员!");
					}
					//if (totalMap.get(out.getPartId()) == null){
					//	BigDecimal totail = new BigDecimal(0);
					//	totail.add(out.getInputNum());
					//	totalMap.put(out.getPartId(), totail);
					//} else {
					//	totalMap.get(out.getPartId()).add(out.getInputNum());
					//}
				}
			} else {
				for (int i = 0; i < details.size(); i++) {
					WmsPdTmpEntity whereTmp = new WmsPdTmpEntity();
					whereTmp.setDetailId(details.get(i).getId()+"");
					QueryWrapper<WmsPdTmpEntity> tmpWrapper = Wrappers.query(whereTmp);
					List<WmsPdTmpEntity> tmpEntities = tmpMapper.selectList(tmpWrapper);
					//int num = 0;
					//int total = 0;
					for (int j = 0; j < tmpEntities.size(); j++) {
						//num = num + 1;
						//total = Integer.valueOf(tmpEntities.get(j).getPdNum());
						tmpEntities.get(j).setStatus(2);
						tmpMapper.updateById(tmpEntities.get(j));
					}
					//details.get(i).setActualQty(total);
					//if (details.get(i).getIssueQty().intValue() > total){
					//	details.get(i).setStatus(0);
					//} else if (details.get(i).getIssueQty().intValue() == total){
					//	details.get(i).setStatus(2);
					//} else {
					//	details.get(i).setStatus(1);
					//}
					//detailService.updateById(details.get(i));
				}
			}

			order.setStatus(2+"");
			orderService.updateById(order);
		}
	}

	@DSTransactional
	public List<Map> getOrderWarehouseList(JSONObject jsonObject){
		if (null != jsonObject && null != jsonObject.getInteger("orderId")) {
			return baseMapper.getOrderWarehouseList(jsonObject.getInteger("orderId"));
		}
		return new ArrayList<>();
	}

	@DSTransactional
	public JSONObject savePdInfo(JSONObject jsonObject){
		Integer detailId = jsonObject.getInteger("detailId");
		BigDecimal num = jsonObject.getBigDecimal("num");

		String partNo = jsonObject.getString("partNo");
		String lotNo = jsonObject.getString("lotNo");
		String vendorNo = jsonObject.getString("vendorNo");
		String serialNumber = jsonObject.getString("serialNumber");

		//WmsOrderDetail detail = detailService.getById(orderDetailId);

		WmsStockEntity where = new WmsStockEntity();
		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		where.setReelNo(relNo);
		QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
		WmsStockEntity entity = baseMapper.selectOne(wrapper);

		WmsPdTmpEntity tmpWhere = new WmsPdTmpEntity();
		tmpWhere.setStockId(entity.getId()+"");
		tmpWhere.setDetailId(detailId+"");
		QueryWrapper<WmsPdTmpEntity> tmpWrapper = Wrappers.query(tmpWhere);
		WmsPdTmpEntity tmpEntity = tmpMapper.selectOne(tmpWrapper);

		tmpEntity.setPdNum(num);
		tmpEntity.setStatus(1);
		tmpMapper.updateById(tmpEntity);

		JSONObject object = new JSONObject();
		object.put("detailId", tmpEntity.getDetailId());
		return object;
		//detail.setActualQty(detail.getActualQty() + num);
		//
		//if (detail.getActualQty() > detail.getIssueQty()){
		//	detail.setStatus(1);
		//} else if (num == detail.getIssueQty()){
		//	detail.setStatus(2);
		//}
		//
		//detailService.updateById(detail);
	}

	@DSTransactional
	public int saveOutOrderInfo(JSONObject jsonObject){
		PopularUser user = SecurityUtils.getUser();
		WmsOutStockEntity entity = new WmsOutStockEntity();
		String orderId = jsonObject.getString("orderId");
		String partId = jsonObject.getString("partId");
		String customerId = jsonObject.getString("customerId");
		BigDecimal inputNum = jsonObject.getBigDecimal("inputNum");
		entity.setOrderId(orderId);
		entity.setCustomerId(customerId);
		entity.setPartId(partId);
		entity.setInputNum(inputNum);
		entity.setCreateBy(user.getId().intValue()+"");
		entity.setUpdateBy(user.getId().intValue()+"");
		entity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		entity.setCreateTime(LocalDateTime.now());
		entity.setUpdateTime(LocalDateTime.now());
		entity.setType(1);
		outStockMapper.insert(entity);
		return entity.getOutId();
	}

	@DSTransactional
	public Integer deleteOutOrderInfo(JSONObject jsonObject) throws Exception {
		String partNo  = jsonObject.getString("partNo");
		String lotNo  = jsonObject.getString("lotNo");
		String ser = jsonObject.getString("serialNumber");

		String relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + ser;
		WmsOutStockEntity where = new WmsOutStockEntity();
		where.setSerialNumber(relNo);
		where.setStatus(1);
		where.setType(1);
		QueryWrapper<WmsOutStockEntity> wrapper = Wrappers.query(where);
		WmsOutStockEntity entity = outStockMapper.selectOne(wrapper);

		if (null == entity){
			throw new Exception("该记录未扫描！");
		}

		WmsStockEntity stock = new WmsStockEntity();
		stock.setReelNo(relNo);
		stock.setStatus(1);
		QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(stock);
		WmsStockEntity st = baseMapper.selectOne(queryWrapper);
		if (null != st){
			st.setLockStatus("");
			baseMapper.updateById(st);
		}

		outStockMapper.deleteById(entity.getOutId());
		return entity.getOutId();
	}

	@DSTransactional
	public List<WmsOutStockAppEntity> getOutOrderList(JSONObject jsonObject){
		String orderId = jsonObject.getString("customerId");

		List<Map> entities = outStockMapper.selectByCustId(orderId);
		if (null != entities && entities.size() > 0){
			Map<String, WmsOutStockAppEntity> map = new HashMap();
			for (int i = 0; i < entities.size(); i++) {
				if (null == map.get(entities.get(i).get("part_no"))){
					WmsOutStockAppEntity entity = new WmsOutStockAppEntity();
					List<Integer> list = new ArrayList<>();
					list.add((Integer) entities.get(i).get("out_id"));
					entity.setOutIds(list);
					entity.setTotail(((BigDecimal) entities.get(i).get("input_num")));
					entity.setPartNo((String) entities.get(i).get("part_no"));
					entity.setPartDesc((String) entities.get(i).get("partDesc"));
					map.put((String) entities.get(i).get("part_no"), entity);
				} else {
					BigDecimal total = map.get(entities.get(i).get("part_no")).getTotail().add((BigDecimal) entities.get(i).get("input_num"));
					map.get(entities.get(i).get("part_no")).setTotail(total);
					map.get(entities.get(i).get("part_no")).getOutIds().add((Integer) entities.get(i).get("out_id"));
				}
			}

			List<WmsOutStockAppEntity> result = new ArrayList<>();
			Iterator<Map.Entry<String, WmsOutStockAppEntity>> iterator = map.entrySet().iterator();
			while (iterator.hasNext()) {
				Map.Entry<String, WmsOutStockAppEntity> entry = iterator.next();
				Object value = entry.getValue();
				result.add((WmsOutStockAppEntity) value);
			}
			return result;
		}
		return null;
	}

	@DSTransactional
	public void submitOutOrderInfo(JSONObject jsonObject) throws Exception {
		String custId = jsonObject.getString("custId");
		PopularUser  user = SecurityUtils.getUser();
		WmsOutStockEntity where = new WmsOutStockEntity();
		where.setCustomerId(custId);
		//where.setUpdateBy(user.getId().intValue()+"");
		where.setStatus(1);
		QueryWrapper<WmsOutStockEntity> wrapper = Wrappers.query(where);
		List<WmsOutStockEntity> outList = outStockMapper.selectList(wrapper);

		if (null != outList && outList.size() > 0){

			Map<Integer, JSONObject> map = new HashMap<>();
			for (int i = 0; i < outList.size(); i++) {
				WmsOutStockEntity entity = outStockMapper.selectById(outList.get(i).getOutId());
				WmsStockEntity whereStock = new WmsStockEntity();
				whereStock.setReelNo(entity.getSerialNumber());
				QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(whereStock);
				WmsStockEntity stock = baseMapper.selectOne(queryWrapper);
				if("1".equals(stock.getLockStatus())){
					throw new Exception("物料："+stock.getJdeNo()+"/"+stock.getSerialNumber()+"锁定状态不能出货!");
				}
				if("2".equals(stock.getLockStatus())){
					throw new Exception("物料："+stock.getJdeNo()+"/"+stock.getSerialNumber()+"过期不能出货!");
				}
				if (map.get(stock.getPartId()) == null){
					List<Integer> list = new ArrayList<>();
					list.add(outList.get(i).getOutId());
					JSONObject object = new JSONObject();
					object.put("list", list);
					object.put("size", 1);
					object.put("partId", stock.getPartId());
					map.put(stock.getPartId(), object);
				} else {
					JSONObject object = map.get(stock.getPartId());
					((List)object.get("list")).add(outList.get(i).getOutId());
					object.put("size", object.getInteger("size") + 1);
					map.put(stock.getPartId(), object);
				}
			}

			Set<Map.Entry<Integer, JSONObject>> set = map.entrySet();
			StringBuffer sb = new StringBuffer();
			List<Map> excludeStatusList = baseMapper.getSysDictListByDictType("exclude_shipment_status",user.getTenantId().intValue());
			List statusList = new ArrayList();
			if(null!=excludeStatusList && excludeStatusList.size()>0){
				for(int i = 0;i<excludeStatusList.size();i++){
					statusList.add(excludeStatusList.get(i).get("item_value"));
				}
			}
			List<Map> excludeWarehouseList = baseMapper.getSysDictListByDictType("exclude_shipment_warehouse",user.getTenantId().intValue());
			List warehouseList = new ArrayList();
			if(null !=excludeWarehouseList&& excludeWarehouseList.size()>0){
				for(int i=0;i<excludeWarehouseList.size();i++){
					List<Map> listware =baseMapper.getWarehouseBeanByCode((String)excludeWarehouseList.get(i).get("item_value"));
					if(null != listware && listware.size()>0){
						warehouseList.add(listware.get(0).get("WAREHOUSE_ID"));
					}
				}
			}
			//查客户等级  custId
			List<Map> custLeveList = baseMapper.getCustLevelByCustId(custId);
			List leveList = new ArrayList();
			if(null !=custLeveList && custLeveList.size()>0){
				for(Map levelMap : custLeveList){
					String level = (String)levelMap.get("level");
					if(StringUtils.isNotEmpty(level)){
						leveList.add(level);
					}
				}
			}else{
				throw new Exception("客户未配置出货物料信息");
			}

			for(Map.Entry<Integer, JSONObject> items : set) {
				JSONObject obj = items.getValue();
				List<Map> maxDate = baseMapper.selectMaxDate((List) obj.get("list"));
				List<Map> stockMaxDate = baseMapper.selectMaxDateByStock(obj.getInteger("partId"), obj.getInteger("size"),
						null,statusList,warehouseList,leveList);
				String failDate ="";
				Map faileMap = null;
				if(stockMaxDate.size()<maxDate.size()){
					throw new Exception("库存不足，或者对应等级的货品少于出库数量");
				}
				for (int i = 0; i < maxDate.size(); i++) {
					if (!((String)maxDate.get(i).get("produce_Date")).equals(((String)stockMaxDate.get(i).get("produce_Date")))){
						//获取到失败的日期
						failDate =(String )stockMaxDate.get(i).get("produce_Date");
						faileMap =maxDate.get(i);
						break;
					}
				}
				//循环 获取提交日期为失败的日期
				if(!StringUtils.isEmpty(failDate)){
					Map subMap = new HashMap();
					for(int i =0 ;i<maxDate.size();i++){
						String subDate= (String)maxDate.get(i).get("produce_Date");
						if(failDate.equals(subDate)){
							//subList.add(maxDate.get(i));
							subMap.put(maxDate.get(i).get("REEL_NO"),maxDate.get(i));
						}
					}
					List<Map> dataList = new ArrayList();
					//循环获取数据库日期为失败日期的记录
					for(int i = 0 ;i<stockMaxDate.size();i++){
						String dbDate= (String)stockMaxDate.get(i).get("produce_Date");
						if(failDate.equals(dbDate)){
							dataList.add(stockMaxDate.get(i));
						}
					}
					//比较获取数据库内日期未提交的数据
					String jdeNo = null !=faileMap.get("jde_no")?faileMap.get("jde_no").toString():faileMap.get("sys_lot_no").toString();
					sb.append("JDE").append(jdeNo).append("/").append(faileMap.get("serial_number")).append("有更早的替代料：");
					for(int i = 0;i<dataList.size();i++){
						String reelNo =(String) dataList.get(i).get("REEL_NO");
						if(subMap.containsKey(reelNo)){
							continue;
						}else{
							//不包括 为未提交数据
							sb.append(dataList.get(i).get("jde_no")).append("/").append(dataList.get(i).get("serial_number"))
									.append("储位：").append(dataList.get(i).get("LOCATION_NO")).append("&&");
						}
					}
				}
			}

			if (sb.length() > 0){
				throw new Exception(sb.toString());
			}

			for (int i = 0; i < outList.size(); i++) {
				Integer outId = outList.get(i).getOutId();
				WmsOutStockEntity entity = outStockMapper.selectById(outId);
				WmsStockEntity stockEntity = new WmsStockEntity();
				stockEntity.setReelNo(entity.getSerialNumber());
				QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(stockEntity);
				WmsStockEntity stock = baseMapper.selectOne(queryWrapper);
				stock.setQty(stock.getQty().subtract(entity.getInputNum()));
				stock.setStatus(2);
				stock.setLockStatus("");
				entity.setStatus(2);
				baseMapper.updateById(stock);
				outStockMapper.updateById(entity);
			}
		}
	}

	@DSTransactional
	public List<Map> getCustomerList(){
		return baseMapper.getCustomerList();
	}

	@DSTransactional
	public JSONObject getPartByCustId(JSONObject jsonObject){
		if (null != jsonObject && null != jsonObject.get("custId")){
			Integer custId = jsonObject.getInteger("custId");
			List<Map> list = baseMapper.getPartByCustId(custId);
			JSONObject obj = new JSONObject();
			obj.put("list", list);
			BigDecimal big = new BigDecimal(0);
			if (null != list && list.size() > 0){
				for (int i = 0; i < list.size(); i++) {
					big = big.add((BigDecimal) list.get(i).get("total"));
				}
			}
			obj.put("totalNum", big.intValue());
			return obj;
		}
		 return null;
	}

	@DSTransactional
	public Map getCheckProduct(JSONObject jsonObject){
		Map result = new HashMap();
		result.put("code", "1");
		result.put("msg", "校验失败!");
		if (null != jsonObject){

			String partNo  = jsonObject.getString("partNo");
			String productDate = jsonObject.getString("productDate");
			BigDecimal num = jsonObject.getBigDecimal("inputNum");
			Integer totalNum = jsonObject.getInteger("totalNum");
			Integer custId  = jsonObject.getInteger("customerId");
			String weight  = jsonObject.getString("weight");
			String lotNo  = jsonObject.getString("lotNo");
			String ser = jsonObject.getString("serialNumber");
			//String orderId = jsonObject.getString("orderId");

			String relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + ser;

			WmsOutStockEntity where = new WmsOutStockEntity();
			where.setSerialNumber(relNo);
			where.setStatus(1);
			QueryWrapper<WmsOutStockEntity> wrapper = Wrappers.query(where);
			List<WmsOutStockEntity> list = outStockMapper.selectList(wrapper);
			if (null != list && list.size() > 0){
				result.put("msg", "请勿重复扫码!");
				return result;
			}

			WmsStockEntity stock = new WmsStockEntity();
			stock.setStatus(1);
			stock.setReelNo(relNo);
			QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(stock);

			WmsStockEntity stockEntityList = baseMapper.selectOne(queryWrapper);
			if (null == stockEntityList){
				result.put("msg", "扫描的成品未入库，请检查!");
				return result;
			}
			PopularUser  user = SecurityUtils.getUser();
			List<Map> excludeWarehouseList = baseMapper.getSysDictListByDictType("exclude_shipment_warehouse",user.getTenantId().intValue());
			List warehouseList = new ArrayList();
			if(null !=excludeWarehouseList&& excludeWarehouseList.size()>0){
				for(int i=0;i<excludeWarehouseList.size();i++){
					List<Map> listware =baseMapper.getWarehouseBeanByCode((String)excludeWarehouseList.get(i).get("item_value"));
					if(null != listware && listware.size()>0){
						warehouseList.add(listware.get(0).get("WAREHOUSE_ID"));
					}
				}
			}

			if (warehouseList.contains(stockEntityList.getWarehouseId()) ){
				List<Map> mapList = baseMapper.getWarehouseBean(stockEntityList.getWarehouseId());
				if (null == mapList || mapList.size() < 1){
					result.put("msg", "物料所在仓库已经被删除，请检查！");
				} else {
					result.put("msg", "扫描的成品在出货排除列表，不能出货:" + mapList.get(0).get("WAREHOUSE_NAME") + "中！");
				}
				return result;
			}

			if (stockEntityList.getQty().compareTo(num) < 0){
				result.put("msg", "出库数量大于库存数量，请检查!");
				return result;
			}

			List<Map> listCust = baseMapper.getCustPartByCustId(custId);
			boolean isCust = false;
			if (null != listCust && listCust.size() > 0){
				for (int i = 0; i < listCust.size(); i++) {
					if (stockEntityList.getPartId().intValue() == ((Integer) listCust.get(i).get("part_id")).intValue()){
						isCust = true;
						break;
					}
				}
				if (!isCust){
					result.put("msg", "该出货物料不属于该客户，请检查!");
					return result;
				}
			} else {
				result.put("msg", "该客户未配置出货物料，请检查!");
				return result;
			}

			String custLevel = baseMapper.getCustomerPart(custId, stockEntityList.getPartId());
			if (StringUtils.isNotBlank(custLevel)){
			//	String partLevel = baseMapper.getInspectLevel(stockEntityList.getPartId(), stockEntityList.getId());
				if (StringUtils.isNotBlank(stockEntityList.getLevel())){
					if(!custLevel.equals(stockEntityList.getLevel())){
						result.put("msg", "该成品与客户级别不匹配，不能出库，请检查！");
						return result;
					}
				} else {
					result.put("msg", "该成品无级别，不能出库，请检查！");
					return result;
				}
			}


			WmsOutStockEntity inEntity = new WmsOutStockEntity();
			inEntity.setWeight(weight);
			inEntity.setCustomerId(custId+"");
			//inEntity.setPartId(jsonObject.getString("partId"));
			inEntity.setInputNum(num);
			inEntity.setCreateBy(user.getId().intValue()+"");
			inEntity.setUpdateBy(user.getId().intValue()+"");
			inEntity.setSerialNumber(relNo);
			inEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
			inEntity.setCreateTime(LocalDateTime.now());
			inEntity.setUpdateTime(LocalDateTime.now());
			inEntity.setStatus(1);
			inEntity.setEnabled(1);
			inEntity.setType(1);
			//inEntity.setOrderId(orderId);

			inEntity.setPartId(stockEntityList.getPartId()+"");
			outStockMapper.insert(inEntity);
			result.put("code", "0");
			result.put("msg", "校验通过!");
			result.put("id", inEntity.getOutId());
			stockEntityList.setLockStatus("3");
			baseMapper.updateById(stockEntityList);
			//return result;

		//	List<WmsStockEntity> entityList = baseMapper.getCheckProduct(partNo, null, null);
		//	if (null != entityList && entityList.size() > 0){
		//		if (totalNum == 0){
		//			if (!productDate.equals(entityList.get(0).getProduceDate())){
		//				result.put("msg", "请选择最先生产的成品!");
		//				return result;
		//			} else {
		//				inEntity.setPartId(entityList.get(0).getId()+"");
		//				outStockMapper.insert(inEntity);
		//				result.put("code", "0");
		//				result.put("msg", "校验通过!");
		//				result.put("id", inEntity.getOutId());
		//				return result;
		//			}
		//		} else {
		//			int total = 0;
		//			for (int i = 0; i < entityList.size(); i++ ) {
		//				total = total + entityList.get(i).getQty();
		//				if (total == totalNum && i+1 <= entityList.size() && productDate.equals(entityList.get(i+1).getProduceDate())){
		//					result.put("code", "0");
		//					result.put("msg", "校验通过!");
		//					inEntity.setPartId(entityList.get(i).getId()+"");
		//					outStockMapper.insert(inEntity);
		//					result.put("id", inEntity.getOutId());
		//					return result;
		//				}
		//			}
		//		}
		//	} else {
		//		result.put("msg", "该型号库存中已清空，请检查!");
		//		return result;
		//	}
		}
		return result;
	}

	@DSTransactional
	public List<Map> getHisOutOrderList(JSONObject jsonObject){
		return outStockMapper.selectOutHisList();
	}

	@DSTransactional
	public List<Map> getPartByDesc(JSONObject object) throws Exception {

		String desc = object.getString("desc");
		String partNo = object.getString("partNo");

		return baseMapper.getPartByDesc(desc, partNo);
	}

	@DSTransactional
	public JSONObject getStockListByPartId(JSONObject object) throws Exception {

		Integer partId = object.getInteger("partId");
		Integer currentPage = object.getInteger("currentPage");
		Integer pageSize = object.getInteger("pageSize");
		Integer warehouseId = object.getInteger("warehouseId");
		if (null == partId){
			throw new Exception("请选择物料！");
		}
		if (null == currentPage){
			throw new Exception("currentPage is null！");
		}
		if (null == pageSize){
			pageSize = 10;
		}
		JSONObject obj = new JSONObject();
		Map total = baseMapper.getStockCountByPartId(partId);
		obj.put("totalCount", total.get("totalCount"));
		obj.put("totalQty", total.get("totalQty"));
		List<Map> list = baseMapper.getStockListByPartId(partId, (currentPage - 1) * pageSize, pageSize, warehouseId);
		obj.put("list", list);
		return obj;
	}

	@DSTransactional
	public Map updateStockInfo(JSONObject object) throws Exception {

		Integer stockId = object.getInteger("stockId");
		WmsStockEntity entity = baseMapper.getDetailById(stockId);

		if (null == stockId){
			throw new Exception("请扫描物料，再做更新！");
		}
		BigDecimal qty = object.getBigDecimal("qty");
		if (null == qty || qty.intValue() == 0){
			throw new Exception("请输入数量！");
		}
		if ("3".equals(entity.getLockStatus())){
			throw new Exception("锁定状态，不允许修改，请先解锁！");
		}

		String jdeNo = object.getString("jdeNo");
		String produceDate = object.getString("produceDate");
		produceDate =produceDate.replaceAll("/","-");
		WmsStockEntity stock = new WmsStockEntity();
		stock.setId(stockId);
		stock.setQty(qty);
		stock.setJdeNo(jdeNo);
		stock.setProduceDate(produceDate);
		baseMapper.updateById(stock);

		return baseMapper.getStockInfo(entity.getReelNo());
	}

	@DSTransactional
	public void saveReCheck(JSONObject object) throws Exception {

		PopularUser user = SecurityUtils.getUser();
		String relNo = "";
		String partNo = object.getString("partNo");
		String vendorNo = object.getString("vendorNo");
		String lotNo = object.getString("lotNo");
		String serialNumber = object.getString("serialNumber");

		if (StringUtils.isNotEmpty(vendorNo)) {
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" +(StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		WmsStockEntity where = new WmsStockEntity();
		WmsStockEntity entywhere = new WmsStockEntity();
		entywhere.setReelNo(relNo);
		entywhere.setStatus(1);
		where.setStatus(1);
		//where.setSysLotNo(lotNo);
		//QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
		QueryWrapper<WmsStockEntity> entywrapper = Wrappers.query(entywhere);
		//List<WmsStockEntity> entityList = baseMapper.selectList(wrapper);
		WmsStockEntity entity = baseMapper.selectOne(entywrapper);

		if (null == entity ){
			throw new Exception("物料不在库存或状态不是入库物料，请检查！");
		}

		WmsRecheckHtEntity reHtWhere = new WmsRecheckHtEntity();
		reHtWhere.setReelNo(relNo);
		reHtWhere.setStatus(0);
		QueryWrapper<WmsRecheckHtEntity> queryWrapper = Wrappers.query(reHtWhere);
		List<WmsRecheckHtEntity> reHtList = wmsRecheckHtMapper.selectList(queryWrapper);
		if (null != reHtList && reHtList.size() > 0){
			throw new Exception("该物料已扫描过，请勿重复扫描！");
		}

		WmsRecheckHtEntity reHtSysWhere = new WmsRecheckHtEntity();
		reHtSysWhere.setUpdateUserid(user.getId().intValue());
		reHtSysWhere.setStatus(0);
		QueryWrapper<WmsRecheckHtEntity> sysQueryWrapper = Wrappers.query(reHtSysWhere);
		List<WmsRecheckHtEntity> sysReHtList = wmsRecheckHtMapper.selectList(sysQueryWrapper);

		if (null != sysReHtList && sysReHtList.size() > 0){
			if (!sysReHtList.get(0).getSysLotNo().equals(entity.getStockType())){
				throw new Exception("该物料与之前扫描的物料不为同一批次，请检查！");
			}
		}

		//更新库存锁定状态
		//entity.setLockStatus("3");
		Map paramMap = new HashMap();
		paramMap.put("lockStatus","3");
		paramMap.put("sysLotNo",lotNo);
		paramMap.put("status",1);
		baseMapper.updateRecheckList(paramMap);

		//保存新的recheckht表
		WmsRecheckHtEntity recheckHt = new WmsRecheckHtEntity();
		BeanUtils.copyProperties(entity, recheckHt);
		recheckHt.setId(null);
		recheckHt.setStatus(0);
		//recheckHt.setPdlineId(inspectEntity.getInspectId());
		recheckHt.setUpdateUserid(user.getId().intValue());
		recheckHt.setUpdateTime(LocalDateTime.now());
		wmsRecheckHtMapper.insert(recheckHt);

	}

	@DSTransactional
	public void submitReCheck(JSONObject object) throws Exception{
		PopularUser user = SecurityUtils.getUser();
		WmsRecheckHtEntity reHtWhere = new WmsRecheckHtEntity();
		reHtWhere.setUpdateUserid(user.getId().intValue());
		reHtWhere.setStatus(0);
		QueryWrapper<WmsRecheckHtEntity> queryWrapper = Wrappers.query(reHtWhere);
		List<WmsRecheckHtEntity> reHtList = wmsRecheckHtMapper.selectList(queryWrapper);

		if (null == reHtList || reHtList.size() < 1){
			throw new Exception("库中无数据，请勿提交！");
		}

		WmsInspectEntity inspectEntity = new WmsInspectEntity();
		inspectEntity.setInspectCode(reHtList.get(0).getSysLotNo());
		inspectEntity.setPartId(reHtList.get(0).getPartId() + "");
		if (reHtList.get(0).getStockType().equals("C")) {
			inspectEntity.setInspectType("IQC");
			inspectEntity.setInspectProcess("IQC");
		} else {
			inspectEntity.setInspectType("QC");
			inspectEntity.setInspectProcess("QC");
		}
		inspectEntity.setStatus(0);
		inspectEntity.setCreateBy(user.getId().intValue() + "");
		inspectEntity.setUpdateBy(user.getId().intValue() + "");
		inspectEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		inspectEntity.setCreateTime(LocalDateTime.now());
		inspectEntity.setUpdateTime(LocalDateTime.now());
		inspectEntity.setReCheck(2);
		inspectService.save(inspectEntity);

		WmsInspectRelEntity relEntity = new WmsInspectRelEntity();
		relEntity.setStockId(reHtList.get(0).getId());
		relEntity.setInspectId(inspectEntity.getInspectId());
		relMapper.insert(relEntity);

		for (int i = 0; i < reHtList.size(); i++) {
			reHtList.get(i).setPdlineId(inspectEntity.getInspectId());
			reHtList.get(i).setStatus(1);
			wmsRecheckHtMapper.updateById(reHtList.get(i));
		}
	}

	@DSTransactional
	public void delReCheck(JSONObject object) throws Exception {

		String relNo = "";
		String partNo = object.getString("partNo");
		String vendorNo = object.getString("vendorNo");
		String lotNo = object.getString("lotNo");
		String serialNumber = object.getString("serialNumber");

		if (StringUtils.isNotEmpty(vendorNo)) {
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" +(StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		WmsRecheckHtEntity where = new WmsRecheckHtEntity();
		where.setReelNo(relNo);
		where.setStatus(0);
		QueryWrapper<WmsRecheckHtEntity> wrapper = Wrappers.query(where);
		WmsRecheckHtEntity entity = wmsRecheckHtMapper.selectOne(wrapper);

		if (null == entity){
			throw new Exception("该物料不是复检状态，请检查！");
		}

		wmsRecheckHtMapper.deleteById(entity.getId());
	}

	@DSTransactional
	public List getReCheck(JSONObject object) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		return  baseMapper.getReCheckListByUserId(user.getId().intValue(), 0);
	}

	@DSTransactional
	public List getReCheckOrSpotCheck(JSONObject object) throws Exception {
		//PopularUser user = SecurityUtils.getUser();
		//Integer checkType = object.getInteger("checkType");
		return  baseMapper.getReCheckOrSpotCheck();
	}

	@DSTransactional
	public void saveSpotCheck(JSONObject object) throws Exception {

		String machineCode = object.getString("machineCode");
		String lotNo = object.getString("lotNo");
		Map partId = baseMapper.getMachineIdByCode(machineCode);
		PopularUser user = SecurityUtils.getUser();

		if (null == partId || null == partId.get("modelCode") || StringUtils.isBlank((CharSequence) partId.get("modelCode"))){
			throw new Exception("当前机台未排产生产的料号，请检查！");
		}

		//更新库存锁定状态
		WmsStockEntity where = new WmsStockEntity();
		where.setPartId(Integer.valueOf((String) partId.get("modelCode")));
		where.setStatus(1);
		QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(where);
		WmsStockEntity updateStatus = new WmsStockEntity();
		updateStatus.setLockStatus("3");
		baseMapper.update(updateStatus, queryWrapper);

		WmsInspectEntity inspectEntity = new WmsInspectEntity();
		inspectEntity.setInspectCode(lotNo);
		inspectEntity.setPartId(partId.get("modelCode") + "");
		inspectEntity.setInspectType("QC");
		inspectEntity.setInspectProcess("QC");
		inspectEntity.setStatus(0);
		inspectEntity.setCreateBy(user.getId().intValue() + "");
		inspectEntity.setUpdateBy(user.getId().intValue() + "");
		inspectEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		inspectEntity.setCreateTime(LocalDateTime.now());
		inspectEntity.setUpdateTime(LocalDateTime.now());
		inspectEntity.setReCheck(3);
		inspectService.save(inspectEntity);

	}

	@DSTransactional
	public void delSpotCheck(JSONObject object) throws Exception {

		String machineCode = object.getString("machineCode");
		Map partId = baseMapper.getMachineIdByCode(machineCode);
		PopularUser user = SecurityUtils.getUser();

		if (null == partId || null == partId.get("modelCode") || StringUtils.isBlank((CharSequence) partId.get("modelCode"))){
			throw new Exception("当前机台未排产生产的料号，请检查！");
		}

		//更新库存锁定状态
		WmsInspectEntity where = new WmsInspectEntity();
		where.setPartId(partId.get("modelCode")+"");
		where.setStatus(0);
		where.setReCheck(3);
		QueryWrapper<WmsInspectEntity> queryWrapper = Wrappers.query(where);
		inspectService.remove(queryWrapper);
	}

	public static void main(String[] args) {
		System.out.println("2024/02/04".compareTo("2024/01/03"));
	}
}