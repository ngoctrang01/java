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


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.entity.WmsWarehouseDto;
import cn.populartech.popular.warehouse.service.WmsWarehouseService;
import cn.populartech.popular.warehouse.service.WmsWarehouseTypeService;
import cn.populartech.popular.warehouse.util.WmsUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-10 17:07:50
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wms/warehouse" )

@Tag(description = "仓库管理", name = "仓库管理")
public class WmsWarehouseController {

    private final  WmsWarehouseService wmsWarehouseService;

	private final WmsWarehouseTypeService wmsWarehouseTypeService;

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @param wmsWarehouse
	 * @return
	 */
	@Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_warehouse_view')" )
    public R getWmsWarehousePage(@ParameterObject Page page,@ParameterObject WmsWarehouseDto wmsWarehouse) {
		WmsWarehouse queryWmsWarehouse = new WmsWarehouse();
		PopularUser user = SecurityUtils.getUser();
		wmsWarehouse.setTenantId(user.getTenantId().intValue());
		//if (null != wmsWarehouse.getTypeId()) {
		//	queryWmsWarehouse.setTypeId(wmsWarehouse.getTypeId());
		//}
		//queryWmsWarehouse.setTenantId(user.getTenantId().intValue());
		//QueryWrapper queryWrapper = Wrappers.query(queryWmsWarehouse);
		//
		//if (StringUtils.isNotBlank(wmsWarehouse.getWarehouseNo())) {
		//	queryWrapper.like("WAREHOUSE_NO", wmsWarehouse.getWarehouseNo());
		//}
		//
		//if (StringUtils.isNotBlank(wmsWarehouse.getWarehouseName())) {
		//	queryWrapper.like("WAREHOUSE_NAME", wmsWarehouse.getWarehouseName());
		//}
		//
		//if (null != wmsWarehouse.getTypeIds() && !wmsWarehouse.getTypeIds().isEmpty()) {
		//	queryWrapper.in("TYPE_ID", wmsWarehouse.getTypeIds());
		//}
		//queryWrapper.orderByDesc("CREATE_TIME");
		return R.ok(wmsWarehouseService.getAllWmsWarehouse(page, wmsWarehouse));
    }


    /**
     * 通过id查询
     * @param warehouseId id
     * @return R
     */
	@Operation(summary = "通过id查询" )
    @GetMapping("/{warehouseId}" )
    @PreAuthorize("@pms.hasPermission('generator_wmswarehouse_view')" )
    public R getById(@PathVariable("warehouseId" ) Integer warehouseId) {
        return R.ok(wmsWarehouseService.getById(warehouseId));
    }

    /**
     * 新增
     * @param wmsWarehouse 
     * @return R
     */
	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping("/saveInfo" )
    @PreAuthorize("@pms.hasPermission('wms_warehouse_add')" )
    public R save(@RequestBody WmsWarehouse wmsWarehouse) throws Exception {
		if (StringUtils.isBlank(wmsWarehouse.getWarehouseNo())) {
			return R.failed(false,"请填写仓库代码");
		} else {
			boolean ifTrue = WmsUtil.isContainChinese(wmsWarehouse.getWarehouseNo());
			if (ifTrue) {
				return R.ok(false,"仓库代码不能含有中文字符");
			}
		}

    	if (StringUtils.isBlank(wmsWarehouse.getWarehouseName())) {
			return R.failed(false,"请填写仓库名称");
		}

		if (null == wmsWarehouse.getTypeId()) {
			return R.failed(false,"请选择仓库类型");
		}

		if (StringUtils.isBlank(wmsWarehouse.getEnabled())) {
			return R.failed(false,"请选择是否可用");
		}

		PopularUser user = SecurityUtils.getUser();
		// 校验类型代码是否唯一(租户ID，代码，类型id)
		boolean isOnly = wmsWarehouseService.fixTypeCodeOnly(user.getTenantId().intValue(), wmsWarehouse.getWarehouseNo(), wmsWarehouse.getTypeId());
		if (isOnly) {
			return R.failed(false,"仓库代码已存在");
		}
		wmsWarehouse.setTenantId(user.getTenantId());
		wmsWarehouse.setCreateTime(LocalDateTime.now());
		wmsWarehouse.setCreateBy(user.getUsername());
        return R.ok(wmsWarehouseService.saveInfo(wmsWarehouse));
    }

    /**
     * 修改
     * @param wmsWarehouse 
     * @return R
     */
	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('wms_warehouse_edit')" )
    public R updateById(@RequestBody WmsWarehouse wmsWarehouse) {
        return R.ok(wmsWarehouseService.updateWmsWarehouse(wmsWarehouse));
    }

    /**
     * 通过id删除
     * @param warehouseId id
     * @return R
     */
	@Operation(summary = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{warehouseId}" )
    @PreAuthorize("@pms.hasPermission('wms_warehouse_del')" )
    public R removeById(@PathVariable Long warehouseId) {
		wmsWarehouseService.saveHtById(warehouseId);
        return R.ok(wmsWarehouseService.removeById(warehouseId));
    }

	/**
	 * 获取仓库类型
	 * @return R
	 */

	@Operation(summary = "获取仓库类型" )
	@GetMapping("/getWmsType" )
	public R getWmsType() {
		return R.ok(wmsWarehouseTypeService.getWmsType());
	}

	/**
	 * 获取仓库名称
	 * @param typeId
	 * @return
	 */
	@Operation(summary = "获取仓库名称" )
	@GetMapping("/getWarHouseNameByTypeId/{typeId}" )
	public R getWarHouseNameByTypeId(@PathVariable Integer typeId) {
		return R.ok(wmsWarehouseTypeService.getWarHouseNameByTypeId(typeId));
	}


	/**
	 * 用于下拉选择
	 * @param query
	 * @return R
	 */
	@GetMapping("/getSelectOption" )
	@Operation(summary = "仓库名称下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "id或者名称") @RequestParam(value = "query",required = false) Object query) {
		SFunction<WmsWarehouse, Object> getWarehouseName = WmsWarehouse::getWarehouseName;
		SFunction<WmsWarehouse, Object> getId = WmsWarehouse::getWarehouseId;
		SFunction<WmsWarehouse, Object> getEnabled = WmsWarehouse::getEnabled;
		LambdaQueryChainWrapper<WmsWarehouse> wrapper = wmsWarehouseService.lambdaQuery();
		//wrapper.last("limit 100");
		if(null != query){
			wrapper.like(getWarehouseName,query);
			wrapper.or().eq(getId,query);
		}
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq(WmsWarehouse::getTenantId,user.getTenantId());
		wrapper.eq(getEnabled,"Y");
		wrapper.select(getWarehouseName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getWarehouseName.apply(e),getId.apply(e))).collect(Collectors.toList()));
	}


    /**
     * 导出excel 表格
     * @param wmsWarehouse 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel 表格" )
    @ResponseExcel	
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_wmswarehouse_export')" )
    public List<WmsWarehouse> export(WmsWarehouse wmsWarehouse) {
        return wmsWarehouseService.list(Wrappers.query(wmsWarehouse));
    }
}
