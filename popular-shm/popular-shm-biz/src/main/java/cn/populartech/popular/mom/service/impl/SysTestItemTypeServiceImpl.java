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
import cn.populartech.popular.mom.entity.SysTestItemTypeHt;
import cn.populartech.popular.mom.mapper.SysTestItemTypeHtMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysTestItemType;
import cn.populartech.popular.mom.mapper.SysTestItemTypeMapper;
import cn.populartech.popular.mom.service.SysTestItemTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 14:37:10
 */
@Service
public class SysTestItemTypeServiceImpl extends ServiceImpl<SysTestItemTypeMapper, SysTestItemType> implements SysTestItemTypeService {

	@Autowired
	private SysTestItemTypeHtMapper testItemTypeHtMapper;

	@Override
	public Map saveInfo(SysTestItemType sysTestItemType) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			sysTestItemType.setCreateTime(LocalDateTime.now());
			sysTestItemType.setTenantId(user.getTenantId().intValue());
			sysTestItemType.setCreateUserid(user.getId().intValue());
			save(sysTestItemType);

			SysTestItemTypeHt sysTestItemTypeHt = new SysTestItemTypeHt();
			BeanUtils.copyProperties(sysTestItemType,sysTestItemTypeHt);
			testItemTypeHtMapper.insert(sysTestItemTypeHt);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","保存失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","添加成功");
		return returnMap;
	}

	@Override
	public Map removeItemtypeById(Integer itemTypeId) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			SysTestItemType testItemType = getById(itemTypeId);
			SysTestItemTypeHt sysTestItemTypeHt = new SysTestItemTypeHt();
			BeanUtils.copyProperties(testItemType,sysTestItemTypeHt);

			sysTestItemTypeHt.setUpdateTime(LocalDateTime.now());
			sysTestItemTypeHt.setUpdateUserid(user.getId().intValue());
			testItemTypeHtMapper.insert(sysTestItemTypeHt);

			removeById(itemTypeId);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
	}

	@Override
	public boolean fixTypeCodeOnly(Integer tenantId, String typeCode) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, typeCode);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean updateTestItemTypeById(SysTestItemType sysTestItemType) {
		PopularUser user = SecurityUtils.getUser();
		sysTestItemType.setUpdateTime(LocalDateTime.now());
		sysTestItemType.setUpdateUserid(user.getId().intValue());

		SysTestItemTypeHt sysTestItemTypeHt = new SysTestItemTypeHt();
		BeanUtils.copyProperties(sysTestItemType,sysTestItemTypeHt);
		testItemTypeHtMapper.insert(sysTestItemTypeHt);
		updateById(sysTestItemType);
		return true;
	}
}
