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

import cn.populartech.popular.warehouse.constants.Source;
import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailPageResp;
import cn.populartech.popular.warehouse.entity.WmsOrderDetail;
import cn.populartech.popular.warehouse.entity.WmsOrderDetailDto;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-17 16:45:46
 */
@Mapper
public interface WmsOrderDetailMapper extends PopularBaseMapper<WmsOrderDetail> {


	List<WmsOrderDetailDto> getWmsOrderDetailList(@Param("page") Integer page, @Param("pageSize") Integer pageSize,
												  @Param("wmsOrderDetailDto") WmsOrderDetailDto wmsOrderDetailDto, @Param("tenantId") Integer tenantId);

	Integer getWmsOrderDetailTotal(@Param("wmsOrderDetailDto") WmsOrderDetailDto wmsOrderDetailDto, @Param("tenantId") Integer tenantId);

    Page<WmsOrderDetailPageResp> getPage(Page page,@Param("req") WmsOrderDetailPageReq req);

}
