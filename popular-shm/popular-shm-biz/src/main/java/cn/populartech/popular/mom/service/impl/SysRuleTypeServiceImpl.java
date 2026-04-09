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
import cn.populartech.popular.mom.entity.SysRuleNameHt;
import cn.populartech.popular.mom.entity.SysRuleTypeHt;
import cn.populartech.popular.mom.mapper.SysRuleNameMapper;
import cn.populartech.popular.mom.mapper.SysRuleTypeHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysRuleType;
import cn.populartech.popular.mom.mapper.SysRuleTypeMapper;
import cn.populartech.popular.mom.service.SysRuleTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-21 15:48:04
 */
@Service
public class SysRuleTypeServiceImpl extends ServiceImpl<SysRuleTypeMapper, SysRuleType> implements SysRuleTypeService {

	@Autowired
	private SysRuleTypeHtMapper sysRuleTypeHtMapper;
	@Autowired
	private SysRuleNameMapper sysRuleNameMapper;
	@Override
	public boolean saveInfo(SysRuleType sysRuleType) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleType.setTenantId(user.getTenantId());
		sysRuleType.setCretaeTime(LocalDateTime.now());
		sysRuleType.setCreateBy(user.getUsername());
		save(sysRuleType);
		SysRuleTypeHt ruleTypeHt = new SysRuleTypeHt();
		BeanUtils.copyProperties(sysRuleType,ruleTypeHt);
		sysRuleTypeHtMapper.insert(ruleTypeHt);
		return true;
	}

	@Override
	public boolean updateInfo(SysRuleType sysRuleType) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleType.setUpdateTime(LocalDateTime.now());
		sysRuleType.setUpdateBy(user.getUsername());
		SysRuleTypeHt ruleTypeHt = new SysRuleTypeHt();
		BeanUtils.copyProperties(sysRuleType,ruleTypeHt);
		sysRuleTypeHtMapper.insert(ruleTypeHt);
		updateById(sysRuleType);
		return true;
	}

	@Override
	public List getRuleTypeInfo() {
		//先查有效的 类型
		PopularUser user = SecurityUtils.getUser();
		QueryWrapper<SysRuleType> wrapper = new QueryWrapper<>();
		wrapper.last("limit 100");
		wrapper.eq("enabled","Y");
		List<Map<String, Object>> list = listMaps(wrapper);
		//再查有效 类型关联的 list
		List returnList = new ArrayList();
		for(Map map : list){
				Map bean = new HashMap();
				String typeName = (String)map.get("type_name");
				int  typeId =   (int)map.get("type_id");
			Map parMap = new HashMap();
			parMap.put("typeId",typeId);
			parMap.put("tenantId",user.getTenantId().intValue());
				List ruleList = sysRuleNameMapper.getRuleNameByRoleType(parMap);
			bean.put("typeName",typeName);
			bean.put("typeId",typeId);
			bean.put("ruleList",ruleList);
			returnList.add(bean);
		}
		return returnList;
	}
}
