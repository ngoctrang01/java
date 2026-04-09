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
import cn.populartech.popular.mom.entity.SysStage;
import cn.populartech.popular.mom.service.SysProcessService;
import cn.populartech.popular.mom.service.SysStageService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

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
 * @date 2022-12-27 14:22:22
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysstage" )
@Tag(description = "sysstage", name = "管理")
public class SysStageController {

    private final SysStageService sysStageService;

    private final SysProcessService sysProcessService;
    /**
     * 分页查询
     * @param page 分页对象
     * @param sysStage 
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysstage_view')" )
    public R getSysStagePage(Page page, SysStage sysStage) {
        return sysStageService.getSysStagePage(page, sysStage);
    }


    /**
     * 通过id查询
     * @param stageId id
     * @return R
     */

    @GetMapping("/{stageId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysstage_view')" )
    public R getById(@PathVariable("stageId" ) Integer stageId) {
    	return R.ok(sysStageService.getById(stageId));
    }

    /**
     * 新增
     * @param sysStage 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstage_add')" )
    public R save(@RequestBody SysStage sysStage) {
		String stageCode =sysStage.getStageCode();
		if(StringUtils.isEmpty(stageCode)) {
			return R.failed("区段代码不能为空！");
		}
		if(StringUtils.isEmpty(sysStage.getStageName())) {
			return R.failed("区段名称不能为空！");
		}
		PopularUser user = SecurityUtils.getUser();
		SysStage queryModel = new SysStage();
		queryModel.setTenantId(user.getTenantId());
		queryModel.setStageCode(stageCode);
		QueryWrapper<SysStage> queryWrapper = Wrappers.query(queryModel);
		List<SysStage> list = sysStageService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("区段代码已存在，请修改区段代码！");
		}
    	return R.ok(sysStageService.saveSysStage(sysStage));
    }

    /**
     * 修改
     * @param sysStage 
     * @return R
     */

    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstage_edit')" )
    public R updateById(@RequestBody SysStage sysStage) {
        return R.ok(sysStageService.updateStage(sysStage));
    }

//    /**
//     * 通过id删除
//     * @param stageId id
//     * @return R
//     */
//
//    @SysLog("通过id删除" )
//    @DeleteMapping("/{stageId}" )
//    @PreAuthorize("@pms.hasPermission('mom_sysstage_del')" )
//    public R removeById(@PathVariable Integer stageId) {
//		 if(sysProcessService.haveProcessByStageId(stageId)){
//		 	return R.failed("区段包含有制程信息，不能删除！");
//		 }
//        return R.ok(sysStageService.removeById(stageId));
//    }

	/**
	 * 通过id删除${tableComment}
	 * @param ids stageId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysstage_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
//		if(sysProcessService.haveProcessByStageId(stageId)){
//			return R.failed("区段包含有制程信息，不能删除！");
//		}
		return R.ok(sysStageService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysStage 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysstage_export')" )
    public List<SysStage> export(SysStage sysStage) {
        return sysStageService.list(Wrappers.query(sysStage));
    }



	@GetMapping("/getStageByName")
	public List getStageByName(@RequestParam("stageId") Object stageId) {
		PopularUser user = SecurityUtils.getUser();
		SysStage sysStage = new SysStage();
		sysStage.setTenantId(user.getTenantId());
		QueryWrapper<SysStage> wrapper = Wrappers.query(sysStage);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != stageId){
			wrapper.like("stage_name",stageId).or().eq("stage_id",stageId);
		}
		list.addAll(sysStageService.listMaps(wrapper));
    	return list;
	}
}
