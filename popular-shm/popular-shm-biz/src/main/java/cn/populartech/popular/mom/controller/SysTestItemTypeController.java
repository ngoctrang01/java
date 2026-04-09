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
import cn.populartech.popular.mom.entity.SysTestItem;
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
import cn.populartech.popular.mom.entity.SysTestItemType;
import cn.populartech.popular.mom.service.SysTestItemTypeService;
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
 * @date 2023-04-15 14:37:10
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/systestitemtype" )
@Tag(description = "品质资料-检验项目-大项", name = "品质资料-检验项目-大项")
public class SysTestItemTypeController {

    private final  SysTestItemTypeService sysTestItemTypeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysTestItemType 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('sys_testitemtype_view')" )
    public R getSysTestItemTypePage(Page page, SysTestItemType sysTestItemType) {
		SysTestItemType queryItemType = new SysTestItemType();
		PopularUser user = SecurityUtils.getUser();
		queryItemType.setTenantId(user.getTenantId().intValue());
		QueryWrapper queryWrapper = Wrappers.query(queryItemType);

		if (StringUtils.isNotBlank(sysTestItemType.getItemTypeName())) {
			queryWrapper.like("ITEM_TYPE_NAME", sysTestItemType.getItemTypeName());
		}

		if (StringUtils.isNotBlank(sysTestItemType.getItemTypeCode())) {
			queryWrapper.like("ITEM_TYPE_CODE", sysTestItemType.getItemTypeCode());
		}

		// enabled
		if (StringUtils.isNotBlank(sysTestItemType.getEnabled())) {
			queryWrapper.eq("ENABLED", sysTestItemType.getEnabled());
		}

        return R.ok(sysTestItemTypeService.page(page, queryWrapper));
    }


    /**
     * 通过id查询
     * @param itemTypeId id
     * @return R
     */
    @GetMapping("/{itemTypeId}" )
    @PreAuthorize("@pms.hasPermission('generator_systestitemtype_view')" )
    public R getById(@PathVariable("itemTypeId" ) Integer itemTypeId) {
        return R.ok(sysTestItemTypeService.getById(itemTypeId));
    }

    /**
     * 新增
     * @param sysTestItemType 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping("/saveInfo" )
    @PreAuthorize("@pms.hasPermission('sys_testitemtype_add')" )
    public R save(@RequestBody SysTestItemType sysTestItemType) throws Exception {
		if (StringUtils.isBlank(sysTestItemType.getItemTypeName())) {
			return R.ok(false,"请填写类型名称");
		}

		if (StringUtils.isBlank(sysTestItemType.getItemTypeCode())) {
			return R.ok(false,"请填写类型代码");
		} else {
			boolean ifTrue = WmsUtil.isContainChinese(sysTestItemType.getItemTypeCode());
			if (ifTrue) {
				return R.ok(false,"类型代码不能含有中文字符");
			}
		}

		if (StringUtils.isBlank(sysTestItemType.getEnabled())) {
			return R.ok(false,"请选择是否可用");
		}
		// 校验类型代码是否唯一(租户ID，类型代码)
		boolean isOnly = sysTestItemTypeService.fixTypeCodeOnly(SecurityUtils.getUser().getTenantId().intValue(), sysTestItemType.getItemTypeCode());
		if (isOnly) {
			return R.failed(false,"类型代码已存在");
		}
        return R.ok(sysTestItemTypeService.saveInfo(sysTestItemType));
    }

    /**
     * 修改
     * @param sysTestItemType 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping("/updateById")
    @PreAuthorize("@pms.hasPermission('sys_testitemtype_edit')" )
    public R updateById(@RequestBody SysTestItemType sysTestItemType) {
        return R.ok(sysTestItemTypeService.updateTestItemTypeById(sysTestItemType));
    }


	/**
	 * 获取检验项目-大项目的id和名称-用于下拉选择
	 * 可选代码，如果不需要可以删掉
	 * @param nameOrId
	 * @return R
	 */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "获取检验项目-大项目的id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入id或者名称") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
		SFunction<SysTestItemType, Object> getName = SysTestItemType::getItemTypeName;
		SFunction<SysTestItemType, Object> getId = SysTestItemType::getItemTypeId;
		LambdaQueryChainWrapper<SysTestItemType> wrapper = sysTestItemTypeService.lambdaQuery();
		wrapper.last("limit 100");
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq(SysTestItemType::getTenantId, user.getTenantId());
		wrapper.eq(SysTestItemType::getEnabled, "Y");
		wrapper.select(getName, getId);
		if(null != nameOrId){
			wrapper.like(getName,nameOrId);
			wrapper.or().eq(getId,nameOrId);
		}
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e), getId.apply(e))).collect(Collectors.toList()));
	}

    /**
     * 通过id删除
     * @param itemTypeId id
     * @return R
     */

    @SysLog("通过id删除" )
    @DeleteMapping("/{itemTypeId}" )
    @PreAuthorize("@pms.hasPermission('sys_testitemtype_del')" )
    public R removeById(@PathVariable Integer itemTypeId) {
        return R.ok(sysTestItemTypeService.removeItemtypeById(itemTypeId));
    }


    /**
     * 导出excel 表格
     * @param sysTestItemType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('generator_systestitemtype_export')" )
    public List<SysTestItemType> export(SysTestItemType sysTestItemType) {
        return sysTestItemTypeService.list(Wrappers.query(sysTestItemType));
    }
}
