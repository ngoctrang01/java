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
import cn.populartech.popular.mom.VO.SysCustmoerVo;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.entity.SysCustomerHt;
import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.mapper.SysCustomerHtMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysCustomer;
import cn.populartech.popular.mom.mapper.SysCustomerMapper;
import cn.populartech.popular.mom.service.SysCustomerService;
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
 * @date 2023-01-11 15:18:29
 */
@Service
public class SysCustomerServiceImpl extends ServiceImpl<SysCustomerMapper, SysCustomer> implements SysCustomerService {
	@Autowired
	private SysCustomerHtMapper sysCustomerHtMapper;
	@Override
	public boolean saveCustomer(SysCustomer sysCustomer) {
		PopularUser user = SecurityUtils.getUser();
		sysCustomer.setTenantId(user.getTenantId());
		sysCustomer.setCreateTime(LocalDateTime.now());
		sysCustomer.setCreateBy(user.getUsername());
		sysCustomer.setDeptId(user.getDeptId());
		save(sysCustomer);
		SysCustomerHt sysCustomerHt = new SysCustomerHt();
		BeanUtils.copyProperties(sysCustomer,sysCustomerHt);
		sysCustomerHtMapper.insert(sysCustomerHt);
		return true;
	}

	@Override
	public boolean updateCustomer(SysCustomer sysCustomer) {
		PopularUser user = SecurityUtils.getUser();
		sysCustomer.setUpdateTime(LocalDateTime.now());
		sysCustomer.setUpdateBy(user.getUsername());
		SysCustomerHt customerHt = new SysCustomerHt();
		BeanUtils.copyProperties(sysCustomer,customerHt);
		sysCustomerHtMapper.insert(customerHt);
		updateById(sysCustomer);
		return true;
	}

	@Override
	public R getSysCustomerPage(Page page, SysCustomer sysCustomer) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId());
		paramMap.put("customerName",sysCustomer.getCustomerName());
		paramMap.put("customerCode",sysCustomer.getCustomerCode());
		paramMap.put("enabled",sysCustomer.getEnabled());
		return R.ok(baseMapper.getSysCustomerPage(page,paramMap,new DataScope()));
	}

	@Override
	public R importCustomer(List<SysCustmoerVo> excelVOList, BindingResult bindingResult) {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();
		List<SysCustomer> insertList = new ArrayList<>();
		//List<SysCustomer> customerList = this.list();
		PopularUser user = SecurityUtils.getUser();
		// 执行数据插入操作 组装 UserDto
		for (SysCustmoerVo excel : excelVOList) {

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
				SysCustomer customer = new SysCustomer();
				customer.setTenantId(user.getTenantId());
				customer.setCustomerCode(excel.getCustomerCode());
				customer.setCustomerName(excel.getCustomerName());
				insertList.add(customer);
			} else {
				// 数据不合法情况
				errorMessageList.add(new ErrorMessage(excel.getLineNum(), errorMsg));
			}

		}

		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		if(CollUtil.isNotEmpty(insertList)){
			insertExceCustomer(insertList);
		}
		return R.ok();
	}

	private void insertExceCustomer(List<SysCustomer> insertList) {
		if(insertList.size()>500){
			baseMapper.insertSysCustmoers(insertList.subList(0,500));
			insertExceCustomer(insertList.subList(500,insertList.size()));
		}else{
			baseMapper.insertSysCustmoers(insertList);
		}
	}
}
