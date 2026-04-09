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
import cn.populartech.popular.mom.entity.SysRuleGroupHt;
import cn.populartech.popular.mom.mapper.SysRuleGroupHtMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysRuleGroup;
import cn.populartech.popular.mom.mapper.SysRuleGroupMapper;
import cn.populartech.popular.mom.service.SysRuleGroupService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-22 14:48:03
 */
@Service
public class SysRuleGroupServiceImpl extends ServiceImpl<SysRuleGroupMapper, SysRuleGroup> implements SysRuleGroupService {

	@Autowired
	private SysRuleGroupHtMapper sysRuleGroupHtMapper;
	@Override
	public boolean saveInfo(SysRuleGroup sysRuleGroup) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleGroup.setTenantId(user.getTenantId());
		sysRuleGroup.setCreateTime(LocalDateTime.now());
		sysRuleGroup.setCreateBy(user.getUsername());
		save(sysRuleGroup);
		SysRuleGroupHt ruleGroupHt = new SysRuleGroupHt();
		BeanUtils.copyProperties(sysRuleGroup,ruleGroupHt);
		sysRuleGroupHtMapper.insert(ruleGroupHt);
		return false;
	}

	@Override
	public boolean updateInfo(SysRuleGroup sysRuleGroup) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleGroup.setUpdateTime(LocalDateTime.now());
		sysRuleGroup.setUpdateBy(user.getUsername());
		SysRuleGroupHt ruleGroupHt = new SysRuleGroupHt();
		BeanUtils.copyProperties(sysRuleGroup,ruleGroupHt);
		sysRuleGroupHtMapper.insert(ruleGroupHt);
		updateById(sysRuleGroup);
		return false;
	}
}
