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
import cn.populartech.popular.mom.dto.GMaterialSolderDto;
import cn.populartech.popular.mom.entity.GMaterialSolderHt;
import cn.populartech.popular.mom.mapper.GMaterialSolderHtMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.GMaterialSolder;
import cn.populartech.popular.mom.mapper.GMaterialSolderMapper;
import cn.populartech.popular.mom.service.GMaterialSolderService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:37:08
 */
@Service
public class GMaterialSolderServiceImpl extends ServiceImpl<GMaterialSolderMapper, GMaterialSolder> implements GMaterialSolderService {
	@Autowired
	private GMaterialSolderHtMapper gMaterialSolderHtMapper;
	@Override
	public String  saveInfo(GMaterialSolderDto gMaterialSolder) {
		PopularUser user = SecurityUtils.getUser();
		Date date  = new Date();
		int userId = user.getId().intValue();
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMddHHmmss");
		String dateString = sdf1.format(date);
	//	String reelNo =userId +dateString;
		GMaterialSolder solder = new  GMaterialSolder();
		solder.setReelNo(gMaterialSolder.getReelNo());
		solder.setCreateTime(LocalDateTime.now());
		solder.setCreateUserid(userId);
		solder.setPartId(10000010);
		solder.setMemo(gMaterialSolder.getMemo());
		solder.setReturnCount(gMaterialSolder.getReturnCount());
		solder.setPartId(gMaterialSolder.getPartId());
		solder.setPdlineId(gMaterialSolder.getPdlineId());
		solder.setCurrentStatus("F");
		solder.setCurrentUserid(userId);
		solder.setTenantId(user.getTenantId().intValue());
		solder.setCurrentDataetime(LocalDateTime.now());
		SimpleDateFormat df = new SimpleDateFormat( "yyyy-MM-dd");
		try {


			Date dateCode =df.parse(gMaterialSolder.getDateCode());
			Instant instant = dateCode.toInstant();
			ZoneId zoneId = ZoneId.systemDefault();
			LocalDateTime localDateTime = instant.atZone(zoneId).toLocalDateTime();
			solder.setDateCode(localDateTime);
		} catch (Exception e){
			//throw new Exception("时间转换出错:" + e.getMessage());
		}
		save(solder);
		GMaterialSolderHt solderHt = new  GMaterialSolderHt();
		BeanUtils.copyProperties(solder,solderHt);
		gMaterialSolderHtMapper.insert(solderHt);
		return gMaterialSolder.getReelNo();
	}

	@Override
	public List getSolderHtList(Object reelNo) {
		List list =  gMaterialSolderHtMapper.getSolderHtList(String.valueOf(reelNo));
		return list;
	}

	@Override
	public boolean updateState(GMaterialSolderDto gMaterialSolder) {
		PopularUser user = SecurityUtils.getUser();
		String reelNo =gMaterialSolder.getReelNo();
		GMaterialSolder solder = new  GMaterialSolder();
		solder.setReelNo(reelNo);
		QueryWrapper<GMaterialSolder> wrapper = Wrappers.query(solder);
		List<GMaterialSolder>  solderList =baseMapper.selectList(wrapper);
		if(null != solderList && solderList.size()>0){
			solder = solderList.get(0);
			solder.setLastStatus(solder.getCurrentStatus());
			solder.setLastTime(solder.getCurrentDataetime());
			solder.setLastUserid(solder.getCurrentUserid());
			solder.setCurrentDataetime(LocalDateTime.now());
			solder.setCurrentStatus(gMaterialSolder.getCurrentStatus());
			solder.setCurrentUserid(user.getId().intValue());
			String status = gMaterialSolder.getCurrentStatus();
			if("U".equals(status)){
				int returncunt = solder.getReturnCount() +1;
				solder.setReturnCount(returncunt);
			}
			if("W".equals(status)){
				solder.setTakeoutTime(LocalDateTime.now());
				solder.setTakeoutUserid(user.getId().intValue());
			}
			if("O".equals(status)){
				solder.setOpened("Y");
				Date  lastDate = Date.from(solder.getLastTime().atZone(ZoneId.systemDefault()).toInstant());
				Date  now = new Date();
				int mixMin =(int)((now.getTime()-lastDate.getTime())/60*1000);
				solder.setMixMin(mixMin);
				solder.setOpenTime(LocalDateTime.now());
				solder.setOpenUserid(user.getId().intValue());
			}
			updateById(solder);
			GMaterialSolderHt solderHt = new  GMaterialSolderHt();
			BeanUtils.copyProperties(solder,solderHt);
			gMaterialSolderHtMapper.insert(solderHt);

		}
		return true;
	}
}
