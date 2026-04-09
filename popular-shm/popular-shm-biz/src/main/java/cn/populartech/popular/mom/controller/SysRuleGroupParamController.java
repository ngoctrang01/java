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

import cn.populartech.popular.mom.dto.GroupRuleParamDto;
import cn.populartech.popular.mom.entity.SysRuleType;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRuleGroupParam;
import cn.populartech.popular.mom.service.SysRuleGroupParamService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-22 14:49:05
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysrulegroupparam" )
@Tag(description = "sysrulegroupparam", name = "管理")
public class SysRuleGroupParamController {

    private final  SysRuleGroupParamService sysRuleGroupParamService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleGroupParam 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_view')" )
    public R getSysRuleGroupParamPage(Page page, SysRuleGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.page(page, Wrappers.query(sysRuleGroupParam)));
    }


    /**
     * 通过id查询
     * @param groupId id
     * @return R
     */
    @GetMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_view')" )
    public R getById(@PathVariable("groupId" ) Integer groupId) {
        return R.ok(sysRuleGroupParamService.getById(groupId));
    }

    /**
     * 新增
     * @param sysRuleGroupParam 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_add')" )
    public R save(@RequestBody SysRuleGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.save(sysRuleGroupParam));
    }

    /**
     * 修改
     * @param sysRuleGroupParam 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_edit')" )
    public R updateById(@RequestBody SysRuleGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.updateById(sysRuleGroupParam));
    }

    /**
     * 通过id删除
     * @param groupId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_del')" )
    public R removeById(@PathVariable Integer groupId) {
        return R.ok(sysRuleGroupParamService.removeById(groupId));
    }


    /**
     * 导出excel 表格
     * @param sysRuleGroupParam 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroupparam_export')" )
    public List<SysRuleGroupParam> export(SysRuleGroupParam sysRuleGroupParam) {
        return sysRuleGroupParamService.list(Wrappers.query(sysRuleGroupParam));
    }


	@PostMapping("/saveRuleParam")
    public R saveRuleParam(@RequestBody GroupRuleParamDto groupRuleParamDto){

    	return R.ok(sysRuleGroupParamService.saveRuleParam(groupRuleParamDto));
	}


	@GetMapping("/getRuleParam")
	public R getRuleParam(@RequestParam("groupId") long  groupId){

		return R.ok(sysRuleGroupParamService.getRuleParam(groupId));
	}


}
