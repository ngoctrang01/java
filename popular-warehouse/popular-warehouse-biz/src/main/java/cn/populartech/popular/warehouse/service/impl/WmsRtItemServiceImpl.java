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
import cn.populartech.popular.warehouse.dto.WmsRtItemPageReq;
import cn.populartech.popular.warehouse.dto.WmsRtItemPageResp;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsRtItemEntity;
import cn.populartech.popular.warehouse.mapper.WmsRtItemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@Service
public class WmsRtItemServiceImpl extends ServiceImpl<WmsRtItemMapper, WmsRtItemEntity> {
	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;
	public Page<WmsRtItemPageResp> getPage(Page page, WmsRtItemPageReq req) {
		Page<WmsRtItemPageResp> wmsRtItemPage = getBaseMapper().getPage(page, req);
		for (WmsRtItemPageResp record : wmsRtItemPage.getRecords()) {
			WmsOrderDetailTrackPageReq trackPageReq = new WmsOrderDetailTrackPageReq();
			trackPageReq.setPartId(record.getPartId());
			trackPageReq.setOrderNo(record.getRtNo());
			trackPageReq.setOrderSource(WmsOrderTrackServiceImpl.RT_NO_SOURCE);
			Page<WmsOrderDetailTrackPageResp> respPage = wmsOrderTrackService.getWmsOrderDetailTrackPage(new Page<>(1,Integer.MAX_VALUE), trackPageReq);
			List<WmsOrderDetailTrackPageResp> records = respPage.getRecords();
			record.setList(records);
		}
		return wmsRtItemPage;
	}
}