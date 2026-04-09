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

import cn.populartech.popular.mom.entity.SysCustomer;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysBomInfo;
import cn.populartech.popular.mom.service.SysBomInfoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-07 17:51:33
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysbominfo" )
@Tag(description = "sysbominfo", name = "管理")
public class SysBomInfoController {

    private final  SysBomInfoService sysBomInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysBomInfo 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_view')" )
    public Map getSysBomInfoPage(Page page, SysBomInfo sysBomInfo) {
        return sysBomInfoService.getSysBomInfoPage(page, sysBomInfo);
    }


    /**
     * 通过id查询
     * @param bomId id
     * @return R
     */
    @GetMapping("/{bomId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_view')" )
    public R getById(@PathVariable("bomId" ) Integer bomId) {
        return R.ok(sysBomInfoService.getById(bomId));
    }

    /**
     * 新增
     * @param sysBomInfo 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_add')" )
    public R save(@RequestBody SysBomInfo sysBomInfo) {
        boolean flag = sysBomInfoService.saveInfo(sysBomInfo);
        if(flag){
			return R.ok();
		}else{
        	return R.failed("添加的子料号已存在");
		}

    }

    /**
     * 修改
     * @param sysBomInfo 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_edit')" )
    public R updateById(@RequestBody SysBomInfo sysBomInfo) {
        return R.ok(sysBomInfoService.sysBomInfo(sysBomInfo));
    }

    /**
     * 通过id删除
     * @param bomId id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{bomId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_del')" )
    public R removeById(@PathVariable Integer bomId) {
        return R.ok(sysBomInfoService.removeById(bomId));
    }


    /**
     * 导出excel 表格
     * @param sysBomInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysbominfo_export')" )
    public List<SysBomInfo> export(SysBomInfo sysBomInfo) {
        return sysBomInfoService.list(Wrappers.query(sysBomInfo));
    }



	@GetMapping("/getBomInfoByGroupId" )
	public List getBomInfoByGroupId(SysBomInfo sysBomInfo) {
		return sysBomInfoService.getBomInfoByGroupId( sysBomInfo);
	}


	@PostMapping("/delObjsInfo")
	@PreAuthorize("@pms.hasPermission('mom_sysbominfo_add')" )
	public R delObjsInfo(@RequestBody JSONObject object) {

		SysBomInfo where = new SysBomInfo();
		where.setBomId(object.getInteger("bomId"));
		where.setItemPartId(object.getInteger("itemPartId"));
		QueryWrapper<SysBomInfo> queryWrapper = Wrappers.query(where);
		sysBomInfoService.remove(queryWrapper);
		return R.ok();
	}
}
