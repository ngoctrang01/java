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
import cn.populartech.popular.mom.entity.SysOperateType;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRuleField;
import cn.populartech.popular.mom.service.SysRuleFieldService;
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
 * @date 2023-03-18 22:18:02
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysrulefield" )
@Tag(description = "sysrulefield", name = "管理")
public class SysRuleFieldController {

    private final  SysRuleFieldService sysRuleFieldService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRuleField 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_view')" )
    public R getSysRuleFieldPage(Page page, SysRuleField sysRuleField) {
        return R.ok(sysRuleFieldService.page(page, Wrappers.query(sysRuleField)));
    }


    /**
     * 通过id查询
     * @param fieldName id
     * @return R
     */
    @GetMapping("/{fieldName}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_view')" )
    public R getById(@PathVariable("fieldName" ) String fieldName) {
        return R.ok(sysRuleFieldService.getById(fieldName));
    }

    /**
     * 新增
     * @param sysRuleField 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_add')" )
    public R save(@RequestBody SysRuleField sysRuleField) {
        return R.ok(sysRuleFieldService.save(sysRuleField));
    }

    /**
     * 修改
     * @param sysRuleField 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_edit')" )
    public R updateById(@RequestBody SysRuleField sysRuleField) {
        return R.ok(sysRuleFieldService.updateById(sysRuleField));
    }

    /**
     * 通过id删除
     * @param fieldName id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{fieldName}" )
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_del')" )
    public R removeById(@PathVariable String fieldName) {
        return R.ok(sysRuleFieldService.removeById(fieldName));
    }


    /**
     * 导出excel 表格
     * @param sysRuleField 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysrulefield_export')" )
    public List<SysRuleField> export(SysRuleField sysRuleField) {
        return sysRuleFieldService.list(Wrappers.query(sysRuleField));
    }


}
