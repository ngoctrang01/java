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

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.dto.GroupRuleParamDto;
import cn.populartech.popular.mom.dto.GroupTemplateParamDto;
import cn.populartech.popular.mom.entity.SysRuleGroupParam;
import cn.populartech.popular.mom.entity.SysTemplateGroupParam;
import cn.populartech.popular.mom.mapper.SysBarcodeSqlMapper;
import cn.populartech.popular.mom.service.SysRuleGroupParamService;
import cn.populartech.popular.mom.service.SysTemplateGroupParamService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-22 14:49:05
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/systemplategroupparam" )
@Tag(description = "systemplategroupparam", name = "管理")
public class SysTemplateGroupParamController {

    private final SysTemplateGroupParamService sysRuleGroupParamService;
	private final SysBarcodeSqlMapper sysBarcodeSqlMapper;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleGroupParam 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_view')" )
    public R getSysRuleGroupParamPage(Page page, SysTemplateGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.page(page, Wrappers.query(sysRuleGroupParam)));
    }


    /**
     * 通过id查询
     * @param groupId id
     * @return R
     */
    @GetMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_view')" )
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
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_add')" )
    public R save(@RequestBody SysTemplateGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.save(sysRuleGroupParam));
    }

    /**
     * 修改
     * @param sysRuleGroupParam 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_edit')" )
    public R updateById(@RequestBody SysTemplateGroupParam sysRuleGroupParam) {
        return R.ok(sysRuleGroupParamService.updateById(sysRuleGroupParam));
    }

    /**
     * 通过id删除
     * @param groupId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_del')" )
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
    @PreAuthorize("@pms.hasPermission('popular_sysTemplateGroup_export')" )
    public List<SysTemplateGroupParam> export(SysTemplateGroupParam sysRuleGroupParam) {
        return sysRuleGroupParamService.list(Wrappers.query(sysRuleGroupParam));
    }


	@PostMapping("/saveRuleParam")
    public R saveRuleParam(@RequestBody GroupTemplateParamDto groupRuleParamDto){

    	return R.ok(sysRuleGroupParamService.saveRuleParam(groupRuleParamDto));
	}


	@GetMapping("/getRuleParam")
	public R getRuleParam(@RequestParam("groupId") int  groupId){
		return R.ok(sysRuleGroupParamService.getRuleParam(groupId));
	}

	@GetMapping("/getRuleNameCodeByRuleId")
	public R getRuleNameCodeByRuleId(@RequestParam("roleId") String  groupId){


		return R.ok(sysBarcodeSqlMapper.selectById(groupId));
	}

}
