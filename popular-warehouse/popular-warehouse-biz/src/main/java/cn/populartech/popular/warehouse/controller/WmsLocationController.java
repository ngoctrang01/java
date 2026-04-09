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

package cn.populartech.popular.warehouse.controller;


import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.dto.WmsLocationDto;
import cn.populartech.popular.warehouse.dto.WmsStockPageReq;
import cn.populartech.popular.warehouse.dto.WmsStockPageResp;
import cn.populartech.popular.warehouse.entity.WmsHardwareEntity;
import cn.populartech.popular.warehouse.entity.WmsLocation;
import cn.populartech.popular.warehouse.entity.WmsLocationPageDto;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.mapper.WmsHardwareMapper;
import cn.populartech.popular.warehouse.service.WmsHardwareService;
import cn.populartech.popular.warehouse.service.WmsLocationService;
import cn.populartech.popular.warehouse.util.WmsUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:25:49
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wms/location" )
@Tag(description = "储位管理", name = "储位管理")
public class WmsLocationController {

    private final  WmsLocationService wmsLocationService;

    @Autowired
    private WmsStockServiceImpl wmsStockService;

	@Autowired
	private WmsHardwareMapper hardwareMapper;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsLocation 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_location_view')" )
    public R getWmsLocationPage(Page page, WmsLocationPageDto wmsLocation) {
    	if (null == wmsLocation.getWarehouseId() && null ==wmsLocation.getWasIds()) {
			return R.ok(false,"请选择对应的仓库");
		}

		WmsLocation queryWmsLocation = new WmsLocation();
		PopularUser user = SecurityUtils.getUser();
		queryWmsLocation.setTenantId(user.getTenantId());

		if (null != wmsLocation.getWarehouseId() && wmsLocation.getWarehouseId() > 0) {
			queryWmsLocation.setWarehouseId(wmsLocation.getWarehouseId());
		}
		QueryWrapper queryWrapper = Wrappers.query(queryWmsLocation);

		if (StringUtils.isNotBlank(wmsLocation.getLocationName())) {
			queryWrapper.like("LOCATION_NAME", wmsLocation.getLocationName());
		}

		if (StringUtils.isNotBlank(wmsLocation.getLocationNo())) {
			queryWrapper.like("LOCATION_NO", wmsLocation.getLocationNo());
		}

		if (StringUtils.isNotBlank(wmsLocation.getEnabled())) {
			queryWrapper.like("ENABLED", wmsLocation.getEnabled());
		}
		if (null != wmsLocation.getWasIds() && wmsLocation.getWasIds().size() > 0) {
			queryWrapper.in("WAREHOUSE_ID", wmsLocation.getWasIds());
		}

		queryWrapper.orderByDesc("CREATE_TIME");


		IPage<cn.populartech.popular.warehouse.entity.WmsLocationDto> page1 = wmsLocationService.getAllWmsLocation(page, wmsLocation);
//		for (cn.populartech.popular.warehouse.entity.WmsLocationDto temp: page1.getRecords()) {
//			//if (temp.getTypeCode().equals("WJC")){
//			//	Map map = new HashMap();
//			//	map.put("locationId", temp.getLocationId());
//			//	map.put("warehouseId", temp.getWarehouseId());
//			//	temp.setList(hardwareMapper.page(new Page<>(1, Integer.MAX_VALUE, false), map).getRecords());
//			//} else {
//				WmsStockPageReq wmsStockPageReq = new WmsStockPageReq();
//				wmsStockPageReq.setLocationId(temp.getLocationId());
//				wmsStockPageReq.setWarehouseId(temp.getWarehouseId());
//				wmsStockPageReq.setStatus(1);
//				temp.setList(wmsStockService.getBaseMapper().page(new Page<>(page.getCurrent(), page.getSize(), false), wmsStockPageReq).getRecords());
//			//}
//		}

		return R.ok(page1);
    }

	@GetMapping("/getWmsByLocationId" )
	public R<Page<WmsStockPageResp>> getWmsByLocationId(Page page, WmsLocationPageDto wmsLocation) {
		WmsStockPageReq wmsStockPageReq = new WmsStockPageReq();
		wmsStockPageReq.setLocationId(wmsLocation.getLocationId());
		wmsStockPageReq.setWarehouseId(wmsLocation.getWarehouseId());
		wmsStockPageReq.setSysLotNo(wmsLocation.getSysLotNo());
		wmsStockPageReq.setPartId(wmsLocation.getPartId());
		wmsStockPageReq.setReelNo(wmsLocation.getReelNo());
		wmsStockPageReq.setStatus(1);
		return R.ok(wmsStockService.getBaseMapper().page(page, wmsStockPageReq));
	}

