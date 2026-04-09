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
import cn.populartech.popular.mom.entity.SysSolderPartHt;
import cn.populartech.popular.mom.mapper.SysSolderPartHtMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysSolderPart;
import cn.populartech.popular.mom.mapper.SysSolderPartMapper;
import cn.populartech.popular.mom.service.SysSolderPartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-10 10:05:32
 */
@Service
public class SysSolderPartServiceImpl extends ServiceImpl<SysSolderPartMapper, SysSolderPart> implements SysSolderPartService {

	@Autowired
	private SysSolderPartHtMapper sysSolderPartHtMapper;
	@Override
	public boolean saveInfo(SysSolderPart sysSolderPart) {
		PopularUser user = SecurityUtils.getUser();
		sysSolderPart.setTenantId(user.getTenantId().intValue());
		sysSolderPart.setCreateUserid(user.getId().intValue());
		sysSolderPart.setCreateTime(LocalDateTime.now());

		save(sysSolderPart);
		//保存到历史表
		SysSolderPartHt sysSolderPartHt = new SysSolderPartHt();
		BeanUtils.copyProperties(sysSolderPart,sysSolderPartHt);
		sysSolderPartHtMapper.insert(sysSolderPartHt);
		return true;
	}

	@Override
	public boolean updateInfo(SysSolderPart sysSolderPart) {
		PopularUser user = SecurityUtils.getUser();
		//SysStage stage =getById(sysStage.getStageId());
		sysSolderPart.setUpdateTime(LocalDateTime.now());
		sysSolderPart.setUpdateUserid(user.getId().intValue());
		SysSolderPartHt sysSolderPartHt = new SysSolderPartHt();
		BeanUtils.copyProperties(sysSolderPart,sysSolderPartHt);
		sysSolderPartHtMapper.insert(sysSolderPartHt);
		updateById(sysSolderPart);
		return true;
	}
}
