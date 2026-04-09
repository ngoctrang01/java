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
import cn.populartech.popular.mom.util.CheckRecordExist;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysStencilPartnoEntity;
import cn.populartech.popular.mom.service.SysStencilPartnoService;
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

import java.util.List;
import java.util.stream.Collectors;


/**
 * ${tableComment}
 *
 * @author pig
 * @date 2023-06-13 19:44:51
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysstencilpartno" )
@Tag(description = "${tableComment}管理" , name = "${tableComment}" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysStencilPartnoController {

    private final  SysStencilPartnoService sysStencilPartnoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysStencilPartno ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_view')" )
    public R<Page<SysStencilPartnoEntity>> getsysStencilPartnoPage(Page page, SysStencilPartnoEntity sysStencilPartno) {
      //  LambdaQueryWrapper<SysStencilPartnoEntity> wrapper = Wrappers.lambdaQuery();
	//	QueryWrapper wrapper = Wrappers.query(sysStencilPartno);
        return R.ok(sysStencilPartnoService.getsysStencilPartnoPage(page, sysStencilPartno));
    }


    /**
     * 通过id查询${tableComment}
     * @param stencilPartId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{stencilPartId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_view')" )
    public R<SysStencilPartnoEntity> getById(@PathVariable("stencilPartId" ) Integer stencilPartId) {
        return R.ok(sysStencilPartnoService.getById(stencilPartId));
    }

    /**
     * 新增${tableComment}
     * @param sysStencilPartno ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_add')" )
    public R<Boolean> save(@Valid @RequestBody SysStencilPartnoEntity sysStencilPartno) {
        check(sysStencilPartno);
        return sysStencilPartnoService.saveInfo(sysStencilPartno);
    }

    /**
     * 修改${tableComment}
     * @param sysStencilPartno ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody SysStencilPartnoEntity sysStencilPartno) {
        checkId(sysStencilPartno);
        check(sysStencilPartno);
        return R.ok(sysStencilPartnoService.updateInfo(sysStencilPartno));
    }

    private void checkId(SysStencilPartnoEntity sysStencilPartno) {
	CheckRecordExist.check(sysStencilPartno,
			SysStencilPartnoEntity::getStencilPartId,
			sysStencilPartnoService::getById);
    }

    private void check(SysStencilPartnoEntity sysStencilPartno) {
        // TODO 添加校验逻辑
    }


    /**
     * 通过id删除${tableComment}
     * @param ids stencilPartId列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(sysStencilPartnoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 获取${tableComment}的id和名称-用于下拉选择
     * 可选代码，如果不需要可以删掉
     * @param nameOrId
     * @return R
     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取${tableComment}的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<SysStencilPartnoEntity, Object> getName = SysStencilPartnoEntity::getName;
//		SFunction<SysStencilPartnoEntity, Object> getId = SysStencilPartnoEntity::getStencilId;
//		LambdaQueryChainWrapper<SysStencilPartnoEntity> wrapper = sysStencilPartnoService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}


    /**
     * 导出excel 表格
     * @param sysStencilPartno 查询条件
     * @return excel 文件流
     */
    @Operation(summary = "导出${tableComment}" , description = "导出${tableComment}" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysstencilpartno_export')" )
    public List<SysStencilPartnoEntity> export(SysStencilPartnoEntity sysStencilPartno) {
        return sysStencilPartnoService.list(Wrappers.query(sysStencilPartno));
    }
}