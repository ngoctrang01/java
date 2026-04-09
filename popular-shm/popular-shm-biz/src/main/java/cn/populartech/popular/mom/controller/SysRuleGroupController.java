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
import cn.populartech.popular.mom.entity.SysRoute;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRuleGroup;
import cn.populartech.popular.mom.service.SysRuleGroupService;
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
 * @date 2023-03-22 14:48:03
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysrulegroup" )
@Tag(description = "sysrulegroup", name = "管理")
public class SysRuleGroupController {

    private final  SysRuleGroupService sysRuleGroupService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleGroup 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroup_view')" )
    public R getSysRuleGroupPage(Page page, SysRuleGroup sysRuleGroup) {
		SysRuleGroup ruleGroup = new  SysRuleGroup();

		PopularUser user = SecurityUtils.getUser();
		ruleGroup.setTenantId(user.getTenantId());
		ruleGroup.setEnabled(sysRuleGroup.getEnabled());
		QueryWrapper ruleGroupQueryWrapper = Wrappers.query(ruleGroup);

		if(!StringUtil.isEmpty(sysRuleGroup.getGroupName())){
			ruleGroupQueryWrapper.like("group_name",sysRuleGroup.getGroupName());
		}
        ruleGroupQueryWrapper.orderByDesc("create_time");
        return R.ok(sysRuleGroupService.page(page, ruleGroupQueryWrapper));
    }


    /**
     * 通过id查询
     * @param groupId id
     * @return R
     */
    @GetMapping("/{groupId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroup_view')" )
    public R getById(@PathVariable("groupId" ) Integer groupId) {
        return R.ok(sysRuleGroupService.getById(groupId));
    }

    /**
     * 新增
     * @param sysRuleGroup 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroup_add')" )
    public R save(@RequestBody SysRuleGroup sysRuleGroup) {
        return R.ok(sysRuleGroupService.saveInfo(sysRuleGroup));
    }

    /**
     * 修改
     * @param sysRuleGroup 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroup_edit')" )
    public R updateById(@RequestBody SysRuleGroup sysRuleGroup) {
        return R.ok(sysRuleGroupService.updateInfo(sysRuleGroup));
    }

	/**
	 * 通过id删除${tableComment}
	 * @param ids groupId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysrulegroup_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysRuleGroupService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysRuleGroup 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysrulegroup_export')" )
    public List<SysRuleGroup> export(SysRuleGroup sysRuleGroup) {
        return sysRuleGroupService.list(Wrappers.query(sysRuleGroup));
    }


	@GetMapping("/getRuleGroupList")
	public List getRuleGroupList(@RequestParam("groupId") Object groupId) {
		PopularUser user = SecurityUtils.getUser();
		SysRuleGroup sysRuleGroup = new SysRuleGroup();
		sysRuleGroup.setEnabled("Y");
		sysRuleGroup.setTenantId(user.getTenantId());
		QueryWrapper<SysRuleGroup> wrapper = Wrappers.query(sysRuleGroup);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != groupId){
			wrapper.like("group_name",groupId);
		}
		list.addAll(sysRuleGroupService.listMaps(wrapper));
		return list;
	}
}
