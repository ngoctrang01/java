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
import cn.populartech.popular.mom.dto.SysStencilDto;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysStencil;
import cn.populartech.popular.mom.service.SysStencilService;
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
 * @date 2023-01-12 14:45:12
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysstencil" )
@Tag(description = "sysstencil", name = "管理")
public class SysStencilController {

    private final  SysStencilService sysStencilService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysStencil 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysstencil_view')" )
    public R getSysStencilPage(Page page, SysStencil sysStencil) {
		SysStencil stencil = new  SysStencil();
		if(!StringUtil.isEmpty(sysStencil.getEnabled())){
			stencil.setEnabled(sysStencil.getEnabled());
		}
		PopularUser user = SecurityUtils.getUser();
		stencil.setTenantId(user.getTenantId().intValue());
		QueryWrapper sysStencilQueryWrapper = Wrappers.query(stencil);
		if(!StringUtil.isEmpty(sysStencil.getStencilCode()) ){
			sysStencilQueryWrapper.like("stencil_code",sysStencil.getStencilCode());
		}
        return R.ok(sysStencilService.page(page, sysStencilQueryWrapper));
    }


    /**
     * 通过id查询
     * @param stencilId id
     * @return R
     */
    @GetMapping("/{stencilId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysstencil_view')" )
    public R getById(@PathVariable("stencilId" ) Integer stencilId) {
        return R.ok(sysStencilService.getById(stencilId));
    }

    /**
     * 新增
     * @param sysStencil 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstencil_add')" )
    public R save(@RequestBody SysStencil sysStencil) {
        return sysStencilService.saveStencil(sysStencil);
    }

    /**
     * 修改
     * @param sysStencil 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysstencil_edit')" )
    public R updateById(@RequestBody SysStencilDto sysStencil) {
        return sysStencilService.updateStencil(sysStencil);
    }


	/**
	 * 通过id删除${tableComment}
	 * @param ids stencilId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysstencil_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysStencilService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysStencil 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysstencil_export')" )
    public List<SysStencil> export(SysStencil sysStencil) {
        return sysStencilService.list(Wrappers.query(sysStencil));
    }
}
