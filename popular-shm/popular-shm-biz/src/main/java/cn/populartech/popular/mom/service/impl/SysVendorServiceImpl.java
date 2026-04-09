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
import cn.populartech.popular.mom.VO.SysVendorVo;
import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.entity.SysVendorHt;
import cn.populartech.popular.mom.mapper.SysVendorHtMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysVendor;
import cn.populartech.popular.mom.mapper.SysVendorMapper;
import cn.populartech.popular.mom.service.SysVendorService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.*;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-11 16:05:42
 */
@Service
public class SysVendorServiceImpl extends ServiceImpl<SysVendorMapper, SysVendor> implements SysVendorService {
	@Autowired
	private SysVendorHtMapper vendorHtMapper;
	@Override
	public boolean saveVendor(SysVendor sysVendor) {
		PopularUser user = SecurityUtils.getUser();
		sysVendor.setTenantId(user.getTenantId().intValue());
		sysVendor.setCreateTime(LocalDateTime.now());
		sysVendor.setCreateBy(user.getId().intValue());
		sysVendor.setDeptId(user.getDeptId());
		save(sysVendor);
		SysVendorHt vendorHt = new SysVendorHt();
		BeanUtils.copyProperties(sysVendor,vendorHt);
		vendorHtMapper.insert(vendorHt);
		return true;
	}

	@Override
	public boolean updateVendor(SysVendor sysVendor) {
		PopularUser user = SecurityUtils.getUser();
		sysVendor.setUpdateTime(LocalDateTime.now());
		sysVendor.setUpdateUserid(user.getId().intValue());
		SysVendorHt vendorHt = new SysVendorHt();
		BeanUtils.copyProperties(sysVendor,vendorHt);
		vendorHtMapper.insert(vendorHt);
		updateById(sysVendor);
		return true;
	}

	@Override
	public R getSysVendorPage(Page page, SysVendor sysVendor) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("vendorCode",sysVendor.getVendorCode());
		paramMap.put("vendorName",sysVendor.getVendorName());
		paramMap.put("enabled",sysVendor.getEnabled());
		return R.ok(baseMapper.getSysVendorPage(page,paramMap,new DataScope()));
	}

	@Override
	public R importVendor(List<SysVendorVo> excelVOList, BindingResult bindingResult) {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();
		List<SysVendor> insertList = new ArrayList<>();
		//List<SysPart> partList = this.list();
		PopularUser user = SecurityUtils.getUser();
		// 执行数据插入操作 组装 UserDto
		for (SysVendorVo excel : excelVOList) {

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
				SysVendor vendor = new SysVendor();
				vendor.setVendorCode(excel.getVendorCode());
				vendor.setVendorName(excel.getVendorName());
				vendor.setTenantId(user.getTenantId().intValue());
				insertList.add(vendor);
			} else {
				// 数据不合法情况
				errorMessageList.add(new ErrorMessage(excel.getLineNum(), errorMsg));
			}

		}

		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		if(CollUtil.isNotEmpty(insertList)){
			insertExceVendor(insertList);
		}
		return R.ok();
	}

	private void insertExceVendor(List<SysVendor> insertList){
		if(insertList.size()>500){
			baseMapper.insertSysVendirs(insertList.subList(0,500));
			insertExceVendor(insertList.subList(500,insertList.size()));
		}else{
			baseMapper.insertSysVendirs(insertList);
		}

	}
}
