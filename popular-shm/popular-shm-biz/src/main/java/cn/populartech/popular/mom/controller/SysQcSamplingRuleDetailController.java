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
import cn.populartech.popular.mom.entity.SysQcSamplingRuleDetail;
import cn.populartech.popular.mom.service.SysQcSamplingRuleDetailService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-08 21:50:36
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysqcsamplingrule/detail" )

@Tag(description = "品质资料-抽验规则", name = "品质资料-抽验规则")
public class SysQcSamplingRuleDetailController {

    private final SysQcSamplingRuleDetailService sysQcSamplingRuleDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysQcSamplingRuleDetail 
     * @return
     */
	@Operation(summary = "分页查询")
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingruledetail_view')" )
    public R getSysQcSamplingRuleDetailPage(Page page, SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
		SysQcSamplingRuleDetail queryQcSamplingRuleDetail = new SysQcSamplingRuleDetail();
		PopularUser user = SecurityUtils.getUser();
		queryQcSamplingRuleDetail.setTenantId(user.getTenantId().intValue());

		if (null != sysQcSamplingRuleDetail.getSamplingRuleId()) {
			queryQcSamplingRuleDetail.setSamplingRuleId(sysQcSamplingRuleDetail.getSamplingRuleId());
		}
		QueryWrapper wrapper = Wrappers.query(queryQcSamplingRuleDetail);

		if(!StringUtil.isEmpty(sysQcSamplingRuleDetail.getSamplingLevel())){
			wrapper.like("sampling_level",sysQcSamplingRuleDetail.getSamplingLevel());
		}
		// enabled
		if(!StringUtil.isEmpty(sysQcSamplingRuleDetail.getEnabled())){
			wrapper.like("enabled",sysQcSamplingRuleDetail.getEnabled());
		}

        return R.ok(sysQcSamplingRuleDetailService.page(page, wrapper));
    }


    /**
     * 通过id查询
     * @param samplingRuleId id
     * @return R
     */
	@Operation(summary = "通过id查询")
    @GetMapping("/{samplingRuleId}" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingruledetail_view')" )
    public R getById(@PathVariable("samplingRuleId" ) Integer samplingRuleId) {
        return R.ok(sysQcSamplingRuleDetailService.getById(samplingRuleId));
    }

    /**
     * 新增
     * @param sysQcSamplingRuleDetail 
     * @return R
     */
	@Operation(summary = "新增")
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingruledetail_add')" )
    public R save(@RequestBody SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
    	if (null == sysQcSamplingRuleDetail.getSamplingRuleId()) {
			return R.ok(false,"抽验规则ID不能为空");
		}

        return R.ok(sysQcSamplingRuleDetailService.saveInfo(sysQcSamplingRuleDetail));
    }

    /**
     * 修改
     * @param sysQcSamplingRuleDetail 
     * @return R
     */
	@Operation(summary = "修改")
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingruledetail_edit')" )
    public R updateById(@RequestBody SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
        return R.ok(sysQcSamplingRuleDetailService.updateSysQcSamplingRule(sysQcSamplingRuleDetail));
    }

    /**
     * 通过id删除
     * @param samplingRuleId id
     * @return R
     */

    @SysLog("通过id删除" )
    @DeleteMapping("/{samplingRuleId}" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingruledetail_del')" )
    public R removeById(@PathVariable Integer samplingRuleId) {
        return R.ok(sysQcSamplingRuleDetailService.removeRuleDetailById(samplingRuleId));
    }


    /**
     * 导出excel 表格
     * @param sysQcSamplingRuleDetail 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel 表格")
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingruledetail_export')" )
    public List<SysQcSamplingRuleDetail> export(SysQcSamplingRuleDetail sysQcSamplingRuleDetail) {
        return sysQcSamplingRuleDetailService.list(Wrappers.query(sysQcSamplingRuleDetail));
    }
}
