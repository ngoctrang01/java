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
import cn.populartech.popular.mom.dto.GroupTemplateParamDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.SysRuleGroupParamService;
import cn.populartech.popular.mom.service.SysTemplateGroupParamService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
public class SysTemplateGroupParamServiceImpl extends ServiceImpl<SysTemplateGroupParamMapper, SysTemplateGroupParam> implements SysTemplateGroupParamService {


	@Autowired
	private SysTempletMapper sysTempletMapper;
	@Autowired
	private SysRuleTypeMapper sysRuleTypeMapper;


	@Override
	public boolean saveRuleParam(GroupTemplateParamDto groupRuleParamDto) {

		PopularUser user = SecurityUtils.getUser();
		long  groupId = groupRuleParamDto.getGroupId();
		List ruleList = groupRuleParamDto.getRuleList();
		List<SysTemplateGroupParam>  groupParamLsit =new ArrayList<>();
		if(null != ruleList && ruleList.size()>0){
			for(int i=0;i<ruleList.size();i++){
				Map ruleMap = (Map)ruleList.get(i);
					List idList = (List)ruleMap.get("ruleId");
					for(int k =0;k<idList.size();k++){
						SysTemplateGroupParam groupParam =new SysTemplateGroupParam();
						groupParam.setGroupId(groupId);
						long id = Long.parseLong(idList.get(k).toString());
						groupParam.setTempletId(id);
						groupParam.setEnabled("Y");
						groupParam.setTypeId(Long.parseLong((String)ruleMap.get("typeid")));
						groupParam.setCreateUserid(user.getId().intValue());
						groupParam.setTenantId(user.getTenantId().intValue());
						groupParam.setCreateTime(LocalDateTime.now());
						groupParamLsit.add(groupParam);
					}
			}
		}
		if(groupParamLsit.size()>0){
			SysTemplateGroupParam deleteRule = new SysTemplateGroupParam();
			deleteRule.setGroupId(groupRuleParamDto.getGroupId());
			QueryWrapper ruleParamQueryWrapper = Wrappers.query(deleteRule);
			baseMapper.delete(ruleParamQueryWrapper);
			for(SysTemplateGroupParam bean: groupParamLsit){
				baseMapper.insert(bean);
			}
		//	baseMapper.insertBatchSomeColumn(groupParamLsit);
		}

		return false;
	}

	@Override
	public GroupTemplateParamDto getRuleParam(long groupId) {
		PopularUser user = SecurityUtils.getUser();
		SysTemplateGroupParam queryRule = new SysTemplateGroupParam();
		queryRule.setGroupId(groupId);
		queryRule.setTenantId(user.getTenantId().intValue());
		QueryWrapper ruleParamQueryWrapper = Wrappers.query(queryRule);
		List<SysTemplateGroupParam> list = baseMapper.selectList(ruleParamQueryWrapper);

		GroupTemplateParamDto returnDto = new  GroupTemplateParamDto();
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

			SysTemplet where = new SysTemplet();
			where.setTempletType(typeId);
			where.setEnabled("Y");
			where.setTenantId(user.getTenantId().intValue());
			QueryWrapper<SysTemplet> barcodeWrapper = Wrappers.query(where);
			List<SysTemplet> ruleList = sysTempletMapper.selectList(barcodeWrapper);
			List<Map> ruleMapList = new ArrayList<>();
			for(SysTemplet rule : ruleList){
				Map bean1 = new HashMap();
				bean1.put("templetId",rule.getTempletId().toString());
				bean1.put("templetName",rule.getTempletName());
				ruleMapList.add(bean1);
			}

			if(null !=list && list.size()>0){
				List<Long> ids = new ArrayList();
				for(SysTemplateGroupParam sysRuleGroupParam:list){
					long groupTypeId = sysRuleGroupParam.getTypeId();
					if(typeId ==groupTypeId) {
						if (null != sysRuleGroupParam.getTempletId()) {
							ids.add(sysRuleGroupParam.getTempletId());
						}
					}
				}
				bean.put("ruleId", ids);
			}

			bean.put("typeName",typeName);
			bean.put("typeId",typeId);
			bean.put("ruleList",ruleMapList);
			returnList.add(bean);
		}

		returnDto.setRuleList(returnList);
		return returnDto;
	}
}