    /**
     * 通过id查询
     * @param warehouseId id
     * @return R
     */
    @GetMapping("/{warehouseId}" )
    @PreAuthorize("@pms.hasPermission('generator_wmslocation_view')" )
    public R getById(@PathVariable("warehouseId" ) Integer warehouseId) {
        return R.ok(wmsLocationService.getById(warehouseId));
    }

	/**
     * 新增
     * @param
     * @return R
     */
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('wms_location_add')" )
    public R save(@RequestBody WmsLocationDto wmsLocationDto) throws Exception {
		check(wmsLocationDto);
		PopularUser user = SecurityUtils.getUser();
		WmsLocation queryModel = new WmsLocation();
		queryModel.setTenantId(user.getTenantId());
		queryModel.setLocationNo(wmsLocationDto.getLocationNo());
		QueryWrapper<WmsLocation> queryWrapper = Wrappers.query(queryModel);
		List<WmsLocation> list = wmsLocationService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("储位代码已存在，请修改储位代码！");
		}
		return R.ok(wmsLocationService.saveInfo(wmsLocationDto));
    }

	private void check(WmsLocationDto wmsLocationDto) throws Exception {
		if (wmsLocationDto.getWarehouseId() == null) {
			throw new CheckedException("请选择仓库");
		}

//		if (StringUtils.isBlank(wmsLocationDto.getLocationName())) {
//			throw new CheckedException("请填写储位名称");
//		}

		if (StringUtils.isBlank(wmsLocationDto.getLocationNo())) {
			throw new CheckedException("请填写储位代码");
		} else {
			boolean ifTrue = WmsUtil.isContainChinese(wmsLocationDto.getLocationNo());
			if (ifTrue) {
				throw new CheckedException("储位代码不能含有中文字符");
			}
		}

		if (StringUtils.isBlank(wmsLocationDto.getEnabled())) {
			throw new CheckedException("请选择是否可用");
		}
	}

	/**
     * 修改
     * @param wmsLocation 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('wms_location_edit')" )
    public R updateById(@RequestBody WmsLocation wmsLocation) throws Exception {
		if (wmsLocation.getWarehouseId() == null) {
			throw new CheckedException("请选择仓库");
		}

//		if (StringUtils.isBlank(wmsLocation.getLocationName())) {
//			throw new CheckedException("请填写储位名称");
//		}

		if (StringUtils.isBlank(wmsLocation.getLocationNo())) {
			throw new CheckedException("请填写储位代码");
		} else {
			boolean ifTrue = WmsUtil.isContainChinese(wmsLocation.getLocationNo());
			if (ifTrue) {
				throw new CheckedException("储位代码不能含有中文字符");
			}
		}

		if (StringUtils.isBlank(wmsLocation.getEnabled())) {
			throw new CheckedException("请选择是否可用");
		}
        return R.ok(wmsLocationService.updateWmsLocation(wmsLocation));
    }

    /**
     * 通过id删除
     * @param locationId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{locationId}" )
    @PreAuthorize("@pms.hasPermission('wms_location_del')" )
	@Transactional(rollbackFor = Exception.class)
    public R removeById(@PathVariable Integer locationId) {
		wmsLocationService.saveToHt(locationId);
        return R.ok(wmsLocationService.removeById(locationId));
    }


    /**
     * 导出excel 表格
     * @param wmsLocation 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_wmslocation_export')" )
    public List<WmsLocation> export(WmsLocation wmsLocation) {
        return wmsLocationService.list(Wrappers.query(wmsLocation));
    }

	/**
	 * 用于下拉选择
	 * @param query
	 * @return R
	 */
	@GetMapping("/getSelectOption" )
	@Operation(summary = "储位名称下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "id或者名称") @RequestParam(value = "query",required = false) Object query) {
		SFunction<WmsLocation, Object> getLocationName = WmsLocation::getLocationName;
		SFunction<WmsLocation, Object> getId = WmsLocation::getLocationId;
		LambdaQueryChainWrapper<WmsLocation> wrapper = wmsLocationService.lambdaQuery();
		//wrapper.last("limit 100");
		if(null != query){
			wrapper.like(getLocationName,query);
			wrapper.or().eq(getId,query);
		}
		wrapper.select(getLocationName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getLocationName.apply(e),getId.apply(e))).collect(Collectors.toList()));
	}
}
