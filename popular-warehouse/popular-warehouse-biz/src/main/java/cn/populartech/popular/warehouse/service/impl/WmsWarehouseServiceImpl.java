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

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.entity.WmsWarehouseDto;
import cn.populartech.popular.warehouse.entity.WmsWarehouseHt;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseMapper;
import cn.populartech.popular.warehouse.service.WmsWarehouseService;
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
 * @date 2023-04-10 17:07:50
 */
@Service
public class WmsWarehouseServiceImpl extends ServiceImpl<WmsWarehouseMapper, WmsWarehouse> implements WmsWarehouseService {

	@Autowired
	private WmsWarehouseHtMapper wmsWarehouseHtMapper;

	@Override
	public boolean saveInfo(WmsWarehouse wmsWarehouse) {
		return save(wmsWarehouse);
	}


	@Override
	public boolean fixTypeCodeOnly(Integer tenantId, String code, Long typeId) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, code);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public boolean updateWmsWarehouse(WmsWarehouse wmsWarehouse) {
		long warehouseId = wmsWarehouse.getWarehouseId();
		WmsWarehouse old = getById(warehouseId);
		if (old == null) {
			throw new RuntimeException("仓库不存在");
		}
		PopularUser user = SecurityUtils.getUser();
		wmsWarehouse.setUpdateTime(LocalDateTime.now());
		wmsWarehouse.setUpdateBy(user.getUsername());
		saveHtById(warehouseId);
		updateById(wmsWarehouse);
		return true;
	}


	public void saveHtById(Long warehouseId) {
		WmsWarehouse oldToHt = getById(warehouseId);
		WmsWarehouseHt wmsWarehouseHt = new WmsWarehouseHt();
		BeanUtils.copyProperties(oldToHt,wmsWarehouseHt);
		wmsWarehouseHtMapper.insert(wmsWarehouseHt);
	}

	@Override
	public IPage getAllWmsWarehouse(Page page, WmsWarehouseDto entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("warehouseNo",entity.getWarehouseNo());
		paramMap.put("warehouseName",entity.getWarehouseName());
		paramMap.put("typeIds",entity.getTypeIds());
		paramMap.put("enabled",entity.getEnabled());
		List<Integer> list = entity.getTypeIds();
		Integer[] array = null;
		if (null != list && list.size() > 0){
			array = list.toArray(new Integer[list.size()]);
		}
		Integer typeId = entity.getTypeId();
		IPage<Map> modelPage = baseMapper.getAllWmsWarehouse(page,paramMap, array, typeId);
		return modelPage;
	}

	public WmsWarehouse getByNo(String warehouseNo) {
		return lambdaQuery().eq(WmsWarehouse::getWarehouseNo, warehouseNo).one();
	}
}
