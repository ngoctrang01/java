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
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRuleType;
import cn.populartech.popular.mom.service.SysRuleTypeService;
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
 * @date 2023-03-21 15:48:04
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysruletype" )
@Tag(description = "sysruletype", name = "管理")
public class SysRuleTypeController {

    private final  SysRuleTypeService sysRuleTypeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleType 
     * @return
     */
    @GetMapping("/page" )
	@Inner(value = false)
    public R getSysRuleTypePage(Page page, SysRuleType sysRuleType) {
		SysRuleType ruleType = new  SysRuleType();
		if(!StringUtil.isEmpty(sysRuleType.getEnabled())){
			ruleType.setEnabled(sysRuleType.getEnabled());
		}
		PopularUser user = SecurityUtils.getUser();
		if(null != user){
			ruleType.setTenantId(user.getTenantId());
		}
		QueryWrapper ruleNameQueryWrapper = Wrappers.query(ruleType);
		if(!StringUtil.isEmpty(sysRuleType.getTypeName())){
			ruleNameQueryWrapper.like("type_name",sysRuleType.getTypeName());
		}

		if(!StringUtil.isEmpty(sysRuleType.getTypeCode())){
			ruleNameQueryWrapper.like("type_code",sysRuleType.getTypeCode());
		}
		ruleNameQueryWrapper.orderByDesc("CRETAE_TIME");
        return R.ok(sysRuleTypeService.page(page, ruleNameQueryWrapper));
    }


    /**
     * 通过id查询
     * @param typeId id
     * @return R
     */
    @GetMapping("/{typeId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysruletype_view')" )
    public R getById(@PathVariable("typeId" ) Integer typeId) {
        return R.ok(sysRuleTypeService.getById(typeId));
    }

    /**
     * 新增
     * @param sysRuleType 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysruletype_add')" )
    public R save(@RequestBody SysRuleType sysRuleType) {
        return R.ok(sysRuleTypeService.saveInfo(sysRuleType));
    }

    /**
     * 修改
     * @param sysRuleType 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysruletype_edit')" )
    public R updateById(@RequestBody SysRuleType sysRuleType) {
        return R.ok(sysRuleTypeService.updateInfo(sysRuleType));
    }

    /**
     * 通过id删除
     * @param typeId id
     * @return R
     */
	/**
	 * 通过id删除${tableComment}
	 * @param ids typeId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysruletype_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysRuleTypeService.removeBatchByIds(CollUtil.toList(ids)));
	}



    /**
     * 导出excel 表格
     * @param sysRuleType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysruletype_export')" )
    public List<SysRuleType> export(SysRuleType sysRuleType) {
        return sysRuleTypeService.list(Wrappers.query(sysRuleType));
    }


	@GetMapping("/getRuleTypeList" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getRuleTypeList(@RequestParam("typeId") Object typeId) {
		PopularUser user = SecurityUtils.getUser();
		SysRuleType query = new SysRuleType();
		query.setEnabled("Y");
		query.setTenantId(user.getTenantId());
		QueryWrapper<SysRuleType> wrapper = Wrappers.query(query);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != typeId){
			wrapper.like("type_name",typeId);
			wrapper.or().eq("type_id",typeId);
		}
		wrapper.eq("enabled","Y");
		return sysRuleTypeService.list(wrapper);
	}


	@GetMapping("/getRuleTypeInfo" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getRuleTypeInfo() {
		return sysRuleTypeService.getRuleTypeInfo();
	}





}
