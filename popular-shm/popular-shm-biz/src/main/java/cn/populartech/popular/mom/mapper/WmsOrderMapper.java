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

package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.WmsOrder;
import cn.populartech.popular.mom.entity.WmsOrderDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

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
}
