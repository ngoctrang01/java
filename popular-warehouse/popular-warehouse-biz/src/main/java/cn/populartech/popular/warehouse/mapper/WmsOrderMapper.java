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
import cn.populartech.popular.warehouse.dto.WmsOrderPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderPageResp;
import cn.populartech.popular.warehouse.entity.WmsOrder;
import cn.populartech.popular.warehouse.entity.WmsOrderDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@Mapper
public interface WmsOrderMapper extends PopularBaseMapper<WmsOrder> {

	List fixTypeCodeOnly(@Param("tenantId") Integer tenantId, @Param("code") String code);

	List<WmsOrderDto> getWmsOrderList(@Param("page") Integer page, @Param("pageSize") Integer pageSize,
									  @Param("wmsOrder") WmsOrderDto wmsOrder, @Param("tenantId") Integer tenantId, @Param("orderType") String orderType);

	Integer getWmsOrderTotal(@Param("wmsOrder")WmsOrderDto wmsOrder, @Param("tenantId") Integer tenantId, @Param("orderType") String orderType);

	/**
	 * 分页查询
	 * @param page
	 * @param req
	 * @return
	 */
	Page<WmsOrderPageResp> getPage(Page page, @Param("req") WmsOrderPageReq req);

	List<Map> selectGroupByDetail(@Param("entity") WmsOrder entity, @Param("wasIds") Integer[] wasIds, @Param("loIds") Integer[] loIds, @Param("array") Integer[] array);

	Integer insertPdTmp(@Param("orderId") Integer orderId, @Param("createUserid") Integer createUserid, @Param("array") Integer[] array, @Param("detailId") String detailId);

	void insertPdWarehouse(@Param("orderId") Integer orderId, @Param("array") Integer[] array);
	void insertPdLocation(@Param("orderId") Integer orderId, @Param("array") Integer[] array);

	void delPdWarehouse(@Param("orderId") Integer orderId);
	void delPdLocation(@Param("orderId") Integer orderId);

	List<Map> getWmsOrderDetail(@Param("paramMap") Map paramMap);

	int getWmsOrderDetailCount(@Param("paramMap") Map paramMap);

	void updateStock(@Param("paramMap") Map paramMap);

	void deleteDetail(@Param("orderId") Integer orderId);

	void deletePdTmp(@Param("orderId") Integer orderId);
}
