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
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.entity.SysQcSamplingPlanHt;
import cn.populartech.popular.mom.mapper.SysQcSamplingPlanHtMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysQcSamplingPlan;
import cn.populartech.popular.mom.mapper.SysQcSamplingPlanMapper;
import cn.populartech.popular.mom.service.SysQcSamplingPlanService;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-08 21:51:42
 */
@Service
public class SysQcSamplingPlanServiceImpl extends ServiceImpl<SysQcSamplingPlanMapper, SysQcSamplingPlan> implements SysQcSamplingPlanService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SysQcSamplingPlanServiceImpl.class);

	@Autowired
	private SysQcSamplingPlanHtMapper samplingPlanHtMapper;

	@Override
	public Map saveInfo(SysQcSamplingPlan samplingPlan) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			samplingPlan.setTenantId(user.getTenantId().intValue());
			samplingPlan.setCreateTime(LocalDateTime.now());
			samplingPlan.setCreateUserid(user.getId().intValue());
			save(samplingPlan);

			SysQcSamplingPlanHt sysQcSamplingPlanHt = new SysQcSamplingPlanHt();
			BeanUtils.copyProperties(samplingPlan,sysQcSamplingPlanHt);
			samplingPlanHtMapper.insert(sysQcSamplingPlanHt);
		} catch (Exception e) {
				returnMap.put("code",false);
				returnMap.put("message","保存失败");
				return returnMap;
			}
			returnMap.put("code",true);
			returnMap.put("message","添加成功");
			return returnMap;
	}

	@Override
	public boolean updateSamplingPlan(SysQcSamplingPlan sysQcSamplingPlan) {
		PopularUser user = SecurityUtils.getUser();
		sysQcSamplingPlan.setUpdateTime(LocalDateTime.now());
		sysQcSamplingPlan.setUpdateUserid(user.getId().intValue());

		SysQcSamplingPlanHt sysQcSamplingPlanHt = new SysQcSamplingPlanHt();
		BeanUtils.copyProperties(sysQcSamplingPlan,sysQcSamplingPlanHt);
		samplingPlanHtMapper.insert(sysQcSamplingPlanHt);
		updateById(sysQcSamplingPlan);
		return true;
	}

	@Override
	public void removeSamplingById(Integer samplingId) {
		try {
			PopularUser user = SecurityUtils.getUser();
			SysQcSamplingPlan samplingPlan = getById(samplingId);
			SysQcSamplingPlanHt sysQcSamplingPlanHt = new SysQcSamplingPlanHt();
			BeanUtils.copyProperties(samplingPlan,sysQcSamplingPlanHt);
			sysQcSamplingPlanHt.setUpdateTime(LocalDateTime.now());
			sysQcSamplingPlanHt.setUpdateUserid(user.getId().intValue());
			samplingPlanHtMapper.insert(sysQcSamplingPlanHt);
			removeById(samplingId);
		} catch (Exception e) {
			LOGGER.error("删除失败",e);
			throw e;
		}
	}

	@Override
	public Page<SysQcSamplingPlan> getPage(Page page, SysQcSamplingPlan sysQcSamplingPlan) {
		PopularUser user = SecurityUtils.getUser();
		return lambdaQuery().eq(true,SysQcSamplingPlan::getTenantId,user.getTenantId())
				.like(StringUtils.isNotBlank(sysQcSamplingPlan.getSamplingType()),SysQcSamplingPlan::getSamplingType,sysQcSamplingPlan.getSamplingType())
				.eq(StringUtils.isNotBlank(sysQcSamplingPlan.getEnabled()),SysQcSamplingPlan::getEnabled,sysQcSamplingPlan.getEnabled()).page(page);
	}

	@Override
	public List<BasePullDownVo> pullDown(BasePullDownVo req) {
		PopularUser user = SecurityUtils.getUser();
		return this.lambdaQuery().eq(true,SysQcSamplingPlan::getTenantId, user.getTenantId()).like(req.getName() != null, SysQcSamplingPlan::getSamplingType, req.getName())
				.eq(req.getId() != null, SysQcSamplingPlan::getSamplingId, req.getId()).list().stream().map(e -> {
					BasePullDownVo vo = new BasePullDownVo();
					vo.setId(e.getSamplingId());
					vo.setName(e.getSamplingType());
					return vo;
				}).collect(Collectors.toList());
	}

}
