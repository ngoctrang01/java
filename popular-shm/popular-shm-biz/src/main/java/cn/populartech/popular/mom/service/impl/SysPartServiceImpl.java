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

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.dto.SysPartDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.SequenceMapper;
import cn.populartech.popular.mom.mapper.SysPartHtMapper;
import cn.populartech.popular.mom.mapper.SysPartMapper;
import cn.populartech.popular.mom.mapper.SysRuleGroupParamMapper;
import cn.populartech.popular.mom.service.SysPartAttrService;
import cn.populartech.popular.mom.service.SysPartService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.jsoup.internal.StringUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.*;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-28 15:53:01
 */
@Service
public class SysPartServiceImpl extends ServiceImpl<SysPartMapper, SysPart> implements SysPartService {

	@Autowired
	private SysPartHtMapper htMapper;
	@Autowired
	private SequenceMapper sequenceMapper;
	@Autowired
	private SysRuleGroupParamMapper groupParamMapper;
	@Autowired
	private SysPartAttrService partAttrService;

	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean savePart(SysPartDto sysPart) {
		PopularUser user = SecurityUtils.getUser();
		sysPart.setTenantId(user.getTenantId());
		sysPart.setCreateTime(LocalDateTime.now());
		sysPart.setCreateBy(user.getName());
		sysPart.setDeptId(user.getDeptId());
		Map  queryMap = new HashMap();
		queryMap.put("part_no",sysPart.getPartNo());
		List<SysPart> list = baseMapper.selectByMap(queryMap);
		if(null != list && list.size()>0){
			return false;
		}
		save(sysPart);
		SysPartHt partHt = new SysPartHt();
		BeanUtils.copyProperties(sysPart,partHt);
		partHt.setOperation("ADD");
		htMapper.insert(partHt);


		List<Map> attrList = sysPart.getAttrList();
		if(null !=attrList && attrList.size()>0){
			for(Map attrMap : attrList){
				SysPartAttrEntity attrEntity =new SysPartAttrEntity();
				attrEntity.setPartId(sysPart.getPartId());
				attrEntity.setAttrId((int)attrMap.get("attrId"));
				attrEntity.setAttrValue((String) attrMap.get("value"));
				attrEntity.setTenantId(user.getTenantId());
				partAttrService.save(attrEntity);
			}
		}
		return true;
	}

	@Override
	public boolean updatePart(SysPartDto sysPart) {
		PopularUser user = SecurityUtils.getUser();
		sysPart.setUpdataDate(LocalDateTime.now());
		sysPart.setUpdateBy(user.getUsername());
		SysPartHt partHt = new SysPartHt();
		BeanUtils.copyProperties(sysPart,partHt);
		if(!StringUtil.isBlank(sysPart.getPartNo())){
			partHt.setOperation("UPDATE");
			htMapper.insert(partHt);
		}
		updateById(sysPart);

		List<Map> attrList = sysPart.getAttrList();
		if(null !=attrList && attrList.size()>0){
			partAttrService.deletePartAttrByPartId(sysPart.getPartId());
			for(Map attrMap : attrList){
				SysPartAttrEntity attrEntity =new SysPartAttrEntity();
				attrEntity.setPartId(sysPart.getPartId());
				attrEntity.setAttrId((int)attrMap.get("attrId"));
				attrEntity.setAttrValue((String) attrMap.get("value"));
				attrEntity.setTenantId(user.getTenantId());
				partAttrService.save(attrEntity);
			}
		}


		return true;
	}

	@Override
	public IPage<Map> getAllPartByPage(Page page, SysPartDto sysPart) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("partNo",sysPart.getPartNo());
		paramMap.put("modelId",sysPart.getModelId());
		paramMap.put("partDesc",sysPart.getPartDesc());
		paramMap.put("partType",sysPart.getPartType());
		paramMap.put("enabled",sysPart.getEnabled());
		return baseMapper.getAllPartByPage(page,paramMap,new DataScope());
	}

	@Override
	public R importPart(List<SysPartVO> excelVOList, BindingResult bindingResult) {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();
		List<SysPart> insertList = new ArrayList<>();
		//List<SysPart> partList = this.list();
		PopularUser user = SecurityUtils.getUser();
		// 执行数据插入操作 组装 UserDto
		for (SysPartVO excel : excelVOList) {

			Set<String> errorMsg = new HashSet<>();

			// 校验用户名是否存在
//			boolean exsitPartNo =false;
//					if(CollUtil.isNotEmpty(partList)){
//						for(){
//
//						}
//					}
//			if(exsitPartNo){
//				errorMsg.add(excel.getPartNo()+"已写入数据库 :"+excel.getPartDesc());
//			}

			// 数据合法情况
			if (CollUtil.isEmpty(errorMsg)) {
				SysPart part = new SysPart();
				part.setPartNo(excel.getPartNo());
				part.setPartDesc(excel.getPartDesc());
				part.setPartSpec(excel.getPartSpec());
				part.setTenantId(user.getTenantId());
				insertList.add(part);
				//insertExcelUser(excel, deptOptional, roleCollList, postCollList);
			} else {
				// 数据不合法情况
				errorMessageList.add(new ErrorMessage(excel.getLineNum(), errorMsg));
			}

		}

		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		if(CollUtil.isNotEmpty(insertList)){
			insertExcePart(insertList);
		}
		return R.ok();
	}

	@Override
	public SysPartDto getInfoById(Integer partId) {
		SysPart part = getById(partId);
		SysPartDto dto=new SysPartDto();
		BeanUtils.copyProperties(part,dto);
		List<Map> attrList =partAttrService.getPartAttrByPartId(partId);
		dto.setAttrList(attrList);
		return dto;
	}

	private void insertExcePart(List<SysPart> insertList){
		if(insertList.size()>500){
			baseMapper.insertSysParts(insertList.subList(0,500));
			insertExcePart(insertList.subList(500,insertList.size()));
		}else{
			baseMapper.insertSysParts(insertList);
		}
	}
}
