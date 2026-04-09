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
import cn.populartech.popular.mom.enums.SelectOption;
import cn.populartech.popular.mom.util.WmsUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysTestItem;
import cn.populartech.popular.mom.service.SysTestItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
 * @date 2023-04-15 14:36:58
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/systestitem" )

@Tag(description = "品质资料-检验项目-小项目", name = "品质资料-检验项目-小项目")
public class SysTestItemController {

    private final  SysTestItemService sysTestItemService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysTestItem 
     * @return
     */
	@Operation(summary = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_testitem_view')" )
    public R getSysTestItemPage(Page page, SysTestItem sysTestItem) {
		SysTestItem queryTestItem = new SysTestItem();
		PopularUser user = SecurityUtils.getUser();
		queryTestItem.setTenantId(user.getTenantId().intValue());

		if (StringUtils.isNotBlank(sysTestItem.getEnabled())) {
			queryTestItem.setEnabled(sysTestItem.getEnabled());
		}

		if (null != sysTestItem.getItemTypeId()) {
			queryTestItem.setItemTypeId(sysTestItem.getItemTypeId());
		}

		QueryWrapper queryWrapper = Wrappers.query(queryTestItem);

		if (StringUtils.isNotBlank(sysTestItem.getItemName())) {
			queryWrapper.like("ITEM_NAME", sysTestItem.getItemName());
		}

		if (StringUtils.isNotBlank(sysTestItem.getItemCode())) {
			queryWrapper.like("ITEM_CODE", sysTestItem.getItemCode());
		}
//		enabled
		if (StringUtils.isNotBlank(sysTestItem.getEnabled())) {
			queryWrapper.eq("ENABLED", sysTestItem.getEnabled());
		}

        return R.ok(sysTestItemService.page(page, queryWrapper));
    }


    /**
     * 通过id查询
     * @param itemTypeId id
     * @return R
     */
    @Operation(summary = "通过id查询" )
    @GetMapping("/{itemTypeId}" )
    @PreAuthorize("@pms.hasPermission('generator_systestitem_view')" )
    public R getById(@PathVariable("itemTypeId" ) Integer itemTypeId) {
        return R.ok(sysTestItemService.getById(itemTypeId));
    }

    /**
     * 新增
     * @param sysTestItem 
     * @return R
     */
	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping("/save")
    @PreAuthorize("@pms.hasPermission('sys_testitem_add')" )
    public R save(@RequestBody SysTestItem sysTestItem) throws Exception {
		if (null == sysTestItem.getItemTypeId()) {
			return R.ok(false,"请选择大项ID");
		}

    	if (StringUtils.isBlank(sysTestItem.getItemName())) {
			return R.ok(false,"请填写名称");
		}

		if (StringUtils.isBlank(sysTestItem.getItemCode())) {
			return R.ok(false,"请填写代码");
		}  else {
			boolean ifTrue = WmsUtil.isContainChinese(sysTestItem.getItemCode());
			if (ifTrue) {
				return R.ok(false,"代码不能含有中文字符");
			}
		}

		if (StringUtils.isBlank(sysTestItem.getEnabled())) {
			return R.ok(false,"请选择是否可用");
		}

		PopularUser user = SecurityUtils.getUser();
		// 校验代码是否唯一(租户ID，大项ID，代码)
		boolean isOnly = sysTestItemService.fixTypeCodeOnly(user.getTenantId().intValue(),sysTestItem.getItemTypeId(),sysTestItem.getItemCode());
		if (isOnly) {
			return R.failed(false,"代码已存在");
		}
		sysTestItem.setTenantId(user.getTenantId().intValue());
		sysTestItem.setCreateUserid(user.getId().intValue());
        return R.ok(sysTestItemService.saveInfo(sysTestItem));
    }

    /**
     * 修改
     * @param sysTestItem 
     * @return R
     */
	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping("updateById")
    @PreAuthorize("@pms.hasPermission('sys_testitem_edit')" )
    public R updateById(@RequestBody SysTestItem sysTestItem) {
        return R.ok(sysTestItemService.updateById(sysTestItem));
    }

	/**
	 * 获取检验项目-小项目的id和名称-用于下拉选择
	 * 可选代码，如果不需要可以删掉
	 * @param nameOrId
	 * @return R
	 */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "获取检验项目-小项目的id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(
			@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrderId,
			@Parameter(description = "大项ID") @RequestParam(value = "itemTypeId") Integer itemTypeId, @RequestParam(required = false) String enabled) {
		SFunction<SysTestItem, Object> getName = SysTestItem::getItemName;
		SFunction<SysTestItem, Object> getId = SysTestItem::getItemId;
		LambdaQueryChainWrapper<SysTestItem> wrapper = sysTestItemService.lambdaQuery();
		wrapper.last("limit 100");
		if(null != nameOrderId){
			wrapper.like(getName,nameOrderId);
			wrapper.or().eq(getId,nameOrderId);
		}
		if (null != itemTypeId) {
			wrapper.eq(SysTestItem::getItemTypeId,itemTypeId);
		}

		if (StringUtils.isNotBlank(enabled)) {
			wrapper.eq(SysTestItem::getEnabled, enabled);
		}
		wrapper.select(getName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));

	}

    /**
     * 通过id删除
     * @param itemTypeId id
     * @return R
     */
	@Operation(summary = "通过id删除" )
    @SysLog("通过id删除" )
    @DeleteMapping("/{itemTypeId}" )
    @PreAuthorize("@pms.hasPermission('sys_testitem_del')" )
    public R removeById(@PathVariable Integer itemTypeId) {
        return R.ok(sysTestItemService.removeById(itemTypeId));
    }


    /**
     * 导出excel 表格
     * @param sysTestItem 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel 表格" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_systestitem_export')" )
    public List<SysTestItem> export(SysTestItem sysTestItem) {
        return sysTestItemService.list(Wrappers.query(sysTestItem));
    }
}
