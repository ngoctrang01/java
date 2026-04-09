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
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.dto.SysPartDto;
import cn.populartech.popular.mom.entity.SysPart;
import cn.populartech.popular.mom.service.SysPartService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-28 15:53:01
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/syspart" )
@Tag(description = "料号管理", name = "料号管理")
public class SysPartController {

    private final SysPartService sysPartService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPart 
     * @return
     */
	@Operation(summary = "分页查询")
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_syspart_view')" )
    public R getSysPartPage(Page page, SysPartDto sysPart) {
        return R.ok(sysPartService.getAllPartByPage(page,sysPart));
    }


    /**
     * 通过id查询
     * @param partId id
     * @return R
     */
	@Operation(summary = "通过id查询")
    @GetMapping("/{partId}" )
    @PreAuthorize("@pms.hasPermission('mom_syspart_view')" )
    public R getById(@PathVariable("partId" ) Integer partId) {
        return R.ok(sysPartService.getInfoById(partId));
    }

    /**
     * 新增
     * @param sysPart 
     * @return R
     */
	@Operation(summary = "新增")
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_syspart_add')" )
    public R save(@RequestBody SysPartDto sysPart) {
		boolean flag = sysPartService.savePart(sysPart);
		if(flag){
			return R.ok();
		}else{
			return R.failed("添加的料号已存在");
		}
		//return R.ok(sysPartService.savePart(sysPart));
    }

    /**
     * 修改
     * @param sysPart 
     * @return R
     */
	@Operation(summary = "修改")
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_syspart_edit')" )
    public R updateById(@RequestBody SysPartDto sysPart) {
        return R.ok(sysPartService.updatePart(sysPart));
    }

	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_syspart_del')" )
	public R removeById(@RequestBody Integer[] ids) {
		return R.ok(sysPartService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysPart 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_syspart_export')" )
    public List<SysPart> export(SysPart sysPart) {
        return sysPartService.list(Wrappers.query(sysPart));
    }


	@Operation(summary = "根据料号或者料号id获取料号列表")
	@GetMapping("/getPartList" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getPartList(@RequestParam(value = "itemPartId",required = false) Object itemPartId) {
		QueryWrapper<SysPart> wrapper = new QueryWrapper<>();
		PopularUser user = SecurityUtils.getUser();
		List<Map<String, Object>> list = new ArrayList<>();
		wrapper.eq("tenant_id",user.getTenantId());
		if(null != itemPartId){
			wrapper.like("part_desc",itemPartId);
			wrapper.or().eq("part_no",itemPartId);
		}
		list.addAll(sysPartService.listMaps(wrapper));
		return list;
	}

	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_syspart_import')")
	public R importPart(@RequestExcel List<SysPartVO> excelVOList, BindingResult bindingResult) {
		return sysPartService.importPart(excelVOList, bindingResult);
	}
}
