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
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysStencilPartnoHtEntity;
import cn.populartech.popular.mom.mapper.SysStencilPartnoHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysStencilPartnoEntity;
import cn.populartech.popular.mom.mapper.SysStencilPartnoMapper;
import cn.populartech.popular.mom.service.SysStencilPartnoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2023-06-13 18:48:44
 */
@Service
public class SysStencilPartnoServiceImpl extends ServiceImpl<SysStencilPartnoMapper, SysStencilPartnoEntity> implements SysStencilPartnoService {

	@Autowired
	private SysStencilPartnoHtMapper sysStencilPartnoHtMapper;
	@Override
	public Page getsysStencilPartnoPage(Page page, SysStencilPartnoEntity sysStencilPartno) {
		Map paramMap = new HashMap();
		paramMap.put("stencilId",sysStencilPartno.getStencilId());
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("tenantId",user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List detailList = baseMapper.getsysStencilPartnoPage(paramMap);
		int total = baseMapper.getsysStencilPartnoCount(paramMap);
		page.setRecords(detailList);
		page.setTotal(total);
		return  page;
	}

	@Override
	public boolean updateInfo(SysStencilPartnoEntity sysStencilPartnoEntity) {
		PopularUser user = SecurityUtils.getUser();
		sysStencilPartnoEntity.setUpdateTime(LocalDateTime.now());
		sysStencilPartnoEntity.setUpdateUserid(user.getId().intValue());
		SysStencilPartnoHtEntity partnoHtEntity = new SysStencilPartnoHtEntity();
		BeanUtils.copyProperties(sysStencilPartnoEntity,partnoHtEntity);
		sysStencilPartnoHtMapper.insert(partnoHtEntity);
		baseMapper.updateById(sysStencilPartnoEntity);
		return true;
	}

	@Override
	public R saveInfo(SysStencilPartnoEntity sysStencilPartnoEntity) {
		PopularUser user = SecurityUtils.getUser();
		SysStencilPartnoEntity queryModel = new SysStencilPartnoEntity();
		queryModel.setStencilId(sysStencilPartnoEntity.getStencilId());
		queryModel.setPartId(sysStencilPartnoEntity.getPartId());
		QueryWrapper<SysStencilPartnoEntity> nameWrapper = Wrappers.query(queryModel);
		List<SysStencilPartnoEntity> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("已添加的料号，请勿重复操作！");
		}
		sysStencilPartnoEntity.setTenantId(user.getTenantId().intValue());
		sysStencilPartnoEntity.setCreateTime(LocalDateTime.now());
		sysStencilPartnoEntity.setCreateUserid(user.getId().intValue());
		save(sysStencilPartnoEntity);
		SysStencilPartnoHtEntity detailHt = new SysStencilPartnoHtEntity();
		BeanUtils.copyProperties(sysStencilPartnoEntity,detailHt);
		sysStencilPartnoHtMapper.insert(detailHt);
		return R.ok();
	}
}