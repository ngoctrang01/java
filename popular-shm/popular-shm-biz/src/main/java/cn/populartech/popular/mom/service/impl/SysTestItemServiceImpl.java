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

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysTestItem;
import cn.populartech.popular.mom.mapper.SysTestItemMapper;
import cn.populartech.popular.mom.service.SysTestItemService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 14:36:58
 */
@Service
public class SysTestItemServiceImpl extends ServiceImpl<SysTestItemMapper, SysTestItem> implements SysTestItemService {

	@Override
	public boolean saveInfo(SysTestItem sysTestItem) {
		sysTestItem.setCreateTime(LocalDateTime.now());
		return save(sysTestItem);
	}

	@Override
	public boolean fixTypeCodeOnly(Integer tenantId, Integer itemTypeId, String code) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, itemTypeId, code);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}
}
