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
import cn.populartech.popular.mom.entity.SysMachineTypeHtEntity;
import cn.populartech.popular.mom.mapper.SysMachineTypeHtMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysMachineTypeEntity;
import cn.populartech.popular.mom.mapper.SysMachineTypeMapper;
import cn.populartech.popular.mom.service.SysMachineTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * ${tableComment}
 *
 * @author jiangchao
 * @date 2023-05-18 14:30:02
 */
@Service
public class SysMachineTypeServiceImpl extends ServiceImpl<SysMachineTypeMapper, SysMachineTypeEntity> implements SysMachineTypeService {
	@Autowired
	private SysMachineTypeHtMapper sysMachineTypeHtMapper;

	@Override
	public boolean saveInfo(SysMachineTypeEntity typeEntity) {
		PopularUser user = SecurityUtils.getUser();
		typeEntity.setTenantId(user.getTenantId().intValue());
		typeEntity.setCreateUserid(user.getId().intValue());
		typeEntity.setCreateTime(LocalDateTime.now());
		SysMachineTypeHtEntity typeHtEntity =new SysMachineTypeHtEntity();
		save(typeEntity);
		BeanUtils.copyProperties(typeEntity,typeHtEntity);
		sysMachineTypeHtMapper.insert(typeHtEntity);
		return true;
	}

	@Override
	public boolean updateInfo(SysMachineTypeEntity typeEntity) {
		PopularUser user = SecurityUtils.getUser();
		typeEntity.setUpdateUserid(user.getId().intValue());
		typeEntity.setUpdateTime(LocalDateTime.now());
		SysMachineTypeHtEntity typeHtEntity =new SysMachineTypeHtEntity();
		BeanUtils.copyProperties(typeEntity,typeHtEntity);
		sysMachineTypeHtMapper.insert(typeHtEntity);
		updateById(typeEntity);
		return true;
	}
}