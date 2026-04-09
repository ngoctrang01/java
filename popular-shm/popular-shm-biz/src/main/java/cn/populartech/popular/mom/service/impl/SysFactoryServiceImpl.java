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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysFactoryHt;
import cn.populartech.popular.mom.mapper.SysFactoryHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysFactory;
import cn.populartech.popular.mom.mapper.SysFactoryMapper;
import cn.populartech.popular.mom.service.SysFactoryService;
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
 * @date 2023-02-08 14:44:45
 */
@Service
public class SysFactoryServiceImpl extends ServiceImpl<SysFactoryMapper, SysFactory> implements SysFactoryService {

	@Autowired
	private SysFactoryHtMapper sysFactoryHtMapper;
	@Override
	public R saveInfo(SysFactory sysFactory) {
		SysFactory queryModel = new SysFactory();
		if(StringUtils.isEmpty(sysFactory.getFactoryCode())){
			return R.failed("编码不能为空！");
		}
		if(StringUtils.isEmpty(sysFactory.getFactoryName())){
			return R.failed("名称不能为空！");
		}
		queryModel.setFactoryCode(sysFactory.getFactoryCode());
		QueryWrapper<SysFactory> nameWrapper = Wrappers.query(queryModel);
		List<SysFactory> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("编码已录入，请勿重复使用！");
		}
		PopularUser user = SecurityUtils.getUser();
		sysFactory.setTenantId(user.getTenantId());
		sysFactory.setCreateTime(LocalDateTime.now());
		sysFactory.setCreateBy(user.getUsername());
		sysFactory.setDeptId(user.getDeptId());
		sysFactory.setFactoryId(null);
		save(sysFactory);
		SysFactoryHt sysFactoryHt = new SysFactoryHt();
		BeanUtils.copyProperties(sysFactory,sysFactoryHt);
		sysFactoryHt.setOperation("ADD");
		sysFactoryHtMapper.insert(sysFactoryHt);
		return R.ok();
	}

	@Override
	public boolean updateInfo(SysFactory sysFactory) {
		PopularUser user = SecurityUtils.getUser();
		sysFactory.setUpdateTime(LocalDateTime.now());
		sysFactory.setUpdateBy(user.getUsername());
		sysFactory.setDeptId(user.getDeptId());
		SysFactoryHt sysFactoryHt = new SysFactoryHt();
 		BeanUtils.copyProperties(sysFactory,sysFactoryHt);
		sysFactoryHt.setOperation("UPDATE");
		sysFactoryHtMapper.insert(sysFactoryHt);
		updateById(sysFactory);
		return true;
	}

	@Override
	public R getSysFactoryPage(Page page, SysFactory sysFactory) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("factoryCode",sysFactory.getFactoryCode());
		paramMap.put("factoryName",sysFactory.getFactoryName());
		paramMap.put("enabled",sysFactory.getEnabled());
		return R.ok(baseMapper.getSysFactoryPage(page,paramMap,new DataScope()));
	}
}
