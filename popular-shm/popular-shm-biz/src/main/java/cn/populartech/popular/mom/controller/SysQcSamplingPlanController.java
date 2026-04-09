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
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.entity.SysTestItemType;
import cn.populartech.popular.mom.enums.SelectOption;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysQcSamplingPlan;
import cn.populartech.popular.mom.service.SysQcSamplingPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.method.P;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-08 21:51:42
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysqcsamplingplan" )
@Tag(description = "品质资料-抽验计划", name = "品质资料-抽验计划")
public class SysQcSamplingPlanController {

    private final  SysQcSamplingPlanService sysQcSamplingPlanService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysQcSamplingPlan 
     * @return
     */
	@Operation(summary = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplan_view')" )
    public R getSysQcSamplingPlanPage(Page page, SysQcSamplingPlan sysQcSamplingPlan) {
        return R.ok(sysQcSamplingPlanService.getPage(page, sysQcSamplingPlan));
    }


    /**
     * 通过id查询
     * @param samplingId id
     * @return R
     */
	@Operation(summary = "通过id查询" )
    @GetMapping("/{samplingId}" )
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingplan_view')" )
    public R getById(@PathVariable("samplingId" ) Integer samplingId) {
        return R.ok(sysQcSamplingPlanService.getById(samplingId));
    }

    /**
     * 新增
     * @param sysQcSamplingPlan 
     * @return R
     */
	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplan_add')" )
    public R save(@RequestBody SysQcSamplingPlan sysQcSamplingPlan) {
		if (StringUtils.isBlank(sysQcSamplingPlan.getSamplingType())) {
			return R.ok(false,"请填写计划类型");
		}

		if (StringUtils.isBlank(sysQcSamplingPlan.getEnabled())) {
			return R.ok(false,"请选择是否可用");
		}
        return R.ok(sysQcSamplingPlanService.saveInfo(sysQcSamplingPlan));
    }

    /**
     * 修改
     * @param sysQcSamplingPlan 
     * @return R
     */
	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplan_edit')" )
    public R updateById(@RequestBody SysQcSamplingPlan sysQcSamplingPlan) {
        return R.ok(sysQcSamplingPlanService.updateSamplingPlan(sysQcSamplingPlan));
    }

    /**
     * 通过id删除
     * @param samplingId id
     * @return R
     */
	@Operation(summary = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{samplingId}" )
    @PreAuthorize("@pms.hasPermission('sy_sqcsamplingplan_del')" )
    public R removeById(@PathVariable Integer samplingId) {
		sysQcSamplingPlanService.removeSamplingById(samplingId);
		return R.ok();
    }


    /**
     * 导出excel 表格
     * @param sysQcSamplingPlan 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel 表格" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingplan_export')" )
    public List<SysQcSamplingPlan> export(SysQcSamplingPlan sysQcSamplingPlan) {
        return sysQcSamplingPlanService.list(Wrappers.query(sysQcSamplingPlan));
    }

	/**
	 * 获取检验项目-大项目的id和名称-用于下拉选择
	 * 可选代码，如果不需要可以删掉
	 * @param query
	 * @return R
	 */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "品质资料-抽验计划id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "query",required = false) Object query) {
		SFunction<SysQcSamplingPlan, Object> getName = SysQcSamplingPlan::getSamplingDesc;
		SFunction<SysQcSamplingPlan, Object> getId = SysQcSamplingPlan::getSamplingId;
		LambdaQueryChainWrapper<SysQcSamplingPlan> wrapper = sysQcSamplingPlanService.lambdaQuery();
		wrapper.last("limit 100");
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq(SysQcSamplingPlan::getTenantId,user.getTenantId());
		if(null != query){
			wrapper.like(getName,query);
			wrapper.or().eq(getId,query);
		}
		wrapper.select(getName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e), getId.apply(e))).collect(Collectors.toList()));
	}

    @GetMapping("/pullDown")
    @Operation(summary = "抽验计划下拉")
    public R<List<BasePullDownVo>> pullDown(BasePullDownVo req){
        return R.ok(sysQcSamplingPlanService.pullDown(req));
    }
}
