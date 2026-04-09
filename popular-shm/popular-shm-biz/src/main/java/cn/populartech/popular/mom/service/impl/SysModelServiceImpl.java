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
import cn.populartech.popular.mom.entity.SysModelHt;
import cn.populartech.popular.mom.mapper.SysModelHtMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysModel;
import cn.populartech.popular.mom.mapper.SysModelMapper;
import cn.populartech.popular.mom.service.SysModelService;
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
 * @date 2022-12-28 15:52:02
 */
@Service
public class SysModelServiceImpl extends ServiceImpl<SysModelMapper, SysModel> implements SysModelService {
	@Autowired
	private SysModelHtMapper htMapper;
	@Override
	public boolean saveModel(SysModel sysModel) {
		PopularUser user = SecurityUtils.getUser();
		sysModel.setTenantId(user.getTenantId().intValue());
		sysModel.setCreateTime(LocalDateTime.now());
		sysModel.setCreateUserid(user.getId().intValue());
		save(sysModel);
		SysModelHt sysModelHt = new SysModelHt();
		BeanUtils.copyProperties(sysModel,sysModelHt);
		htMapper.insert(sysModelHt);
		return true;
	}

	@Override
	public boolean updateModel(SysModel sysModel) {
		PopularUser user = SecurityUtils.getUser();
		sysModel.setUpdateTime(LocalDateTime.now());
		sysModel.setUpdateUserid(user.getId().intValue());
		SysModelHt modelHt = new SysModelHt();
		BeanUtils.copyProperties(sysModel,modelHt);
		htMapper.insert(modelHt);
		updateById(sysModel);
		return true;
	}

	@Override
	public IPage getAllSysModel(Page page,SysModel sysModel) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("modelName",sysModel.getModelName());
		paramMap.put("modelType",sysModel.getModelType());
		paramMap.put("enabled",sysModel.getEnabled());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List<Map> modeList = baseMapper.getAllSysModel(paramMap);
		int count = baseMapper.getSysmodelCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}
}
