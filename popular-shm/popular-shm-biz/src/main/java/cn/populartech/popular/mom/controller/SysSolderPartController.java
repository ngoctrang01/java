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

import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysSolderPart;
import cn.populartech.popular.mom.service.SysSolderPartService;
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
 * @date 2023-04-10 10:05:32
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/syssolderpart" )
@Tag(description = "syssolderpart", name = "管理")
public class SysSolderPartController {

    private final  SysSolderPartService sysSolderPartService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysSolderPart 
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_view')" )
    public R getSysSolderPartPage(Page page, SysSolderPart sysSolderPart) {
        return R.ok(sysSolderPartService.page(page, Wrappers.query(sysSolderPart)));
    }


    /**
     * 通过id查询
     * @param spId id
     * @return R
     */
    @GetMapping("/{spId}" )
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_view')" )
    public R getById(@PathVariable("spId" ) Integer spId) {
        return R.ok(sysSolderPartService.getById(spId));
    }

    /**
     * 新增
     * @param sysSolderPart 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_add')" )
    public R save(@RequestBody SysSolderPart sysSolderPart) {
        return R.ok(sysSolderPartService.saveInfo(sysSolderPart));
    }

    /**
     * 修改
     * @param sysSolderPart 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_edit')" )
    public R updateById(@RequestBody SysSolderPart sysSolderPart) {
        return R.ok(sysSolderPartService.updateInfo(sysSolderPart));
    }

    /**
     * 通过id删除
     * @param spId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{spId}" )
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_del')" )
    public R removeById(@PathVariable Integer spId) {
        return R.ok(sysSolderPartService.removeById(spId));
    }


    /**
     * 导出excel 表格
     * @param sysSolderPart 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_syssolderpart_export')" )
    public List<SysSolderPart> export(SysSolderPart sysSolderPart) {
        return sysSolderPartService.list(Wrappers.query(sysSolderPart));
    }
}
