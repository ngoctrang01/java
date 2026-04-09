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
import cn.populartech.popular.mom.entity.SysBom;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysBomInfo;
import cn.populartech.popular.mom.mapper.SysBomInfoMapper;
import cn.populartech.popular.mom.service.SysBomInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-07 17:51:33
 */
@Service
public class SysBomInfoServiceImpl extends ServiceImpl<SysBomInfoMapper, SysBomInfo> implements SysBomInfoService {

	@Override
	public Map getSysBomInfoPage(Page page, SysBomInfo sysBomInfo) {
		Map paramMap = new HashMap();
		paramMap.put("bomId",sysBomInfo.getBomId());
		long size = page.getSize();
		long  current =page.getCurrent();
		long start = (current-1)*size;
		long end  =size*current;
		paramMap.put("start",start);
		paramMap.put("end",end);

		List<Map> infoList = baseMapper.getSysBomInfoByPage(paramMap);

		if(null != infoList && infoList.size()>0){
			for(int i = 0;i<infoList.size();i++){
				Map info = (Map)infoList.get(i);
				long num = (long)info.get("num");
				info.put("isParent", true);
				if(num>1){
					info.put("hasChildren",true);
				}else{
					info.put("hasChildren",false);
				}
			}
		}
		int total = baseMapper.getSysBomInfoNum(paramMap);
		Map  renturnMap =new HashMap();
		renturnMap.put("list",infoList);
		renturnMap.put("total",total);
		return renturnMap;
	}

	@Override
	public List getBomInfoByGroupId(SysBomInfo sysBomInfo) {
		Map paramMap = new HashMap();
		paramMap.put("bomId",sysBomInfo.getBomId());
		paramMap.put("itemGroup",sysBomInfo.getItemGroup());
		paramMap.put("itemPartId",sysBomInfo.getItemPartId());
		return baseMapper.getBomInfoByGroupId(paramMap);
	}

	@Override
	public boolean saveInfo(SysBomInfo sysBomInfo) {

		PopularUser user = SecurityUtils.getUser();
		sysBomInfo.setTenantId(user.getTenantId().intValue());
		sysBomInfo.setCreateUserid(user.getId().intValue());
		sysBomInfo.setCreateTime(LocalDateTime.now());
		Map paramMap = new HashMap();
		paramMap.put("bomId",sysBomInfo.getBomId());
		paramMap.put("itemPartId",sysBomInfo.getItemPartId());
		List infoList = baseMapper.getBomInfoByItemId(paramMap);
		if(null!= infoList && infoList.size()>0){
			return false;
		}
		if(null ==sysBomInfo.getItemGroup()){
			int max  = baseMapper.getMaxItemGroup(sysBomInfo.getBomId());
			sysBomInfo.setItemGroup(String.valueOf(max+1));
		}
		sysBomInfo.setPartId(null);
		save(sysBomInfo);
		return true;
	}




	public boolean  sysBomInfo( SysBomInfo sysBomInfo){
		baseMapper.updateBomInfo(sysBomInfo);
		return true;
	}
}
