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
package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.WmsOrderDto;
import cn.populartech.popular.mom.entity.WmsOrderHt;
import cn.populartech.popular.mom.enums.WmsOrderEnum;
import cn.populartech.popular.mom.mapper.SysVendorMapper;
import cn.populartech.popular.mom.mapper.WmsOrderHtMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.WmsOrder;
import cn.populartech.popular.mom.mapper.WmsOrderMapper;
import cn.populartech.popular.mom.service.WmsOrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@Service
public class WmsOrderServiceImpl extends ServiceImpl<WmsOrderMapper, WmsOrder> implements WmsOrderService {

	@Autowired
	private WmsOrderHtMapper wmsOrderHtMapper;

	@Autowired
	private SysVendorMapper sysVendorMapper;

	@Override
	public Map saveInfo(WmsOrder wmsOrder) {
		Map returnMap = new HashMap();
		try {
			save(wmsOrder);

			WmsOrderHt wmsOrderHt =  new WmsOrderHt();
			BeanUtils.copyProperties(wmsOrder,wmsOrderHt);
			wmsOrderHtMapper.insert(wmsOrderHt);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","保存失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","添加成功");
		return returnMap;
	}

	@Override
	public boolean fixTypeCodeOnly(Integer tenantId, String code) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, code);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}

	@Override
	public Map removeWmsOrderById(Integer orderId) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			WmsOrder wmsOrder = getById(orderId);

			WmsOrderHt wmsOrderHt =  new WmsOrderHt();
			BeanUtils.copyProperties(wmsOrder,wmsOrderHt);

			wmsOrderHt.setUpdateUserid(user.getId().intValue());
			wmsOrderHt.setUpdateTime(LocalDateTime.now());
			wmsOrderHtMapper.insert(wmsOrderHt);

			removeById(orderId);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
	}

	@Override
	public boolean updateWmsOrderById(WmsOrder wmsOrder) {
		PopularUser user = SecurityUtils.getUser();
		wmsOrder.setUpdateUserid(user.getId().intValue());
		wmsOrder.setUpdateTime(LocalDateTime.now());

		WmsOrderHt wmsOrderHt =  new WmsOrderHt();
		BeanUtils.copyProperties(wmsOrder,wmsOrderHt);
		wmsOrderHtMapper.insert(wmsOrderHt);

		updateById(wmsOrder);
		return true;
	}

	@Override
	public List getVenDor() {
		PopularUser user = SecurityUtils.getUser();
		return sysVendorMapper.getVenDor(user.getTenantId().intValue());
	}

	@Override
	public IPage<WmsOrder> pageDto(Page page, WmsOrderDto wmsOrder) {
		PopularUser user = SecurityUtils.getUser();
		int pageCurr = ((int)(page.getCurrent()) - 1) * (int)page.getSize();
		List<WmsOrderDto> list = baseMapper.getWmsOrderList(pageCurr, (int) page.getSize(), wmsOrder, user.getTenantId().intValue(), wmsOrder.getOrderType());

		page.setRecords(list);
		page.setTotal(Long.parseLong(baseMapper.getWmsOrderTotal(wmsOrder, user.getTenantId().intValue(), wmsOrder.getOrderType())+""));
		return page;
	}
}
