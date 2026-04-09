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
import cn.populartech.popular.mom.entity.SysTemplateDetailEntity;
import cn.populartech.popular.mom.service.SysTemplateDetailService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysTemplet;
import cn.populartech.popular.mom.service.SysTempletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-03-16 11:03:15
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/systemplet" )
@Tag(description = "systemplet", name = "管理")
public class SysTempletController {

    private final  SysTempletService sysTempletService;

	private final SysTemplateDetailService templateDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysTemplet 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_systemplet_view')" )
    public R getSysTempletPage(Page page, SysTemplet sysTemplet) {
        return R.ok(sysTempletService.getSysTempletPage(page, sysTemplet));
    }


    /**
     * 通过id查询
     * @param templetId id
     * @return R
     */
    @GetMapping("/{templetId}" )
    @PreAuthorize("@pms.hasPermission('mom_systemplet_view')" )
    public R getById(@PathVariable("templetId" ) Integer templetId) {
        return R.ok(sysTempletService.getById(templetId));
    }

    /**
     * 新增
     * @param sysTemplet 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_systemplet_add')" )
    public R save(@RequestBody SysTemplet sysTemplet) {
        return R.ok(sysTempletService.saveInfo(sysTemplet));
    }

    /**
     * 修改
     * @param sysTemplet 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_systemplet_edit')" )
    public R updateById(@RequestBody SysTemplet sysTemplet) {
        return R.ok(sysTempletService.updateInfo(sysTemplet));
    }

	/**
	 * 通过id删除${tableComment}
	 * @param ids templetId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_systemplet_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysTempletService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysTemplet 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_systemplet_export')" )
    public List<SysTemplet> export(SysTemplet sysTemplet) {
        return sysTempletService.list(Wrappers.query(sysTemplet));
    }

	@Operation(summary = "保存模板详情" , description = "保存模板详情" )
	@SysLog("保存模板详情" )
	@PostMapping("/saveTemplateDetail")
	@PreAuthorize("@pms.hasPermission('mom_systemplet_view')" )
	public R saveTemplateDetail(@RequestBody JSONObject obj) {
		PopularUser user = SecurityUtils.getUser();
		long templateId = obj.getLong("templateId");
		String jsonStr = obj.getString("jsonStr");
		Integer sqlId = obj.getInteger("sqlId");
		SysTemplateDetailEntity where = new SysTemplateDetailEntity();
		where.setTemplateId(templateId);
		QueryWrapper<SysTemplateDetailEntity> wrapper = Wrappers.query(where);
		SysTemplateDetailEntity tempDetail = templateDetailService.getOne(wrapper);

		if (null != tempDetail){
			tempDetail.setJsonString(jsonStr);
			if (null != sqlId){
				tempDetail.setSqlId(sqlId);
			}
			tempDetail.setUpdateUesrid(user.getId().intValue());
			tempDetail.setUpdateTime(LocalDateTime.now());
			templateDetailService.updateById(tempDetail);
		} else {
			SysTemplateDetailEntity entity = new SysTemplateDetailEntity();
			entity.setTemplateId(templateId);
			entity.setJsonString(jsonStr);
			entity.setCreateTime(LocalDateTime.now());
			entity.setUpdateTime(LocalDateTime.now());
			entity.setCreateUserid(user.getId().intValue());
			entity.setUpdateUesrid(user.getId().intValue());
			entity.setSqlId(sqlId);
			entity.setTenantId(user.getTenantId().intValue());
			templateDetailService.save(entity);
		}

		return R.ok();
	}

	@Operation(summary = "获取模板详情" , description = "获取模板详情" )
	@SysLog("获取模板详情" )
	@PostMapping("/getTemplateDetail")
	@PreAuthorize("@pms.hasPermission('mom_systemplet_view')" )
	public R getTemplateDetail(@RequestBody JSONObject obj) {
		long template = obj.getLong("templateId");
		SysTemplateDetailEntity where = new SysTemplateDetailEntity();
		where.setTemplateId(template);
		QueryWrapper<SysTemplateDetailEntity> wrapper = Wrappers.query(where);
		SysTemplateDetailEntity entity = templateDetailService.getOne(wrapper);
		return R.ok(entity);
	}
}
