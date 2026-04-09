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
import cn.populartech.popular.mom.entity.SysScraperHt;
import cn.populartech.popular.mom.entity.SysStencil;
import cn.populartech.popular.mom.mapper.SysScraperHtMapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysScraper;
import cn.populartech.popular.mom.mapper.SysScraperMapper;
import cn.populartech.popular.mom.service.SysScraperService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-17 19:19:54
 */
@Service
public class SysScraperServiceImpl extends ServiceImpl<SysScraperMapper, SysScraper> implements SysScraperService {

	@Autowired
	private SysScraperHtMapper sysScraperHtMapper;
	@Override
	public R saveScraper(SysScraper sysScraper) {
		PopularUser user = SecurityUtils.getUser();
		SysScraper queryModel = new SysScraper();
		if(StringUtils.isEmpty(sysScraper.getScraperCode())){
			return R.failed("刮刀编码不能为空！");
		}
		queryModel.setScraperCode(sysScraper.getScraperCode());
		QueryWrapper<SysScraper> nameWrapper = Wrappers.query(queryModel);
		List<SysScraper> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("刮刀编码已录入，请勿重复使用！");
		}
		sysScraper.setTenantId(user.getTenantId().intValue());
		sysScraper.setCreateUseerid(user.getId().intValue());
		sysScraper.setCreateTime(LocalDateTime.now());
		sysScraper.setStatus("I");
		save(sysScraper);
		//保存到历史表
		SysScraperHt scraperHt = new SysScraperHt();
		BeanUtils.copyProperties(sysScraper,scraperHt);
		sysScraperHtMapper.insert(scraperHt);
		return R.ok();
	}

	@Override
	public boolean updateScraper(SysScraper sysScraper) {
		PopularUser user = SecurityUtils.getUser();
		//SysStage stage =getById(sysStage.getStageId());
		sysScraper.setUpdateTime(LocalDateTime.now());
		sysScraper.setUpdateUserid(user.getId().intValue());
		SysScraperHt scraperHt = new SysScraperHt();
		BeanUtils.copyProperties(sysScraper,scraperHt);
		sysScraperHtMapper.insert(scraperHt);
		updateById(sysScraper);
		return true;
	}
}
