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

package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysFeederType;
import cn.populartech.popular.mom.service.SysFeederTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 飞达类型表
 *
 * @author pigx code generator
 * @date 2023-01-12 15:00:56
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysfeedertype" )
@Tag(description = "sysfeedertype", name = "飞达类型表管理")
public class SysFeederTypeController {

    private final  SysFeederTypeService sysFeederTypeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysFeederType 飞达类型表
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysfeedertype_view')" )
    public R getSysFeederTypePage(Page page, SysFeederType sysFeederType) {
		SysFeederType queryModel = new  SysFeederType();
		if(!StringUtil.isEmpty(sysFeederType.getEnabled())){
			queryModel.setEnabled(sysFeederType.getEnabled());
		}

		PopularUser user = SecurityUtils.getUser();
		queryModel.setTenantId(user.getTenantId().intValue());
		QueryWrapper feederTypeQueryWrapper = Wrappers.query(queryModel);


		if(!StringUtil.isEmpty(sysFeederType.getFeederType())){
			feederTypeQueryWrapper.like("feeder_type",sysFeederType.getFeederType());
		}
        return R.ok(sysFeederTypeService.page(page, feederTypeQueryWrapper));
    }


    /**
     * 通过id查询飞达类型表
     * @param feederTypeId id
     * @return R
     */
    @GetMapping("/{feederTypeId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysfeedertype_view')" )
    public R getById(@PathVariable("feederTypeId" ) Integer feederTypeId) {
        return R.ok(sysFeederTypeService.getById(feederTypeId));
    }

    /**
     * 新增飞达类型表
     * @param sysFeederType 飞达类型表
     * @return R
     */
    @SysLog("新增飞达类型表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfeedertype_add')" )
    public R save(@RequestBody SysFeederType sysFeederType) {
        return sysFeederTypeService.saveFeeder(sysFeederType);
    }

    /**
     * 修改飞达类型表
     * @param sysFeederType 飞达类型表
     * @return R
     */
    @SysLog("修改飞达类型表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfeedertype_edit')" )
    public R updateById(@RequestBody SysFeederType sysFeederType) {
        return sysFeederTypeService.updateFeeder(sysFeederType);
    }




	/**
	 * 通过id删除飞达类型表
	 * @param ids feederTypeId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除飞达类型表" , description = "通过id删除飞达类型表" )
	@SysLog("通过id删除飞达类型表" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysfeedertype_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysFeederTypeService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysFeederType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysfeedertype_export')" )
    public List<SysFeederType> export(SysFeederType sysFeederType) {
        return sysFeederTypeService.list(Wrappers.query(sysFeederType));
    }

	@GetMapping("/getFeedTypeByName")
	public List getFeedTypeByName(@RequestParam("feederTypeId") Object feederTypeId) {
		PopularUser user = SecurityUtils.getUser();
		SysFeederType feederType = new SysFeederType();
		feederType.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysFeederType> wrapper = Wrappers.query(feederType);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != feederTypeId){
			wrapper.like("feeder_type",feederTypeId).or().eq("feeder_type_id",feederTypeId);
		}
		list.addAll(sysFeederTypeService.listMaps(wrapper));
		return list;
	}
}
