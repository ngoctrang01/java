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
import cn.populartech.popular.mom.entity.SysTempletHt;
import cn.populartech.popular.mom.mapper.SysTempletHtMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysTemplet;
import cn.populartech.popular.mom.mapper.SysTempletMapper;
import cn.populartech.popular.mom.service.SysTempletService;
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
 * @date 2023-03-16 11:03:15
 */
@Service
public class SysTempletServiceImpl extends ServiceImpl<SysTempletMapper, SysTemplet> implements SysTempletService {

	@Autowired
	private SysTempletHtMapper sysTempletHtMapper;
	@Override
	public boolean updateInfo(SysTemplet sysTemplet) {
		PopularUser user = SecurityUtils.getUser();
		sysTemplet.setUpdateTime(LocalDateTime.now());
		sysTemplet.setUpdateBy(user.getUsername());
		sysTemplet.setTenantId(user.getTenantId());
		SysTempletHt sysTempletHt = new SysTempletHt();
		BeanUtils.copyProperties(sysTemplet,sysTempletHt);
		sysTempletHtMapper.insert(sysTempletHt);
		updateById(sysTemplet);
		return true;
	}

	@Override
	public boolean saveInfo(SysTemplet sysTemplet) {
		PopularUser user = SecurityUtils.getUser();
		sysTemplet.setTenantId(user.getTenantId());
		sysTemplet.setCreateTime(LocalDateTime.now());
		sysTemplet.setCreateBy(user.getUsername());
		save(sysTemplet);
		SysTempletHt sysTempletHt = new SysTempletHt();
		BeanUtils.copyProperties(sysTemplet,sysTempletHt);
		sysTempletHtMapper.insert(sysTempletHt);
		return true;


	}

	@Override
	public IPage<Map> getSysTempletPage(Page page, SysTemplet sysTemplet) {
		Map parmamMap = new HashMap();
		parmamMap.put("enabled",sysTemplet.getEnabled());
		parmamMap.put("templetName",sysTemplet.getTempletName());
		parmamMap.put("templetType",sysTemplet.getTempletType());
		PopularUser user = SecurityUtils.getUser();
		parmamMap.put("tenantId",user.getTenantId());
		return baseMapper.getSysTempletPage(page,parmamMap);
	}
}
