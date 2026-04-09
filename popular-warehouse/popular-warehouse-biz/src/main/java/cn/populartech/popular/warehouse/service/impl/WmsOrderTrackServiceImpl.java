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

import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageReq;
import cn.populartech.popular.warehouse.dto.WmsOrderDetailTrackPageResp;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import cn.populartech.popular.warehouse.mapper.WmsOrderTrackMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * 单据扫码记录
 *
 * @author pig
 * @date 2023-05-06 22:44:53
 */
@Service
public class WmsOrderTrackServiceImpl extends ServiceImpl<WmsOrderTrackMapper, WmsOrderTrackEntity> {

	/**
	 * 单据来源 0=来源wms_order(默认)，1=来源wms_rtno
	 */
	public static final Integer COMMON_ORDER_SOURCE = 0;

	public static final Integer RT_NO_SOURCE = 1;

	public Page<WmsOrderDetailTrackPageResp> getWmsOrderDetailTrackPage(Page page, WmsOrderDetailTrackPageReq req) {
		Page<WmsOrderDetailTrackPageResp> wmsOrderDetailTrackPage = getBaseMapper().getWmsOrderDetailTrackPage(page, req);
		return wmsOrderDetailTrackPage;
	}

	public WmsOrderTrackEntity getByOrderNoAndReelNo(String orderNo, String reelNo) {
		return lambdaQuery().eq(WmsOrderTrackEntity::getOrderNo, orderNo).eq(WmsOrderTrackEntity::getReelNo, reelNo).one();
	}

	public void updateByIdAndSaveHt(WmsOrderTrackEntity wmsOrderTrackEntity) {
		updateById(wmsOrderTrackEntity);
		getBaseMapper().saveToHt(wmsOrderTrackEntity.getGroupId());
	}

	@Override
	public boolean removeById (Serializable groupId) {
		getBaseMapper().saveToHt(groupId);
		return super.removeById(groupId);
	}
}