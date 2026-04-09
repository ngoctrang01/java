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

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysSolderSetup;
import cn.populartech.popular.mom.service.SysSolderSetupService;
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
 * @date 2023-04-10 16:46:43
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/syssoldersetup" )

@Tag(description = "syssoldersetup", name = "管理")
public class SysSolderSetupController {

    private final  SysSolderSetupService sysSolderSetupService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysSolderSetup 
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_view')" )
    public R getSysSolderSetupPage(Page page, SysSolderSetup sysSolderSetup) {
        return R.ok(sysSolderSetupService.page(page, Wrappers.query(sysSolderSetup)));
    }


    /**
     * 通过id查询
     * @param steupId id
     * @return R
     */

    @GetMapping("/{steupId}" )
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_view')" )
    public R getById(@PathVariable("steupId" ) Integer steupId) {
        return R.ok(sysSolderSetupService.getById(steupId));
    }

    /**
     * 新增
     * @param sysSolderSetup 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_add')" )
    public R save(@RequestBody SysSolderSetup sysSolderSetup) {
        return R.ok(sysSolderSetupService.save(sysSolderSetup));
    }

    /**
     * 修改
     * @param sysSolderSetup 
     * @return R
     */

    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_edit')" )
    public R updateById(@RequestBody SysSolderSetup sysSolderSetup) {
        return R.ok(sysSolderSetupService.updateById(sysSolderSetup));
    }

    /**
     * 通过id删除
     * @param steupId id
     * @return R
     */

    @SysLog("通过id删除" )
    @DeleteMapping("/{steupId}" )
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_del')" )
    public R removeById(@PathVariable Integer steupId) {
        return R.ok(sysSolderSetupService.removeById(steupId));
    }


    /**
     * 导出excel 表格
     * @param sysSolderSetup 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_syssoldersetup_export')" )
    public List<SysSolderSetup> export(SysSolderSetup sysSolderSetup) {
        return sysSolderSetupService.list(Wrappers.query(sysSolderSetup));
    }
}
