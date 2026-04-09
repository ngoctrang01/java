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
import cn.populartech.popular.mom.dto.SysFeederDto;
import cn.populartech.popular.mom.entity.SysFeederHt;
import cn.populartech.popular.mom.mapper.SysFeederHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysFeeder;
import cn.populartech.popular.mom.mapper.SysFeederMapper;
import cn.populartech.popular.mom.service.SysFeederService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-12 15:05:35
 */
@Service
public class SysFeederServiceImpl extends ServiceImpl<SysFeederMapper, SysFeeder> implements SysFeederService {

	@Autowired
	private SysFeederHtMapper feederHtMapper;
	@Override
	public R saveSysFeeder(SysFeederDto sysFeederDto) {
		SysFeeder queryModel = new SysFeeder();
		if(StringUtils.isEmpty(sysFeederDto.getFeederNo())){
			return R.failed("飞达编码不能为空！");
		}
		queryModel.setFeederNo(sysFeederDto.getFeederNo());
		QueryWrapper<SysFeeder> nameWrapper = Wrappers.query(queryModel);
		List<SysFeeder> feederList = baseMapper.selectList(nameWrapper);
		if(null != feederList && feederList.size()>0){
			return R.failed("飞达编码已录入，请勿重复使用！");
		}

		SysFeeder sysFeeder = new SysFeeder();
		PopularUser user = SecurityUtils.getUser();
		sysFeeder.setEnabled(sysFeederDto.getEnabled());
		sysFeeder.setFeederDesc(sysFeederDto.getFeederDesc());
		sysFeeder.setFeederGroup(sysFeederDto.getFeederGroup());
		sysFeeder.setFeederNo(sysFeederDto.getFeederNo());
		sysFeeder.setFeederTypeId(sysFeederDto.getFeederTypeId());
		sysFeeder.setFeederStatus(sysFeederDto.getFeederStatus());
		sysFeeder.setSide(sysFeederDto.getSide());
		sysFeeder.setUsedCount(sysFeederDto.getUsedCount());


		try {
			//yyyy-MM-dd
 			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
			//Date date = sdf.parse(sysFeederDto.getLastMaintainTime());
			sysFeeder.setLastMaintainTime(LocalDateTime.parse(sysFeederDto.getLastMaintainTime(),formatter));
		} catch (Exception e) {
			e.printStackTrace();
		}

		sysFeeder.setTenantId(user.getTenantId().intValue());
		sysFeeder.setCreateTime(LocalDateTime.now());
		sysFeeder.setCreateUserid(user.getId().intValue());
		save(sysFeeder);
		SysFeederHt feederHt = new SysFeederHt();
		BeanUtils.copyProperties(sysFeeder,feederHt);
		feederHtMapper.insert(feederHt);
		return R.ok();
	}

	@Override
	public R updateSysFeeder(SysFeederDto sysFeederDto) {
//		SysFeeder queryModel = new SysFeeder();
//		queryModel.setFeederNo(sysFeederDto.getFeederNo());
//		QueryWrapper<SysFeeder> nameWrapper = Wrappers.query(queryModel);
//		List<SysFeeder> feederList = baseMapper.selectList(nameWrapper);
//		if(null != feederList && feederList.size()>0){
//			return R.failed("飞达编码已录入，请勿重复使用！");
//		}
		SysFeeder sysFeeder = new SysFeeder();

		sysFeeder.setEnabled(sysFeederDto.getEnabled());
		sysFeeder.setFeederDesc(sysFeederDto.getFeederDesc());
		sysFeeder.setFeederGroup(sysFeederDto.getFeederGroup());
		sysFeeder.setFeederNo(sysFeederDto.getFeederNo());
		sysFeeder.setFeederTypeId(sysFeederDto.getFeederTypeId());
		sysFeeder.setFeederStatus(sysFeederDto.getFeederStatus());
		sysFeeder.setSide(sysFeederDto.getSide());
		sysFeeder.setUsedCount(sysFeederDto.getUsedCount());
		sysFeeder.setFeederId(sysFeederDto.getFeederId());


		try {
			//yyyy-MM-dd
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
			//Date date = sdf.parse(sysFeederDto.getLastMaintainTime());
			sysFeeder.setLastMaintainTime(LocalDateTime.parse(sysFeederDto.getLastMaintainTime(),formatter));
		} catch (Exception e) {
			e.printStackTrace();
		}



		PopularUser user = SecurityUtils.getUser();
		sysFeeder.setUpdateTime(LocalDateTime.now());
		sysFeeder.setUpdateUserid(user.getId().intValue());
		SysFeederHt feederHt = new SysFeederHt();
		BeanUtils.copyProperties(sysFeeder,feederHt);
		feederHtMapper.insert(feederHt);
		updateById(sysFeeder);
		return R.ok();
	}
}
