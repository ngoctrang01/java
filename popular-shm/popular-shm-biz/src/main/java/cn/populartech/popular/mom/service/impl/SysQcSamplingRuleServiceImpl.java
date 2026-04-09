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
import cn.populartech.popular.mom.entity.SysQcSamplingRule;
import cn.populartech.popular.mom.entity.SysQcSamplingRuleHt;
import cn.populartech.popular.mom.mapper.SysQcSamplingRuleHtMapper;
import cn.populartech.popular.mom.mapper.SysQcSamplingRuleMapper;
import cn.populartech.popular.mom.service.SysQcSamplingRuleService;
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
 * @date 2023-04-08 21:49:52
 */
@Service
public class SysQcSamplingRuleServiceImpl extends ServiceImpl<SysQcSamplingRuleMapper, SysQcSamplingRule> implements SysQcSamplingRuleService {

	@Autowired
	private SysQcSamplingRuleHtMapper sysQcSamplingRuleHtMapper;

	@Override
	public Map saveInfo(SysQcSamplingRule sysQcSamplingRule) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			sysQcSamplingRule.setCreateTime(LocalDateTime.now());
			sysQcSamplingRule.setCreateUseerid(user.getId().intValue());
			sysQcSamplingRule.setTenantId(user.getTenantId().intValue());
			save(sysQcSamplingRule);

			SysQcSamplingRuleHt qcSamplingRuleHt = new SysQcSamplingRuleHt();
			BeanUtils.copyProperties(sysQcSamplingRule,qcSamplingRuleHt);
			sysQcSamplingRuleHtMapper.insert(qcSamplingRuleHt);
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
	public boolean updateSysQcSamplingRule(SysQcSamplingRule sysQcSamplingRule) {
		PopularUser user = SecurityUtils.getUser();
		sysQcSamplingRule.setUpdateTime(LocalDateTime.now());
		sysQcSamplingRule.setUpdateUserid(user.getId().intValue());

		SysQcSamplingRuleHt qcSamplingRuleHt = new SysQcSamplingRuleHt();
		BeanUtils.copyProperties(sysQcSamplingRule,qcSamplingRuleHt);
		sysQcSamplingRuleHtMapper.insert(qcSamplingRuleHt);
		updateById(sysQcSamplingRule);
		return true;
	}
}
