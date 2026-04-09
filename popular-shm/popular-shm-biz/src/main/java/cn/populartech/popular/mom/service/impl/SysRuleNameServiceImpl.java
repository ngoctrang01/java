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
import cn.populartech.popular.mom.dto.RuleParamDto;
import cn.populartech.popular.mom.entity.SequenceEntity;
import cn.populartech.popular.mom.entity.SysRuleNameHt;
import cn.populartech.popular.mom.entity.SysRuleParam;
import cn.populartech.popular.mom.mapper.SequenceMapper;
import cn.populartech.popular.mom.mapper.SysRuleNameHtMapper;
import cn.populartech.popular.mom.mapper.SysRuleParamMapper;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysRuleName;
import cn.populartech.popular.mom.mapper.SysRuleNameMapper;
import cn.populartech.popular.mom.service.SysRuleNameService;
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
 * @date 2023-03-16 10:30:09
 */
@Service
public class SysRuleNameServiceImpl extends ServiceImpl<SysRuleNameMapper, SysRuleName> implements SysRuleNameService {

	@Autowired
	private SysRuleNameHtMapper ruleNameHtMapper;
	@Autowired
	private SysRuleParamMapper sysRuleParamMapper;
	@Autowired
	private SequenceMapper sequenceMapper;
	@Override
	public boolean saveInfo(SysRuleName sysRuleName) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleName.setTenantId(user.getTenantId());
		sysRuleName.setCreateTime(LocalDateTime.now());
		sysRuleName.setCreateBy(user.getUsername());
		save(sysRuleName);
		SysRuleNameHt ruleNameHt = new SysRuleNameHt();
		BeanUtils.copyProperties(sysRuleName,ruleNameHt);
		ruleNameHtMapper.insert(ruleNameHt);
		SequenceEntity seqEntity = new SequenceEntity();
		seqEntity.setName("seq_"+sysRuleName.getRuleId());
		seqEntity.setIncrementVal(1);
		seqEntity.setCurrentValue(0L);
		seqEntity.setRuleId(sysRuleName.getRuleId());
		sequenceMapper.insert(seqEntity);
		return true;
	}

	@Override
	public boolean updateInfo(SysRuleName sysRuleName) {
		PopularUser user = SecurityUtils.getUser();
		sysRuleName.setUpdateTime(LocalDateTime.now());
		sysRuleName.setUpdateBy(user.getUsername());
		SysRuleNameHt sysRuleNameHt = new SysRuleNameHt();
		BeanUtils.copyProperties(sysRuleName,sysRuleNameHt);
		ruleNameHtMapper.insert(sysRuleNameHt);
		updateById(sysRuleName);
		SequenceEntity where = new SequenceEntity();
		where.setRuleId(sysRuleName.getRuleId());
		QueryWrapper<SequenceEntity> sequenceQueryWrapper = Wrappers.query(where);
		List<SequenceEntity> ruleList = sequenceMapper.selectList(sequenceQueryWrapper);
		if(null ==ruleList||ruleList.size()==0){
			SequenceEntity seqEntity = new SequenceEntity();
			seqEntity.setName("seq_"+sysRuleName.getRuleId());
			seqEntity.setIncrementVal(1);
			seqEntity.setCurrentValue(0L);
			seqEntity.setRuleId(sysRuleName.getRuleId());
			sequenceMapper.insert(seqEntity);
		}
		return true;
	}

	@Override
	public boolean savaRuleParam(RuleParamDto ruleParamDto) {
		List<SysRuleParam>  ruleParamList =new ArrayList<>() ;
		PopularUser user = SecurityUtils.getUser();

		if(!StringUtil.isEmpty(ruleParamDto.getComposition())){
			String composition = ruleParamDto.getComposition();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Barcoded Code");
			sysRuleParam.setParameItem("Code");
			sysRuleParam.setParameValue(composition);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getCodeText())){
			String codeText = ruleParamDto.getCodeText();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Barcoded Code");
			sysRuleParam.setParameItem("CodeText");
			sysRuleParam.setParameValue(codeText);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getProductNumber())){
			String productNumBer =  ruleParamDto.getProductNumber();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Barcoded Default");
			sysRuleParam.setParameValue(productNumBer);
			sysRuleParam.setParameItem("Default");
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}
		if(!StringUtil.isEmpty(ruleParamDto.getMonthCode())){
			String monthCode =  ruleParamDto.getMonthCode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Month User Define");
			sysRuleParam.setParameItem("Month");
			sysRuleParam.setParameValue(monthCode);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}



		if(!StringUtil.isEmpty(ruleParamDto.getDayCode())){
			String dayCode =  ruleParamDto.getDayCode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Day User Define");
			sysRuleParam.setParameValue(dayCode);
			sysRuleParam.setParameItem("Day");
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getWeekCode())){
			String weekCode =  ruleParamDto.getMonthCode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Week User Define");
			sysRuleParam.setParameItem("Week");
			sysRuleParam.setParameValue(weekCode);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getWeekDayCode())){
			String weekDayCode =  ruleParamDto.getMonthCode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Day of Week User Define");
			sysRuleParam.setParameItem("Week");
			sysRuleParam.setParameValue(weekDayCode);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getBarcodedCode())){
			String barcodeCode =  ruleParamDto.getBarcodedCode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Barcoded Code");
			sysRuleParam.setParameItem("Code Type");
			sysRuleParam.setParameValue(barcodeCode);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getSequenceMode())){
			String barcodeCode =  ruleParamDto.getSequenceMode();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Sequenece Mode");
			sysRuleParam.setParameValue(barcodeCode);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}

		if(!StringUtil.isEmpty(ruleParamDto.getDayType()) ){
			String dayType =  ruleParamDto.getDayType();
			SysRuleParam sysRuleParam = new  SysRuleParam();
			sysRuleParam.setParameName("Reset Sequence");

			if(ruleParamDto.isChecked()){
				sysRuleParam.setParameItem("1");
			}else{
				sysRuleParam.setParameItem("0");
			}
			sysRuleParam.setParameValue(dayType);
			sysRuleParam.setRuleId(ruleParamDto.getRuleId());
			sysRuleParam.setCreateTime(LocalDateTime.now());
			sysRuleParam.setCreateUserid(user.getId().intValue());
			ruleParamList.add(sysRuleParam);
		}
		List sequenceList =   ruleParamDto.getSequenceList();
		if(null != sequenceList && sequenceList.size()>0){
			for(int i =0 ;i<sequenceList.size();i++){
				Map bean =(Map) sequenceList.get(i);
				String code =  (String)bean.get("code");
				String sequenceNum =  (String)bean.get("sequenceNum");
				SysRuleParam sysRuleParam = new  SysRuleParam();
				sysRuleParam.setParameName("Barcoded User Define");
				sysRuleParam.setParameValue(sequenceNum);
				sysRuleParam.setParameItem(code);
				sysRuleParam.setRuleId(ruleParamDto.getRuleId());
				sysRuleParam.setCreateTime(LocalDateTime.now());
				sysRuleParam.setCreateUserid(user.getId().intValue());
				ruleParamList.add(sysRuleParam);
			}

		}
		if(ruleParamList.size()>0){
			SysRuleParam deleteRule = new SysRuleParam();
			deleteRule.setRuleId(ruleParamDto.getRuleId());
			QueryWrapper ruleParamQueryWrapper = Wrappers.query(deleteRule);
			sysRuleParamMapper.delete(ruleParamQueryWrapper);
			for(SysRuleParam sysRuleParam :ruleParamList){
				sysRuleParamMapper.insert(sysRuleParam);
			}
			//sysRuleParamMapper.insertBatchSomeColumn(ruleParamList);
		}

		return true;
	}

	@Override
	public List getFieldName(Object fieldName) {
		return baseMapper.getFieldName(String.valueOf(fieldName));
	}

	@Override
	public List getFunctionFix(String fieldName) {
		return baseMapper.getFunctionFix(fieldName);
	}

	@Override
	public Map getRules(int roleId) {
		SysRuleParam queryRule = new SysRuleParam();
		queryRule.setRuleId(roleId);
		QueryWrapper ruleParamQueryWrapper = Wrappers.query(queryRule);
		List<SysRuleParam> ruleParamList =sysRuleParamMapper.selectList(ruleParamQueryWrapper);
		Map returnMap = new HashMap();

		List defineList = new ArrayList();
		if(null !=ruleParamList && ruleParamList.size()>0){
			returnMap.put("ruleId",ruleParamList.get(0).getRuleId());
			for(SysRuleParam sysRuleParam: ruleParamList ){
					if("Barcoded Code".equals(sysRuleParam.getParameName()) && "Code".equals(sysRuleParam.getParameItem())){
					returnMap.put("composition",sysRuleParam.getParameValue());
					}

					if("Barcoded Code".equals(sysRuleParam.getParameName()) && "CodeText".equals(sysRuleParam.getParameItem())){
					returnMap.put("codeText",sysRuleParam.getParameValue());
					}

				if("Barcoded Default".equals(sysRuleParam.getParameName()) && "Default".equals(sysRuleParam.getParameItem()) ){
						returnMap.put("productNumber",sysRuleParam.getParameValue());
					}
				if("Month User Define".equals(sysRuleParam.getParameName()) && "Month".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("monthCode",sysRuleParam.getParameValue());
				}

				if("Day User Define".equals(sysRuleParam.getParameName()) && "Day".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("dayCode",sysRuleParam.getParameValue());
				}

				if("Week User Define".equals(sysRuleParam.getParameName()) && "Week".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("weekCode",sysRuleParam.getParameValue());
				}

				if("Day User Define".equals(sysRuleParam.getParameName()) && "Day".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("dayCode",sysRuleParam.getParameValue());
				}

				if("Day of Week User Define".equals(sysRuleParam.getParameName()) && "Week".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("weekDayCode",sysRuleParam.getParameValue());
				}

				if("Barcoded Code".equals(sysRuleParam.getParameName()) && "Code Type".equals(sysRuleParam.getParameItem()) ){
					returnMap.put("barcodedCode",sysRuleParam.getParameValue());
				}

				if("Sequenece Mode".equals(sysRuleParam.getParameName())  ){
					returnMap.put("sequenceMode",sysRuleParam.getParameValue());
				}

				if("Reset Sequence".equals(sysRuleParam.getParameName())  ){
					String checked = sysRuleParam.getParameItem();
					if("1".equals(checked)){
						returnMap.put("checked",true);
					}else{
						returnMap.put("checked",false);
					}

					returnMap.put("dayType",sysRuleParam.getParameValue());
				}

				if("Barcoded User Define".equals(sysRuleParam.getParameName())){
					Map map = new HashMap();
					map.put("code",sysRuleParam.getParameItem());
					map.put("sequenceNum",sysRuleParam.getParameValue());
					defineList.add(map);
				}
			}
		}
		returnMap.put("sequenceList",defineList);
		return returnMap;
	}

	@Override
	public String getRuleNameCodeByRuleId(int ruleId) {
		List<Map> ruleNameList = baseMapper.getRuleNameCodeByRuleId(ruleId);
		if(null !=ruleNameList && ruleNameList.size()>0){
			String code = (String)((Map)ruleNameList.get(0)).get("PARAME_VALUE");
			return code ;
		}
		return null;
	}

	@Override
	public IPage getSysRuleNamePage(Page page, SysRuleName sysRuleName) {
		Map paramMap = new HashMap();
		paramMap.put("enabled",sysRuleName.getEnabled());
		paramMap.put("ruleName",sysRuleName.getRuleName());
		paramMap.put("ruleType",sysRuleName.getRuleType());
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("tenantId",user.getTenantId());
		IPage<Map> ipage = baseMapper.getSysRuleNamePage(page,paramMap);
		return ipage;
	}
}
