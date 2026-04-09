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
import cn.populartech.popular.mom.entity.SysQcSamplingPlan;
import cn.populartech.popular.mom.entity.SysQcSamplingPlanDetailHt;
import cn.populartech.popular.mom.mapper.SysQcSamplingPlanDetailHtMapper;
import cn.populartech.popular.mom.mapper.SysQcSamplingPlanHtMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysQcSamplingPlanDetail;
import cn.populartech.popular.mom.mapper.SysQcSamplingPlanDetailMapper;
import cn.populartech.popular.mom.service.SysQcSamplingPlanDetailService;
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
 * @date 2023-04-13 22:45:31
 */
@Service
public class SysQcSamplingPlanDetailServiceImpl extends ServiceImpl<SysQcSamplingPlanDetailMapper, SysQcSamplingPlanDetail> implements SysQcSamplingPlanDetailService {

	@Autowired
	private SysQcSamplingPlanDetailHtMapper samplingPlanDetailHtMapper;

	@Override
	public Map saveInfo(SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			sysQcSamplingPlanDetail.setTenantId(user.getTenantId().intValue());
			sysQcSamplingPlanDetail.setCreateTime(LocalDateTime.now());
			sysQcSamplingPlanDetail.setCreateUseerid(user.getId().intValue());
			save(sysQcSamplingPlanDetail);

			SysQcSamplingPlanDetailHt samplingPlanDetailHt = new SysQcSamplingPlanDetailHt();
			BeanUtils.copyProperties(sysQcSamplingPlanDetail,samplingPlanDetailHt);
			samplingPlanDetailHtMapper.insert(samplingPlanDetailHt);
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
	public boolean updateSamplingPlanDetailById(SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
		PopularUser user = SecurityUtils.getUser();
		sysQcSamplingPlanDetail.setUpdateTime(LocalDateTime.now());
		sysQcSamplingPlanDetail.setUpdateUserid(user.getId().intValue());

		SysQcSamplingPlanDetailHt samplingPlanDetailHt = new SysQcSamplingPlanDetailHt();
		BeanUtils.copyProperties(sysQcSamplingPlanDetail,samplingPlanDetailHt);
		samplingPlanDetailHtMapper.insert(samplingPlanDetailHt);
		updateById(sysQcSamplingPlanDetail);
		return true;
	}

	@Override
	public Map removeSamplingDetailById(Integer samplingId) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			SysQcSamplingPlanDetail sysQcSamplingPlanDetail = getById(samplingId);
			SysQcSamplingPlanDetailHt samplingPlanDetailHt = new SysQcSamplingPlanDetailHt();
			BeanUtils.copyProperties(sysQcSamplingPlanDetail,samplingPlanDetailHt);

			samplingPlanDetailHt.setUpdateTime(LocalDateTime.now());
			samplingPlanDetailHt.setUpdateUserid(user.getId().intValue());
			samplingPlanDetailHtMapper.insert(samplingPlanDetailHt);

			removeById(samplingId);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}

		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
	}
}
