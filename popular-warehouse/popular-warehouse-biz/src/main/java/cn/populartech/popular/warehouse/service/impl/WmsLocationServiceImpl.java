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
package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.WmsLocationDto;
import cn.populartech.popular.warehouse.entity.WmsLocation;
import cn.populartech.popular.warehouse.entity.WmsLocationHt;
import cn.populartech.popular.warehouse.entity.WmsLocationPageDto;
import cn.populartech.popular.warehouse.mapper.WmsLocationHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsLocationMapper;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseMapper;
import cn.populartech.popular.warehouse.service.WmsLocationService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:25:49
 */
@Service
public class WmsLocationServiceImpl extends ServiceImpl<WmsLocationMapper, WmsLocation> implements WmsLocationService {

	@Autowired
	private WmsWarehouseMapper warehouseMapper;

	@Autowired
	private WmsLocationHtMapper wmsLocationHtMapper;

	@Override
	public Map saveInfo(WmsLocationDto wmsLocationDto) {
		Map returnMap = new HashMap();
		try {
			Integer wareHouseId = wmsLocationDto.getWarehouseId();
			PopularUser user = SecurityUtils.getUser();
			// 校验代码是否唯一(仓库ID,租户ID，代码)
			Boolean exits =  lambdaQuery().eq(WmsLocation::getLocationId, wmsLocationDto.getWarehouseId()).eq(WmsLocation::getLocationNo, wmsLocationDto.getLocationNo()).count()>0;
			if (exits) {
				returnMap.put("code",false);
				returnMap.put("message","储位编号已存在");
				return returnMap;
			}
			WmsLocation wmsLocation = new WmsLocation();
			wmsLocation.setWarehouseId(wareHouseId);
			wmsLocation.setCreateTime(LocalDateTime.now());
			wmsLocation.setTenantId(user.getTenantId());
			wmsLocation.setCreateBy(user.getUsername());
			wmsLocation.setLocationName(wmsLocationDto.getLocationName());
			wmsLocation.setDescription(wmsLocationDto.getDescription());
			wmsLocation.setLocationNo(wmsLocationDto.getLocationNo());
			wmsLocation.setEnabled(wmsLocationDto.getEnabled());
			wmsLocation.setMaxSize(wmsLocationDto.getMaxSize());
			wmsLocation.setUnitId(wmsLocationDto.getUnitId());
			save(wmsLocation);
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
	@Transactional(rollbackFor = Exception.class)
	public boolean updateWmsLocation(WmsLocation wmsLocation) {
		Integer locationId = wmsLocation.getLocationId();
		Boolean exits =  lambdaQuery()
				.ne(WmsLocation::getLocationId, locationId)
				.eq(WmsLocation::getLocationId, wmsLocation.getWarehouseId())
				.eq(WmsLocation::getLocationNo, wmsLocation.getLocationNo()).count()>0;
		if (exits) {
			throw new CheckedException("储位编号已存在");
		}
		saveToHt(locationId);

		PopularUser user = SecurityUtils.getUser();
		wmsLocation.setUpdateTime(LocalDateTime.now());
		wmsLocation.setUpdateBy(user.getUsername());
		updateById(wmsLocation);
		return true;
	}

	@Override
	public void saveToHt(Integer locationId) {
		WmsLocation byId = getById(locationId);
		WmsLocationHt wmsLocationHt = new WmsLocationHt();
		BeanUtils.copyProperties(byId,wmsLocationHt);
		wmsLocationHtMapper.insert(wmsLocationHt);
	}

	public WmsLocation getLocationByNo(Long warehouseId, String locationNo) {
		return lambdaQuery().eq(WmsLocation::getLocationNo, locationNo).eq(WmsLocation::getWarehouseId, warehouseId).one();
	}

	@Override
	public IPage getAllWmsLocation(Page page, WmsLocationPageDto wmsLocation){
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("warehouseId",wmsLocation.getWarehouseId());
		paramMap.put("locationName",wmsLocation.getLocationName());
		paramMap.put("locationNo",wmsLocation.getLocationNo());
		paramMap.put("enabled",wmsLocation.getEnabled());
		paramMap.put("wasIds",wmsLocation.getWasIds());
		paramMap.put("sysLotNo",wmsLocation.getSysLotNo());
		paramMap.put("partId",wmsLocation.getPartId());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		IPage<cn.populartech.popular.warehouse.entity.WmsLocationDto> locaPage = baseMapper.getAllWmsLocation(page,paramMap);
		return locaPage;
	}
}
