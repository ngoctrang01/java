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
import cn.populartech.popular.mom.dto.GwoMslDetailDto;
import cn.populartech.popular.mom.entity.GWoBase;
import cn.populartech.popular.mom.entity.GWoMslDetail;
import cn.populartech.popular.mom.entity.GWoMslHt;

import cn.populartech.popular.mom.mapper.GWoMslDetailMapper;
import cn.populartech.popular.mom.mapper.GWoMslHtMapper;
import cn.populartech.popular.mom.util.ExcelUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.GWoMsl;
import cn.populartech.popular.mom.mapper.GWoMslMapper;
import cn.populartech.popular.mom.service.GWoMslService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 料站表表头
 *
 * @author pigx code generator
 * @date 2023-02-03 15:45:26
 */
@Service
public class GWoMslServiceImpl extends ServiceImpl<GWoMslMapper, GWoMsl> implements GWoMslService {
	@Autowired
	private GWoMslHtMapper gWoMslHtMapper;
	@Autowired
	private GWoMslDetailMapper detailMapper;
	@Override
	public R saveInfo(GWoMsl gWoMsl) {
		if(StringUtils.isEmpty(gWoMsl.getWorkOrder())){
			return R.failed("工单号不能为空！");
		}
		if(StringUtils.isEmpty(gWoMsl.getWoSequence())){
			return R.failed("料站表编码不能为空！");
		}
		GWoMsl queryModel = new GWoMsl();
		queryModel.setWoSequence(gWoMsl.getWoSequence());
		QueryWrapper<GWoMsl> nameWrapper = Wrappers.query(queryModel);
		List<GWoMsl> list = baseMapper.selectList(nameWrapper);
		if(null != list && list.size()>0){
			return R.failed("工单号重复，请修改！");
		}
		PopularUser user = SecurityUtils.getUser();
		gWoMsl.setTenantId(user.getTenantId().intValue());
		gWoMsl.setCreateTime(LocalDateTime.now());
		gWoMsl.setCreateUserid(user.getId().intValue());
		save(gWoMsl);
		GWoMslHt gWoMslHt = new GWoMslHt();
		BeanUtils.copyProperties(gWoMsl,gWoMslHt);
		gWoMslHtMapper.insert(gWoMslHt);
		return R.ok();
	}

	@Override
	public boolean updateInfo(GWoMsl gWoMsl) {
		PopularUser user = SecurityUtils.getUser();
		gWoMsl.setUpdateTime(LocalDateTime.now());
		gWoMsl.setUpdateUserid(user.getId().intValue());
		GWoMslHt gWoMslHt = new GWoMslHt();
		BeanUtils.copyProperties(gWoMsl,gWoMslHt);
		gWoMslHtMapper.insert(gWoMslHt);
		updateById(gWoMsl);
		return true;
	}

	@Override
	public Page getGWoMslPage(Page page, GWoMsl gWoMsl) {
		Map paramMap = new HashMap();
		paramMap.put("workOrder",gWoMsl.getWorkOrder());
		paramMap.put("machineId",gWoMsl.getMachineId());
		paramMap.put("pdlineId",gWoMsl.getPdlineId());
		paramMap.put("status",gWoMsl.getStatus());
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("tenantId",user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List infoList = baseMapper.getGWoMslPage(paramMap);
		int count = baseMapper.getGWoMslPageCount(paramMap);
		page.setRecords(infoList);
		page.setTotal(count);
		return page;
	}

	@Override
	public int dealExcel(InputStream inputstream) throws Exception {
		List<Map<String, Object>> list = ExcelUtil.readExcelByInputStream(inputstream);
		if (null != list && list.size() > 0) {
			List<GWoMslDetail> insList = new ArrayList<>();
			PopularUser user = SecurityUtils.getUser();
			for (Map map : list) {
				if (org.springframework.util.StringUtils.isEmpty(map.get("0"))) {
					continue;
				}
				GWoMslDetail info = new GWoMslDetail();
				info.setWoSequence(String.valueOf(map.get("0")) );
				info.setStationNo(String.valueOf(map.get("1")) );
				String partNo = String.valueOf(map.get("2"));
				Map paramMap = new HashMap();
				paramMap.put("partNo",partNo);
				paramMap.put("tenantId",user.getTenantId().intValue());
				List<Map> partList = detailMapper.getPartIdByPartNo(paramMap);
				if(null ==partList || partList.size()<=0){
					continue;
				}
				info.setItemPartId((int)partList.get(0).get("part_id"));

				info.setItemCount(Integer.valueOf((String)map.get("3")));
				info.setLocation(String.valueOf(map.get("4")) );
				info.setFeederType(String.valueOf(map.get("5")) );
				info.setCreateTime(LocalDateTime.now());
				info.setTenantId(user.getTenantId().intValue());
				insList.add(info);
			}
			if (insList.size() > 0){
				for(GWoMslDetail bean :insList){
					detailMapper.insert(bean);
				}
			}
		}
		return 0;
	}
}
