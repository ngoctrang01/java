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
import cn.populartech.popular.mom.entity.SysModel;
import cn.populartech.popular.mom.service.SysModelService;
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
 * 
 *
 * @author pigx code generator
 * @date 2022-12-28 15:52:02
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysmodel" )
@Tag(description = "sysmodel", name = "管理")
public class SysModelController {

    private final  SysModelService sysModelService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysModel 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysmodel_view')" )
    public R getSysModelPage(Page page, SysModel sysModel) {
        return R.ok(sysModelService.getAllSysModel(page, sysModel));
    }


    /**
     * 通过id查询
     * @param modelId id
     * @return R
     */
    @GetMapping("/{modelId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysmodel_view')" )
    public R getById(@PathVariable("modelId" ) Integer modelId) {
        return R.ok(sysModelService.getById(modelId));
    }

    /**
     * 新增
     * @param sysModel 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmodel_add')" )
    public R save(@RequestBody SysModel sysModel) {
        return R.ok(sysModelService.saveModel(sysModel));
    }

    /**
     * 修改
     * @param sysModel 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmodel_edit')" )
    public R updateById(@RequestBody SysModel sysModel) {
        return R.ok(sysModelService.updateModel(sysModel));
    }

//    /**
//     * 通过id删除
//     * @param modelId id
//     * @return R
//     */
//    @SysLog("通过id删除" )
//    @DeleteMapping("/{modelId}" )
//    @PreAuthorize("@pms.hasPermission('mom_sysmodel_del')" )
//    public R removeById(@PathVariable Integer modelId) {
//        return R.ok(sysModelService.removeById(modelId));
//    }

	@Operation(summary = "通过id删除机种" , description = "通过id删除机种" )
	@SysLog("通过id删除机种" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysmodel_del')" )
	public R removeById(@RequestBody Integer[] ids) {
		return R.ok(sysModelService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysModel 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysmodel_export')" )
    public List<SysModel> export(SysModel sysModel) {
        return sysModelService.list(Wrappers.query(sysModel));
    }


	@GetMapping("/getSysmodelByName")
	public List getSysmodelByName(@RequestParam("modelId") Object modelId) {
		PopularUser user = SecurityUtils.getUser();
		SysModel sysModel = new SysModel();
		sysModel.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysModel> wrapper = Wrappers.query(sysModel);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=modelId){
			wrapper.like("model_name",modelId).or().eq("model_id",modelId);
		}
		list.addAll(sysModelService.listMaps(wrapper));
		return list;
	}
}
