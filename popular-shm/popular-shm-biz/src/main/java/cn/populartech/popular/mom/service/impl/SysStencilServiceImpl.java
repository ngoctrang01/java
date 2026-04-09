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
import cn.populartech.popular.mom.dto.SysStencilDto;
import cn.populartech.popular.mom.entity.SysStageHt;
import cn.populartech.popular.mom.entity.SysStencilHt;
import cn.populartech.popular.mom.mapper.SysStencilHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysStencil;
import cn.populartech.popular.mom.mapper.SysStencilMapper;
import cn.populartech.popular.mom.service.SysStencilService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-12 14:45:12
 */
@Service
public class SysStencilServiceImpl extends ServiceImpl<SysStencilMapper, SysStencil> implements SysStencilService {

	@Autowired
	private SysStencilHtMapper sysStencilHtMapper;
	@Override
	public R saveStencil(SysStencil sysStencilDto) {
		PopularUser user = SecurityUtils.getUser();
		SysStencil queryModel = new SysStencil();
		if(StringUtils.isEmpty(sysStencilDto.getStencilCode())){
			return R.failed("钢网编码不能为空！");
		}
		queryModel.setStencilCode(sysStencilDto.getStencilCode());
		QueryWrapper<SysStencil> nameWrapper = Wrappers.query(queryModel);
		List<SysStencil> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("钢网编码已录入，请勿重复使用！");
		}
		sysStencilDto.setTenantId(user.getTenantId().intValue());
		sysStencilDto.setCreateTime(LocalDateTime.now());
		sysStencilDto.setCreateUserid(user.getId().intValue());

		sysStencilDto.setStatus("I");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

		save(sysStencilDto);
		SysStencilHt sysStencilHt = new SysStencilHt();
		BeanUtils.copyProperties(sysStencilDto,sysStencilHt);
		sysStencilHtMapper.insert(sysStencilHt);
		return R.ok();
	}

	@Override
	public R updateStencil(SysStencilDto sysStencilDto) {
//		SysStencil queryModel = new SysStencil();
//		queryModel.setStencilCode(sysStencilDto.getStencilCode());
//		QueryWrapper<SysStencil> nameWrapper = Wrappers.query(queryModel);
//		List<SysStencil> list = baseMapper.selectList(nameWrapper);
//		if(null != list && list.size()>0){
//			return R.failed("钢网编码已录入，请勿重复使用！");
//		}
		PopularUser user = SecurityUtils.getUser();
		sysStencilDto.setUpdateTime(LocalDateTime.now());
		sysStencilDto.setUpdateUserid(user.getId().intValue());
		SysStencilHt sysStencilHt = new SysStencilHt();
		SysStencil stencil =new SysStencil();
		BeanUtils.copyProperties(sysStencilDto,stencil);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		if(null!=sysStencilDto.getMakeDate()){
			stencil.setMakeDate(LocalDateTime.parse(sysStencilDto.getMakeDate(),formatter));
		}
		BeanUtils.copyProperties(stencil,sysStencilHt);
		sysStencilHtMapper.insert(sysStencilHt);
		updateById(stencil);
		return R.ok();
	}
}
