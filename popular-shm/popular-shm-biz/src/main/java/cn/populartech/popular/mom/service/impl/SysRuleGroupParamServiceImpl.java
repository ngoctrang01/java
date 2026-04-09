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
import cn.populartech.popular.mom.dto.GroupRuleParamDto;
import cn.populartech.popular.mom.entity.SequenceEntity;
import cn.populartech.popular.mom.entity.SysRuleType;
import cn.populartech.popular.mom.mapper.SequenceMapper;
import cn.populartech.popular.mom.mapper.SysRuleNameMapper;
import cn.populartech.popular.mom.mapper.SysRuleTypeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysRuleGroupParam;
import cn.populartech.popular.mom.mapper.SysRuleGroupParamMapper;
import cn.populartech.popular.mom.service.SysRuleGroupParamService;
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
 * @date 2023-03-22 14:49:05
 */
@Service
public class SysRuleGroupParamServiceImpl extends ServiceImpl<SysRuleGroupParamMapper, SysRuleGroupParam> implements SysRuleGroupParamService {


	@Autowired
	private SysRuleNameMapper sysRuleNameMapper;
	@Autowired
	private SysRuleTypeMapper sysRuleTypeMapper;
	@Autowired
	private SequenceMapper sequenceMapper;


	@Override
	public boolean saveRuleParam(GroupRuleParamDto groupRuleParamDto) {

		PopularUser user = SecurityUtils.getUser();
		long  groupId = groupRuleParamDto.getGroupId();
		List ruleList = groupRuleParamDto.getRuleList();
		List<SysRuleGroupParam>  groupParamLsit =new ArrayList<>();
		if(null != ruleList && ruleList.size()>0){
			for(int i=0;i<ruleList.size();i++){
				Map ruleMap = (Map)ruleList.get(i);
					SysRuleGroupParam groupParam =new SysRuleGroupParam();
					groupParam.setGroupId(groupId);
				if(null !=ruleMap.get("ruleId") && ""!=ruleMap.get("ruleId")){
					groupParam.setRuleId(Integer.parseInt((String)ruleMap.get("ruleId")));
				}
					groupParam.setEnabled("Y");
					groupParam.setTypeId(Long.parseLong((String)ruleMap.get("typeid")));
					groupParam.setCreateUserid(user.getId());
					groupParam.setTenantId(user.getTenantId());
					groupParam.setCreateTime(LocalDateTime.now());
					groupParamLsit.add(groupParam);
			}
		}
		if(groupParamLsit.size()>0){
			SysRuleGroupParam deleteRule = new SysRuleGroupParam();
			deleteRule.setGroupId(groupRuleParamDto.getGroupId());
			QueryWrapper ruleParamQueryWrapper = Wrappers.query(deleteRule);
			baseMapper.delete(ruleParamQueryWrapper);
			for(SysRuleGroupParam bean: groupParamLsit){
				baseMapper.insert(bean);
			}
		//	baseMapper.insertBatchSomeColumn(groupParamLsit);
		}

		return false;
	}

	@Override
	public GroupRuleParamDto getRuleParam(long groupId) {
		SysRuleGroupParam queryRule = new SysRuleGroupParam();
		PopularUser user = SecurityUtils.getUser();
		queryRule.setTenantId(user.getTenantId());
		queryRule.setGroupId(groupId);
		QueryWrapper ruleParamQueryWrapper = Wrappers.query(queryRule);
		List<SysRuleGroupParam> list = baseMapper.selectList(ruleParamQueryWrapper);

		GroupRuleParamDto returnDto = new  GroupRuleParamDto();
		returnDto.setGroupId(groupId);
		QueryWrapper<SysRuleType> wrapper = new QueryWrapper<>();
		//wrapper.last("limit 100");
		wrapper.eq("enabled","Y");
		wrapper.eq("tenant_id",user.getTenantId());
		List<SysRuleType> typelist = sysRuleTypeMapper.selectList(wrapper);
		//再查有效 类型关联的 list
		List returnList = new ArrayList();
		for(SysRuleType ruleType : typelist){
			Map bean = new HashMap();
			String typeName = ruleType.getTypeName();
			long  typeId =   ruleType.getTypeId();
			Map parMap = new HashMap();
			parMap.put("typeId",typeId);
			parMap.put("tenantId",user.getTenantId());
			List ruleList = sysRuleNameMapper.getRuleNameByRoleType(parMap);
			if(null !=list && list.size()>0){
				for(SysRuleGroupParam sysRuleGroupParam:list){
					long groupTypeId = sysRuleGroupParam.getTypeId();
						if(typeId ==groupTypeId){
							if(null != sysRuleGroupParam.getRuleId()){
								bean.put("ruleId",sysRuleGroupParam.getRuleId());
								List<Map> ruleNameList = sysRuleNameMapper.getRuleNameCodeByRuleId(sysRuleGroupParam.getRuleId());
								if(null !=ruleNameList && ruleNameList.size()>0){
									bean.put("code",(String)((Map)ruleNameList.get(0)).get("PARAME_VALUE"));
								}
							}

						}
				}
			}

			bean.put("typeName",typeName);
			bean.put("typeId",typeId);
			bean.put("ruleList",ruleList);
			returnList.add(bean);
		}

		returnDto.setRuleList(returnList);
		return returnDto;
	}
}
