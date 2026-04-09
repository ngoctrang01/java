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

package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsStockDetail;
import cn.populartech.popular.warehouse.dto.WmsStockPageReq;
import cn.populartech.popular.warehouse.dto.WmsStockPageResp;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@Mapper
public interface WmsStockMapper extends PopularBaseMapper<WmsStockEntity> {

	Page<WmsStockPageResp> page(Page page, @Param("req") WmsStockPageReq req);

	Page<WmsStockPageResp> pagePdPage(Page page, @Param("req") WmsStockPageReq req, @Param("id") Integer id);

	WmsStockDetail getDetailById(@Param("id") Integer id);

	@Insert("insert  into  wms_stock_ht select * from wms_stock where id=#{id}")
	Boolean saveToHtById(@Param("id") Integer id);


	@Insert("delete from wms_stock_ht where REEL_NO =  (select REEL_NO from wms_stock where id =#{id})")
	Boolean deleteHtById(@Param("id") Integer id);

	Integer insertStockInfo(@Param("entity") WmsStockEntity entity);

	Map getStockInfo(@Param("reelNo") String reelNo);

	List<Map> selectStockTmp(@Param("reelNo") String reelNo, @Param("status") String  status, @Param("tenantId") Integer tenantId);

	Integer selectStockTmpCount(@Param("tenantId") Integer tenantId);

	Integer insertInspectInfo(@Param("entity") WmsInspectEntity entity);

	void delStockTmpInfo(@Param("id") Integer id);

	Integer insertWmsStockTable(Integer[] list);

	void delWmsStockTable(@Param("array")Integer[] list, @Param("status") Integer status);

	void delWmsStockTmpByphysicsTable(@Param("array")Integer[] list);

	List<Map> getFifoByProduceDate(@Param("partId") Integer partId,
								   @Param("warehouseId") Integer warehouseId)
								   //@Param("locationId") Integer locationId,
								   //@Param("vendorId") Integer vendorId,
								   //@Param("lotNo") String lotNo,
								   //@Param("start") int start, @Param("end") int end)
			;

	void updateWarehouseAndLocation(@Param("partId") Integer partId,
								   @Param("warehouseId") Integer warehouseId,
								   @Param("locationId") Integer locationId,
								   @Param("vendorId") Integer vendorId,
								   @Param("lotNo") String lotNo,
								   @Param("serialNumber") String serialNumber);

	void insertWmsAllocateTrack(@Param("stockId") Integer stockId,
									@Param("oldWarehouseId") Long oldWarehouseId,
									@Param("oldLocationId") Integer oldLocationId,
									@Param("newWarehouseId") Long newWarehouseId,
									@Param("newLocationId") Integer newLocationId,
									@Param("tenantId") Integer tenantId,
									@Param("userId") Integer userId,
									@Param("type") Integer type,
									@Param("status") Integer status);

	List<Map> selectWmsAllocateTrack(@Param("stockId") Integer stockId, @Param("partNo") String partNo, @Param("warehouseId") Integer warehouseId,
									 @Param("locationId") Integer locationNo, @Param("type") Integer type, @Param("status") Integer status);

	List<Map> selectWmsAllocateTrackNew(@Param("stockId") Integer stockId, @Param("partNo") String partNo, @Param("warehouseId") Integer warehouseId,
									 @Param("locationId") Integer locationNo, @Param("type") Integer type, @Param("status") Integer status);

	List<Map> getOldLocation(@Param("reelNo") String reelNo);

	List<Map> getWarehouseBean(@Param("warehouseId") Long warehouseId);

	List<Map> getWarehouseBeanByCode(@Param("warehouseNo") String warehouseNo);

	List<Map> selectStockTmpList(@Param("warehouseId") Integer warehouseId, @Param("locationId") Integer locationId,
								@Param("status") Integer status, @Param("userId") Integer userId, @Param("type") String type);

	List<Map> getWmsOrderList(@Param("orderType") String orderType, @Param("status") Integer[] status);

	List<Map> getLocationByLocNo(@Param("warehouseId") long warehouseId, @Param("locationNo") String locationNo);

	List<Map> selectStockMap(@Param("partNo") String partNo,
							 @Param("vendorNo") String vendorId,
							 @Param("lotNo") String lotNo,
							 @Param("serialNumber") String serialNumber);

	List<Map> getOrderDetail(@Param("orderId") Integer orderId);

	List<Map> getPdOrderDetail(@Param("orderId") Integer orderId, @Param("detailId") Integer detailId);

	List<Map> selectPartByPartNo(@Param("partNo") String partNo);

	String getMaxProduceDate(@Param("partId") Integer partId,@Param("vendorId") Integer vendorId);

	List<Map> selectVendorByVendorNo(@Param("vendorNo") String vendorNo);

	List<Map> getOrderWarehouseList(@Param("orderId") Integer vendorNo);

	List<Map> getCustomerList();

	List<Map> getPartByCustId(@Param("custId") Integer custId);

	List<Map> getCustPartByCustId(@Param("custId") Integer custId);

	List<WmsStockEntity> getCheckProduct(@Param("partNo") String partNo, @Param("produceDate") String produceDate, @Param("qty") String qty);

	String getCustomerPart(@Param("customerId") Integer customerId, @Param("partId") Integer partId);

	String getInspectLevel(@Param("partId") Integer partId, @Param("stockId") Integer stockId);

	List<Map> selectMaxDate( @Param("array") List arr);

	List<Map> selectMaxDateByStock(@Param("partId") Integer partId, @Param("index") Integer index, @Param("warehouseId") Long warehouseId,
								   @Param("statusList")List statusList,@Param("warehouseList") List warehouseList,@Param("leveList") List leveList);

	List<Map> selectPartByPartId(@Param("partId") Integer partId);

	List<Map> getPartByDesc(@Param("desc") String desc, @Param("partNo") String partNo);

	Map getStockCountByPartId(@Param("partId") Integer partId);

	List<Map> getStockListByPartId(@Param("partId") Integer partId, @Param("curr") Integer curr, @Param("pageSize") Integer pageSize, @Param("warehouseId") Integer warehouseId);

	Map getMachineIdByCode(@Param("bomCode") String bomCode);

	List<Map> getReCheckListByUserId(@Param("userId") Integer userId, @Param("status") Integer status);

	List<Map> getReCheckOrSpotCheck();

	List<Map> getSysDictListByDictType(@Param("dictType") String dictType,@Param("tenantId")int tenantId);

	List<Map> getCustLevelByCustId(@Param("custId") String custId);

	List<Map> getUserRoleByCodeList(@Param("userId") int userId,@Param("roleCodeList")List roleCodeList);


	void  updateRecheckList(@Param("paramMap") Map paramMap);
	void  updateStockList(@Param("paramMap") Map paramMap);


}