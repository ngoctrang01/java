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
import cn.populartech.popular.mom.entity.SysQcSamplingRuleDetail;
import cn.populartech.popular.mom.entity.SysQcSamplingRuleDetailHt;
import cn.populartech.popular.mom.mapper.SysQcSamplingRuleDetailHtMapper;
import cn.populartech.popular.mom.mapper.SysQcSamplingRuleDetailMapper;
import cn.populartech.popular.mom.service.SysQcSamplingRuleDetailService;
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
 * @date 2023-04-08 21:50:36
 */
@Service
public class SysQcSamplingRuleDetailServiceImpl extends ServiceImpl<SysQcSamplingRuleDetailMapper, SysQcSamplingRuleDetail> implements SysQcSamplingRuleDetailService {

	@Autowired
	private SysQcSamplingRuleDetailHtMapper sysQcSamplingRuleDetailHtMapper;

	@Override
	public Map saveInfo(SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			sysQcSamplingRuleDetail.setCreateTime(LocalDateTime.now());
			sysQcSamplingRuleDetail.setCreateUseerid(user.getId().intValue());
			sysQcSamplingRuleDetail.setTenantId(user.getTenantId().intValue());
			save(sysQcSamplingRuleDetail);

			SysQcSamplingRuleDetailHt sysQcSamplingRuleDetailHt = new SysQcSamplingRuleDetailHt();
			BeanUtils.copyProperties(sysQcSamplingRuleDetail,sysQcSamplingRuleDetailHt);
			sysQcSamplingRuleDetailHtMapper.insert(sysQcSamplingRuleDetailHt);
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
	public Map removeRuleDetailById(Integer id) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			SysQcSamplingRuleDetail samplingRuleDetail = getById(id);

			SysQcSamplingRuleDetailHt qcSamplingRuleDetailHt = new SysQcSamplingRuleDetailHt();
			BeanUtils.copyProperties(samplingRuleDetail,qcSamplingRuleDetailHt);
			qcSamplingRuleDetailHt.setUpdateUserid(user.getId().intValue());
			qcSamplingRuleDetailHt.setUpdateTime(LocalDateTime.now());
			sysQcSamplingRuleDetailHtMapper.insert(qcSamplingRuleDetailHt);

			removeById(id);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
	}

	@Override
	public boolean updateSysQcSamplingRule(SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
		PopularUser user = SecurityUtils.getUser();
		sysQcSamplingRuleDetail.setUpdateTime(LocalDateTime.now());
		sysQcSamplingRuleDetail.setUpdateUserid(user.getId().intValue());

		SysQcSamplingRuleDetailHt sysQcSamplingRuleDetailHt = new SysQcSamplingRuleDetailHt();
		BeanUtils.copyProperties(sysQcSamplingRuleDetail,sysQcSamplingRuleDetailHt);
		sysQcSamplingRuleDetailHtMapper.insert(sysQcSamplingRuleDetailHt);

		updateById(sysQcSamplingRuleDetail);
		return true;
	}
}
