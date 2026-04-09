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
import cn.populartech.popular.mom.entity.SysFeederTypeHt;
import cn.populartech.popular.mom.mapper.SysFeederTypeHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysFeederType;
import cn.populartech.popular.mom.mapper.SysFeederTypeMapper;
import cn.populartech.popular.mom.service.SysFeederTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 飞达类型表
 *
 * @author pigx code generator
 * @date 2023-01-12 15:00:56
 */
@Service
public class SysFeederTypeServiceImpl extends ServiceImpl<SysFeederTypeMapper, SysFeederType> implements SysFeederTypeService {

	@Autowired
	private SysFeederTypeHtMapper feederTypeHtMapper;
	@Override
	public R saveFeeder(SysFeederType sysFeederType) {
		PopularUser user = SecurityUtils.getUser();
		sysFeederType.setTenantId(user.getTenantId().intValue());
		sysFeederType.setCreateTime(LocalDateTime.now());
		sysFeederType.setCreateUserid(user.getId().intValue());
		if(StringUtils.isEmpty(sysFeederType.getFeederType())){
			return R.failed("飞达类型不能为空，请输入");
		}
		SysFeederType queryModel = new SysFeederType();
		queryModel.setFeederType(sysFeederType.getFeederType());
		QueryWrapper<SysFeederType> nameWrapper = Wrappers.query(queryModel);
		List<SysFeederType> typeList = baseMapper.selectList(nameWrapper);
		if(null != typeList && typeList.size()>0){
			return R.failed("飞达类型已录入，请勿重复使用！");
		}
		save(sysFeederType);
		SysFeederTypeHt feederTypeHt = new SysFeederTypeHt();
		BeanUtils.copyProperties(sysFeederType,feederTypeHt);
		feederTypeHtMapper.insert(feederTypeHt);
		return R.ok();
	}

	@Override
	public R updateFeeder(SysFeederType sysFeederType) {
		PopularUser user = SecurityUtils.getUser();
		sysFeederType.setUpdateTime(LocalDateTime.now());
		sysFeederType.setUpdateUserid(user.getId().intValue());
//		SysFeederType queryModel = new SysFeederType();
//		queryModel.setFeederType(sysFeederType.getFeederType());
//		QueryWrapper<SysFeederType> nameWrapper = Wrappers.query(queryModel);
//		List<SysFeederType> typeList = baseMapper.selectList(nameWrapper);
//		if(null != typeList && typeList.size()>0){
//			return R.failed("飞达类型已录入，请勿重复使用！");
//		}
		SysFeederTypeHt feederTypeHt = new SysFeederTypeHt();
		BeanUtils.copyProperties(sysFeederType,feederTypeHt);
		feederTypeHtMapper.insert(feederTypeHt);
		updateById(sysFeederType);
		return R.ok();
	}
}
