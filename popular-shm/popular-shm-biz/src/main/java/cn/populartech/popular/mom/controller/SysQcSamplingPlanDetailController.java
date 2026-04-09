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

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysQcSamplingPlanDetail;
import cn.populartech.popular.mom.service.SysQcSamplingPlanDetailService;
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
 * @date 2023-04-13 22:45:31
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysqcsamplingplandetail" )
@Tag(description = "sysqcsamplingplandetail", name = "管理")
public class SysQcSamplingPlanDetailController {

    private final  SysQcSamplingPlanDetailService sysQcSamplingPlanDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysQcSamplingPlanDetail 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplandetail_view')" )
    public R getSysQcSamplingPlanDetailPage(Page page, SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
		SysQcSamplingPlanDetail querySamplingPlanDetail = new SysQcSamplingPlanDetail();
		PopularUser user = SecurityUtils.getUser();
		querySamplingPlanDetail.setTenantId(user.getTenantId().intValue());

		if (null != sysQcSamplingPlanDetail.getSamplingId()) {
			querySamplingPlanDetail.setSamplingId(sysQcSamplingPlanDetail.getSamplingId());
		}

		if (StringUtils.isNotBlank(sysQcSamplingPlanDetail.getSamplingLevel())) {
			querySamplingPlanDetail.setSamplingLevel(sysQcSamplingPlanDetail.getSamplingLevel());
		}

		QueryWrapper queryWrapper = Wrappers.query(querySamplingPlanDetail);
    	return R.ok(sysQcSamplingPlanDetailService.page(page,queryWrapper));
    }


    /**
     * 通过id查询
     * @param samplingId id
     * @return R
     */
    @GetMapping("/{samplingId}" )
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingplandetail_view')" )
    public R getById(@PathVariable("samplingId" ) Integer samplingId) {
        return R.ok(sysQcSamplingPlanDetailService.getById(samplingId));
    }

    /**
     * 新增
     * @param sysQcSamplingPlanDetail 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplandetail_add')" )
    public R save(@RequestBody SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
		if (null == sysQcSamplingPlanDetail.getSamplingId()) {
			return R.ok(false,"请选择计划id");
		}

        return R.ok(sysQcSamplingPlanDetailService.saveInfo(sysQcSamplingPlanDetail));
    }

    /**
     * 修改
     * @param sysQcSamplingPlanDetail 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplandetail_edit')" )
    public R updateById(@RequestBody SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
        return R.ok(sysQcSamplingPlanDetailService.updateSamplingPlanDetailById(sysQcSamplingPlanDetail));
    }

    /**
     * 通过id删除
     * @param samplingId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{samplingId}" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplandetail_del')" )
    public R removeById(@PathVariable Integer samplingId) {
        return R.ok(sysQcSamplingPlanDetailService.removeSamplingDetailById(samplingId));
    }


    /**
     * 导出excel 表格
     * @param sysQcSamplingPlanDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingplandetail_export')" )
    public List<SysQcSamplingPlanDetail> export(SysQcSamplingPlanDetail sysQcSamplingPlanDetail) {
        return sysQcSamplingPlanDetailService.list(Wrappers.query(sysQcSamplingPlanDetail));
    }
}
