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
import cn.populartech.popular.mom.dto.SysFeederDto;

import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysFeeder;
import cn.populartech.popular.mom.service.SysFeederService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-12 15:05:35
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysfeeder" )
@Tag(description = "sysfeeder", name = "管理")
public class SysFeederController {

    private final  SysFeederService sysFeederService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysFeeder 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysfeeder_view')" )
    public R getSysFeederPage(Page page, SysFeederDto sysFeederDto) {
		SysFeeder feeder = new  SysFeeder();
		if(!StringUtil.isEmpty(sysFeederDto.getEnabled())){
			feeder.setEnabled(sysFeederDto.getEnabled());
		}
		PopularUser user = SecurityUtils.getUser();
		feeder.setTenantId(user.getTenantId().intValue());
		QueryWrapper feederWrapper = Wrappers.query(feeder);
		if(null != sysFeederDto.getFeederTypeId() && sysFeederDto.getFeederTypeId() !=0){
			feederWrapper.eq("feeder_type_id",sysFeederDto.getFeederTypeId());
		}

		if(!StringUtil.isEmpty(sysFeederDto.getFeederNo())){
			feederWrapper.like("feeder_no",sysFeederDto.getFeederNo());
		}
        return R.ok(sysFeederService.page(page, feederWrapper));
    }


    /**
     * 通过id查询
     * @param feederId id
     * @return R
     */
    @GetMapping("/{feederId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysfeeder_view')" )
    public R getById(@PathVariable("feederId" ) Integer feederId) {
        return R.ok(sysFeederService.getById(feederId));
    }

    /**
     * 新增
     * @param sysFeeder 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfeeder_add')" )
    public R save(@RequestBody SysFeederDto sysFeeder) {
        return sysFeederService.saveSysFeeder(sysFeeder);
    }

    /**
     * 修改
     * @param sysFeeder 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfeeder_edit')" )
    public R updateById(@RequestBody SysFeederDto sysFeeder) {
        return sysFeederService.updateSysFeeder(sysFeeder);
    }



	/**
	 * 通过id删除${tableComment}
	 * @param ids feederId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysfeeder_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysFeederService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysFeeder 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysfeeder_export')" )
    public List<SysFeeder> export(SysFeeder sysFeeder) {
        return sysFeederService.list(Wrappers.query(sysFeeder));
    }
}
