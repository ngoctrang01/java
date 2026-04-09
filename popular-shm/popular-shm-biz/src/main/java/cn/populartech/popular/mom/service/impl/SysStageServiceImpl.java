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
import cn.populartech.popular.mom.entity.SysStage;
import cn.populartech.popular.mom.entity.SysStageHt;
import cn.populartech.popular.mom.mapper.SysStageHtMapper;
import cn.populartech.popular.mom.mapper.SysStageMapper;
import cn.populartech.popular.mom.service.SysStageService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-27 14:22:22
 */
@Service
public class SysStageServiceImpl extends ServiceImpl<SysStageMapper, SysStage> implements SysStageService {
	@Autowired
	private SysStageHtMapper sysStageHtMapper;
	@Override
	public boolean saveSysStage(SysStage sysStage) {
		PopularUser user = SecurityUtils.getUser();
		sysStage.setTenantId(user.getTenantId());
		sysStage.setCreateBy(user.getUsername());
		sysStage.setCreateTime(LocalDateTime.now());
		sysStage.setDeptId(user.getDeptId());
		sysStage.setStageId(null);
		save(sysStage);
		//保存到历史表
		SysStageHt stageHt = new SysStageHt();
		stageHt.setOperation("ADD");
		BeanUtils.copyProperties(sysStage,stageHt);
		sysStageHtMapper.insert(stageHt);
		return true;
	}

	@Override
	public boolean updateStage(SysStage sysStage) {
		PopularUser user = SecurityUtils.getUser();
		//SysStage stage =getById(sysStage.getStageId());
		sysStage.setUpdateTime(LocalDateTime.now());
		sysStage.setUpdateBy(user.getUsername());
		SysStageHt stageHt = new SysStageHt();
		BeanUtils.copyProperties(sysStage,stageHt);
		stageHt.setOperation("UPDATE");
		sysStageHtMapper.insert(stageHt);
		updateById(sysStage);
		return true;
	}

	@Override
	public R getSysStagePage(Page page, SysStage sysStage) {
		PopularUser user = SecurityUtils.getUser();
		sysStage.setTenantId(user.getTenantId());
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("stageName",sysStage.getStageName());
		paramMap.put("stageCode",sysStage.getStageCode());
		paramMap.put("enabled",sysStage.getEnabled());
		return R.ok(baseMapper.getSysStagePage(page,paramMap,new DataScope()));
	}
}
