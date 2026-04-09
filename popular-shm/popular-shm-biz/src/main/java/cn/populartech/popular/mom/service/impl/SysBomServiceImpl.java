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
import cn.populartech.popular.mom.mapper.SysBomInfoMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysBom;
import cn.populartech.popular.mom.mapper.SysBomMapper;
import cn.populartech.popular.mom.service.SysBomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-07 17:26:10
 */
@Service
public class SysBomServiceImpl extends ServiceImpl<SysBomMapper, SysBom> implements SysBomService {

	@Override
	public boolean saveInfo(SysBom sysbom) {
		PopularUser user = SecurityUtils.getUser();
		sysbom.setTenantId(user.getTenantId().intValue());
		sysbom.setCreateTime(LocalDateTime.now());
		sysbom.setCreateUserid(user.getId().intValue());
		//sysbom.set(user.getDeptId());
		save(sysbom);
		return true;
	}

	@Override
	public boolean updateInfo(SysBom sysbom) {
		PopularUser user = SecurityUtils.getUser();
		sysbom.setUpdateTime(LocalDateTime.now());
		sysbom.setUpdateUserid(user.getId().intValue());
		updateById(sysbom);
		return true;
	}

	@Override
	public IPage<Map> getSysBomPage(Page page, SysBom sysBom) {
		PopularUser user = SecurityUtils.getUser();
		sysBom.setTenantId(user.getTenantId().intValue());
		return baseMapper.getSysBomPage(page,sysBom);
	}



}
