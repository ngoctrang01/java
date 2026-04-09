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
import cn.populartech.popular.mom.dto.RuleParamDto;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRuleName;
import cn.populartech.popular.mom.service.SysRuleNameService;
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
 * @date 2023-03-16 10:30:09
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysrulename" )
@Tag(description = "sysrulename", name = "管理")
public class SysRuleNameController {

    private final  SysRuleNameService sysRuleNameService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleName 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulename_view')" )
    public R getSysRuleNamePage(Page page, SysRuleName sysRuleName) {
//		SysRuleName ruleName = new  SysRuleName();
//		if(!StringUtil.isEmpty(sysRuleName.getEnabled())){
//			ruleName.setEnabled(sysRuleName.getEnabled());
//		}
//		ruleName.setRuleType(sysRuleName.getRuleType());
//		PopularUser user = SecurityUtils.getUser();
//		ruleName.setTenantId(user.getTenantId().intValue());
//		QueryWrapper ruleNameQueryWrapper = Wrappers.query(ruleName);
//		if(!StringUtil.isEmpty(sysRuleName.getRuleName())){
//			ruleNameQueryWrapper.like("rule_name",sysRuleName.getRuleName());
//		}
        return R.ok(sysRuleNameService.getSysRuleNamePage(page, sysRuleName));
    }


    /**
     * 通过id查询
     * @param ruleId id
     * @return R
     */
    @GetMapping("/{ruleId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulename_view')" )
    public R getById(@PathVariable("ruleId" ) Integer ruleId) {
        return R.ok(sysRuleNameService.getById(ruleId));
    }

    /**
     * 新增
     * @param sysRuleName 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulename_add')" )
    public R save(@RequestBody SysRuleName sysRuleName) {
        return R.ok(sysRuleNameService.saveInfo(sysRuleName));
    }

    /**
     * 修改
     * @param sysRuleName 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulename_edit')" )
    public R updateById(@RequestBody SysRuleName sysRuleName) {
        return R.ok(sysRuleNameService.updateInfo(sysRuleName));
    }


	/**
	 * 通过id删除${tableComment}
	 * @param ids ruleId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysrulename_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysRuleNameService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysRuleName 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysrulename_export')" )
    public List<SysRuleName> export(SysRuleName sysRuleName) {
        return sysRuleNameService.list(Wrappers.query(sysRuleName));
    }

	@PostMapping("/savaRuleParam")
    public R savaRuleParam(@RequestBody RuleParamDto ruleParamDto){
		sysRuleNameService.savaRuleParam(ruleParamDto);
    	return  R.ok();
	}

	@GetMapping("/getFieldName")
	public List getFieldName(@RequestParam("fieldName") Object  fieldName){
		return sysRuleNameService.getFieldName(fieldName);
	}
	@GetMapping("/getFunctionFix")
	public List getFunctionFix(@RequestParam("fieldName") Object  fieldName){
    	return sysRuleNameService.getFunctionFix(String.valueOf(fieldName));
	}


	@GetMapping("/getRules")
	public R getRules(@RequestParam("roleId") int  roleId){
		return  R.ok(sysRuleNameService.getRules(roleId));
	}

	@GetMapping("/getRuleNameCodeByRuleId")
	public R getRuleNameCodeByRuleId(@RequestParam("roleId") int  roleId){
		return  R.ok(sysRuleNameService.getRuleNameCodeByRuleId(roleId));
	}
}
