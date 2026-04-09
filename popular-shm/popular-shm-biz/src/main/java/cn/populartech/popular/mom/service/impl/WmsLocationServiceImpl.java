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
import cn.populartech.popular.mom.dto.WmsLocationDto;
import cn.populartech.popular.mom.entity.WmsLocationHt;
import cn.populartech.popular.mom.mapper.WmsLocationHtMapper;
import cn.populartech.popular.mom.mapper.WmsWarehouseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.WmsLocation;
import cn.populartech.popular.mom.mapper.WmsLocationMapper;
import cn.populartech.popular.mom.service.WmsLocationService;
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
			Integer wareHouseId = warehouseMapper.getWareHouseId(wmsLocationDto.getTypeId(), wmsLocationDto.getWarehouseNo());
			PopularUser user = SecurityUtils.getUser();
			// 校验代码是否唯一(仓库ID,租户ID，代码)
			List list = baseMapper.fixTypeCodeOnly(wareHouseId, user.getTenantId().intValue(), wmsLocationDto.getLocationNo());
			if (list.size() > 0) {
				returnMap.put("code",false);
				returnMap.put("message","储位编号已存在");
				return returnMap;
			}

			WmsLocation wmsLocation = new WmsLocation();
			wmsLocation.setWarehouseId(wareHouseId);
			wmsLocation.setCreateTime(LocalDateTime.now());
			wmsLocation.setTenantId(user.getTenantId().intValue());
			wmsLocation.setCreateUserid(user.getId().intValue());
			wmsLocation.setLocationName(wmsLocationDto.getLocationName());
			wmsLocation.setLocationDesc(wmsLocationDto.getLocationDesc());
			wmsLocation.setLocationNo(wmsLocationDto.getLocationNo());
			wmsLocation.setEnabled(wmsLocationDto.getEnabled());
			save(wmsLocation);

			WmsLocationHt wmsLocationHt = new WmsLocationHt();
			BeanUtils.copyProperties(wmsLocation,wmsLocationHt);
			wmsLocationHtMapper.insert(wmsLocationHt);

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
	public boolean updateWmsLocation(WmsLocation wmsLocation) {
		PopularUser user = SecurityUtils.getUser();
		wmsLocation.setUpdateTime(LocalDateTime.now());
		wmsLocation.setUpdateUserid(user.getId().intValue());

		WmsLocationHt wmsLocationHt = new WmsLocationHt();
		BeanUtils.copyProperties(wmsLocation,wmsLocationHt);
		wmsLocationHtMapper.insert(wmsLocationHt);
		updateById(wmsLocation);
		return true;
	}
}
