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
import cn.populartech.popular.mom.dto.GwoMslDetailDto;
import cn.populartech.popular.mom.dto.SubDetailDto;
import cn.populartech.popular.mom.entity.GWoMslDetailHt;
import cn.populartech.popular.mom.mapper.GWoMslDetailHtMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.GWoMslDetail;
import cn.populartech.popular.mom.mapper.GWoMslDetailMapper;
import cn.populartech.popular.mom.service.GWoMslDetailService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 料站表表身
 *
 * @author pigx code generator
 * @date 2023-02-03 15:46:47
 */
@Service
public class GWoMslDetailServiceImpl extends ServiceImpl<GWoMslDetailMapper, GWoMslDetail> implements GWoMslDetailService {

	@Autowired
	private GWoMslDetailHtMapper detailHtMapper;

	@Override
	public Page getGWoMslDetailPage(Page page, GWoMslDetail gWoMslDetail) {
		Map paramMap = new HashMap();
		paramMap.put("woSequence",gWoMslDetail.getWoSequence());
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("tenantId",user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List detailList = baseMapper.getMslDetailByWoSequences(paramMap);
		int total = baseMapper.getMslDetailByCount(paramMap);
		page.setRecords(detailList);
		page.setTotal(total);

		return page;
	}

	@Override
	public boolean updateInfo(GWoMslDetail gWoMslDetail) {
		PopularUser user = SecurityUtils.getUser();
		gWoMslDetail.setUpdateTime(LocalDateTime.now());
		gWoMslDetail.setUpdateUserid(user.getId().intValue());
		GWoMslDetailHt detailHt = new GWoMslDetailHt();
		BeanUtils.copyProperties(gWoMslDetail,detailHt);
		detailHtMapper.insert(detailHt);

		baseMapper.updateInfo(gWoMslDetail);
		return true;
	}

	@Override
	public boolean saveInfo(GWoMslDetail gWoMslDetail) {
		PopularUser user = SecurityUtils.getUser();
		gWoMslDetail.setTenantId(user.getTenantId().intValue());
		gWoMslDetail.setCreateTime(LocalDateTime.now());
		gWoMslDetail.setCreateUserid(user.getId().intValue());
		save(gWoMslDetail);
		GWoMslDetailHt detailHt = new GWoMslDetailHt();
		BeanUtils.copyProperties(gWoMslDetail,detailHt);
		detailHtMapper.insert(detailHt);
		return true;
	}

	@Override
	public boolean deleteObjByState(GwoMslDetailDto gWoMslDetail) {
		String state = gWoMslDetail.getState();
		if("0".equals(state)){
			baseMapper.deleteObjByState(gWoMslDetail);
		}else{
			baseMapper.deleteSubByState(gWoMslDetail);
		}
		return true;
	}

	@Override
	public boolean saveSubDetail(SubDetailDto subDetailDto) {
		baseMapper.saveSubDetail(subDetailDto);
		return false;
	}
}
