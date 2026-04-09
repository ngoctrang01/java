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
import cn.populartech.popular.warehouse.entity.WmsOrder;
import cn.populartech.popular.warehouse.entity.WmsOrderHt;
import cn.populartech.popular.warehouse.mapper.SysVendorMapper;
import cn.populartech.popular.warehouse.mapper.WmsOrderHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsOrderMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
public class WmsOrderServiceImpl extends ServiceImpl<WmsOrderMapper, WmsOrder> {

	@Autowired
	private WmsOrderHtMapper wmsOrderHtMapper;

	@Autowired
	private SysVendorMapper sysVendorMapper;

	public boolean saveInfo(WmsOrder wmsOrder) {
		if (wmsOrder.getOrderId() != null){
			throw new CheckedException("请不要传入id");
		}
		return save(wmsOrder);
	}

	public boolean fixTypeCodeOnly(Integer tenantId, String code) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, code);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}

	@Transactional(rollbackFor = Exception.class)
	public Map removeWmsOrderById(Integer orderId) {
		Map returnMap = new HashMap();
		try {
			saveHtById(orderId);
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

	@Transactional(rollbackFor = Exception.class)
	public boolean updateWmsOrderById(WmsOrder wmsOrder) {
		saveHtById(wmsOrder.getOrderId());
		PopularUser user = SecurityUtils.getUser();
		wmsOrder.setUpdateUserid(user.getId().intValue());
		wmsOrder.setUpdateTime(LocalDateTime.now());
		updateById(wmsOrder);
		return true;
	}

	public void saveHtById(Integer orderId) {
		WmsOrder old = getById(orderId);
		WmsOrderHt wmsOrderHt =  new WmsOrderHt();
		BeanUtils.copyProperties(old,wmsOrderHt);
		wmsOrderHtMapper.insert(wmsOrderHt);
	}

	public List getVenDor() {
		PopularUser user = SecurityUtils.getUser();
		return sysVendorMapper.getVenDor(user.getTenantId().intValue());
	}

}
