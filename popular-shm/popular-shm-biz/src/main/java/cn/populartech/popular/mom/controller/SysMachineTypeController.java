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

import cn.hutool.core.util.StrUtil;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.util.CheckRecordExist;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysMachineTypeEntity;
import cn.populartech.popular.mom.service.SysMachineTypeService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Parameter;

import javax.validation.Valid;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * ${tableComment}
 *
 * @author jiangchao
 * @date 2023-05-18 14:30:02
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysmachinetype" )
@Tag(description = "${tableComment}管理" , name = "${tableComment}" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysMachineTypeController {

    private final  SysMachineTypeService sysMachineTypeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysMachineType ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_view')" )
    public R<Page<SysMachineTypeEntity>> getsysMachineTypePage(Page page, SysMachineTypeEntity sysMachineType) {
		PopularUser user = SecurityUtils.getUser();
        LambdaQueryWrapper<SysMachineTypeEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.like(StrUtil.isNotBlank(sysMachineType.getMachineTypeName()),SysMachineTypeEntity::getMachineTypeName,sysMachineType.getMachineTypeName());
		wrapper.eq(StrUtil.isNotBlank(sysMachineType.getEnabled()),SysMachineTypeEntity::getEnabled,sysMachineType.getEnabled());
		wrapper.eq(true,SysMachineTypeEntity::getTenantId,user.getTenantId().intValue());
        return R.ok(sysMachineTypeService.page(page, wrapper));
    }


    /**
     * 通过id查询${tableComment}
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_view')" )
    public R<SysMachineTypeEntity> getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysMachineTypeService.getById(id));
    }

    /**
     * 新增${tableComment}
     * @param sysMachineType ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_add')" )
    public R<Boolean> save(@Valid @RequestBody SysMachineTypeEntity sysMachineType) {
        check(sysMachineType);
        return R.ok(sysMachineTypeService.saveInfo(sysMachineType));
    }

    /**
     * 修改${tableComment}
     * @param sysMachineType ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody SysMachineTypeEntity sysMachineType) {
        checkId(sysMachineType);
        check(sysMachineType);
        return R.ok(sysMachineTypeService.updateInfo(sysMachineType));
    }

    private void checkId(SysMachineTypeEntity sysMachineType) {
	CheckRecordExist.check(sysMachineType,
			SysMachineTypeEntity::getMachineTypeId,
			sysMachineTypeService::getById);
    }

    private void check(SysMachineTypeEntity sysMachineType) {
        // TODO 添加校验逻辑
		SysMachineTypeEntity where = new SysMachineTypeEntity();
		where.setMachineTypeName(sysMachineType.getMachineTypeName());
		QueryWrapper<SysMachineTypeEntity> queryWrapper = Wrappers.query(where);
		List<SysMachineTypeEntity> list = sysMachineTypeService.list(queryWrapper);
		if (null != list && list.size() > 0){
			throw new CheckedException("该机台类型已存在，请检查！");
		}
    }


    /**
     * 通过id删除${tableComment}
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(sysMachineTypeService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 获取${tableComment}的id和名称-用于下拉选择
     * 可选代码，如果不需要可以删掉
     * @param nameOrId
     * @return R
     */
	@GetMapping("/getMachineTypeList")
	public List getMachineTypeList(@RequestParam("machineTypeId") Object machineTypeId) {
		PopularUser user = SecurityUtils.getUser();
		SysMachineTypeEntity machineType = new SysMachineTypeEntity();
		machineType.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysMachineTypeEntity> wrapper = Wrappers.query(machineType);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != machineTypeId){
			wrapper.like("MACHINE_TYPE_NAME",machineTypeId).or().eq("MACHINE_TYPE_ID",machineTypeId);
		}
		list.addAll(sysMachineTypeService.listMaps(wrapper));
		return list;
	}


    /**
     * 导出excel 表格
     * @param sysMachineType 查询条件
     * @return excel 文件流
     */
    @Operation(summary = "导出${tableComment}" , description = "导出${tableComment}" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysmachinetype_export')" )
    public List<SysMachineTypeEntity> export(SysMachineTypeEntity sysMachineType) {
        return sysMachineTypeService.list(Wrappers.query(sysMachineType));
    }
}