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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysMachineHtEntity;
import cn.populartech.popular.mom.mapper.SysMachineHtMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysMachineEntity;
import cn.populartech.popular.mom.mapper.SysMachineMapper;
import cn.populartech.popular.mom.service.SysMachineService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author jiangchao
 * @date 2023-05-18 15:49:29
 */
@Service
public class SysMachineServiceImpl extends ServiceImpl<SysMachineMapper, SysMachineEntity> implements SysMachineService {

	@Autowired
	private SysMachineHtMapper machineHtMapper;
	@Override
	public boolean saveInfo(SysMachineEntity sysMachine) {
		PopularUser user = SecurityUtils.getUser();
		sysMachine.setTenantId(user.getTenantId().intValue());
		sysMachine.setCreateUserid(user.getId().intValue());
		sysMachine.setCreateTime(LocalDateTime.now());
		save(sysMachine);
		SysMachineHtEntity machineHtEntity =new SysMachineHtEntity();
		BeanUtils.copyProperties(sysMachine,machineHtEntity);
		machineHtMapper.insert(machineHtEntity);
		return true;
	}

	@Override
	public boolean updateInfo(SysMachineEntity sysMachine) {
		PopularUser user = SecurityUtils.getUser();
		sysMachine.setUpdateUserid(user.getId().intValue());
		sysMachine.setUpdateTime(LocalDateTime.now());
		SysMachineHtEntity machineHtEntity =new SysMachineHtEntity();
		BeanUtils.copyProperties(sysMachine,machineHtEntity);
		machineHtMapper.insert(machineHtEntity);
		updateById(sysMachine);

		return true;
	}

	@Override
	public R getsysMachinePage(Page page, SysMachineEntity sysMachine) {
		PopularUser user = SecurityUtils.getUser();
		sysMachine.setTenantId(user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("machineCode",sysMachine.getMachineCode());
		return R.ok(baseMapper.getsysMachinePage(page,paramMap));
	}
}