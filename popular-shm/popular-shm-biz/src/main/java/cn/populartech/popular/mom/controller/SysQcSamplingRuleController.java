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
import cn.populartech.popular.mom.entity.SysQcSamplingRule;
import cn.populartech.popular.mom.enums.SelectOption;
import cn.populartech.popular.mom.service.SysQcSamplingRuleService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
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
 * @date 2023-04-08 21:49:52
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysqcsamplingrule" )
@Tag(description = "抽验规则管理", name = "抽验规则管理")
public class SysQcSamplingRuleController {

    private final SysQcSamplingRuleService sysQcSamplingRuleService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysQcSamplingRule 
     * @return
     */
	@Operation(summary = "分页查询抽验规则管理列表" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingrule_view')" )
    public R getSysQcSamplingRulePage(Page page, SysQcSamplingRule sysQcSamplingRule) {
		SysQcSamplingRule queryQcSamplingRule = new SysQcSamplingRule();

		PopularUser user = SecurityUtils.getUser();
		queryQcSamplingRule.setTenantId(user.getTenantId().intValue());
		QueryWrapper wrapper = Wrappers.query(queryQcSamplingRule);

		if(!StringUtil.isEmpty(sysQcSamplingRule.getSamplingRuleName())){
			wrapper.like("sampling_rule_name",sysQcSamplingRule.getSamplingRuleName());
		}

		if (StringUtils.isNotBlank(sysQcSamplingRule.getEnabled())) {
			wrapper.eq("enabled", sysQcSamplingRule.getEnabled());
		}

        return R.ok(sysQcSamplingRuleService.page(page, wrapper));
    }


    /**
     * 通过id查询
     * @param samplingRuleId id
     * @return R
     */
	@Operation(summary = "通过id查询抽验规则管理" )
    @GetMapping("/{samplingRuleId}" )
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingrule_view')" )
    public R getById(@PathVariable("samplingRuleId" ) Integer samplingRuleId) {
        return R.ok(sysQcSamplingRuleService.getById(samplingRuleId));
    }

    /**
     * 新增
     * @param sysQcSamplingRule 
     * @return R
     */
	@Operation(summary = "新增抽验规则管理" )
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingrule_add')" )
    public R save(@RequestBody SysQcSamplingRule sysQcSamplingRule) {
        return R.ok(sysQcSamplingRuleService.saveInfo(sysQcSamplingRule));
    }

    /**
     * 修改
     * @param sysQcSamplingRule 
     * @return R
     */
	@Operation(summary = "修改抽验规则管理" )
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingrule_edit')" )
    public R updateById(@RequestBody SysQcSamplingRule sysQcSamplingRule) {
        return R.ok(sysQcSamplingRuleService.updateSysQcSamplingRule(sysQcSamplingRule));
    }

    /**
     * 通过id删除
     * @param samplingRuleId id
     * @return R
     */
 	@Operation(summary = "通过id删除抽验规则管理" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{samplingRuleId}" )
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingrule_del')" )
    public R removeById(@PathVariable Integer samplingRuleId) {
        return R.ok(sysQcSamplingRuleService.removeById(samplingRuleId));
    }

	/**
	 * 获取${tableComment}的id和名称-用于下拉选择
	 * 可选代码，如果不需要可以删掉
	 * @param nameOrId
	 * @return R
	 */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "获取抽验规则的id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
		SFunction<SysQcSamplingRule, Object> getName = SysQcSamplingRule::getSamplingRuleName;
		SFunction<SysQcSamplingRule, Object> getId = SysQcSamplingRule::getSamplingRuleId;
		LambdaQueryChainWrapper<SysQcSamplingRule> wrapper = sysQcSamplingRuleService.lambdaQuery();
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq(SysQcSamplingRule::getTenantId,user.getTenantId());
		wrapper.last("limit 100");
		if(null != nameOrId){
			wrapper.like(getName, nameOrId);
			wrapper.or().eq(getId, nameOrId);
		}
		wrapper.select(getName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));

	}




    /**
     * 导出excel 表格
     * @param sysQcSamplingRule 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel表格" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_sysqcsamplingrule_export')" )
    public List<SysQcSamplingRule> export(SysQcSamplingRule sysQcSamplingRule) {
        return sysQcSamplingRuleService.list(Wrappers.query(sysQcSamplingRule));
    }
}
