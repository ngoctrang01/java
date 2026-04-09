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
import cn.populartech.popular.mom.VO.gSnStatus.PartIqcCopySysPartReqVo;
import cn.populartech.popular.mom.dto.SysPartIqcVendorRulePageReq;
import cn.populartech.popular.mom.dto.SysPartIqcVendorRuleInsertOrUpdateDto;
import cn.populartech.popular.mom.dto.SysPartIqcVendorRulePageResp;
import cn.populartech.popular.mom.service.SysPartService;
import cn.populartech.popular.mom.service.SysQcSamplingRuleService;
import cn.populartech.popular.mom.service.SysVendorService;
import cn.populartech.popular.mom.service.impl.SysPartIqcVendorRuleService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPartIqcVendorRuleEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * IQC测试项目管理
 *
 * @author mojianyue
 * @date 2023-04-24 15:43:29
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartIqcVendoRule" )
@Tag(description = "品质资料-IQC测试项目管理" , name = "品质资料-IQC测试项目管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartIqcVendorRuleController {


    private final SysPartIqcVendorRuleService sysPartIqcVendorRuleService;
	private final SysPartService sysPartService;
	private final SysVendorService sysVendorService;
	private final SysQcSamplingRuleService sysQcSamplingRuleService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req IQC测试项目管理
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcVendoRule_view')" )
    public R<Page<SysPartIqcVendorRulePageResp>> getsysPartIqcVendorRulePage(Page page, SysPartIqcVendorRulePageReq req) {
		PopularUser user = SecurityUtils.getUser();
		req.setTenantId(user.getTenantId());
		Page<SysPartIqcVendorRulePageResp> pageResult = sysPartIqcVendorRuleService.getBaseMapper().getPage(page, req);
		return R.ok(pageResult);
    }


    /**
     * 通过id查询IQC测试项目管理
     * @param recid
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{recid}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcVendoRule_view')" )
    public R getById(@PathVariable("recid" ) Integer recid) {
        return R.ok(sysPartIqcVendorRuleService.getById(recid));
    }

    /**
     * 新增IQC测试项目管理
     * @param dto IQC测试项目管理
     * @return R
     */
    @Operation(summary = "新增IQC测试项目管理" , description = "新增IQC测试项目管理" )
    @SysLog("新增IQC测试项目管理" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcVendoRule_add')" )
    public R<Boolean> save(@Valid @RequestBody SysPartIqcVendorRuleInsertOrUpdateDto dto) {
		R check = checkDto(dto);
		if (check != null){
			return check;
		}
		PopularUser user = SecurityUtils.getUser();
		SysPartIqcVendorRuleEntity where = new SysPartIqcVendorRuleEntity();
		where.setPartId(dto.getPartId());
		where.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysPartIqcVendorRuleEntity> wrapper = Wrappers.query(where);
		SysPartIqcVendorRuleEntity one = sysPartIqcVendorRuleService.getOne(wrapper);
		if (null != one){
			return R.failed("该料号测试项目已存在，请检查！");
		}
		SysPartIqcVendorRuleEntity entity = new SysPartIqcVendorRuleEntity();
		BeanUtils.copyProperties(dto, entity);
		entity.setTenantId(user.getTenantId().intValue());
        return R.ok(sysPartIqcVendorRuleService.saveOrUpdate(entity));
    }

	private R checkDto(SysPartIqcVendorRuleInsertOrUpdateDto dto) {
		Integer partId = dto.getPartId();
		Integer vendorId = dto.getVendorId();
		Integer samplingRuleId = dto.getSamplingRuleId();
		if(sysPartService.getById(partId) == null){
			return R.failed("料号不存在");
		}
//		if (sysVendorService.getById(vendorId) == null){
//			return R.failed("供应商不存在");
//		}
//		if (sysQcSamplingRuleService.getById(samplingRuleId) == null){
//			return R.failed("抽检规则不存在");
//		}
		return null;
	}

	/**
     * 修改IQC测试项目管理
     * @param dto IQC测试项目管理
     * @return R
     */
    @Operation(summary = "修改IQC测试项目管理" , description = "修改IQC测试项目管理" )
    @SysLog("修改IQC测试项目管理" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('sys_qcsamplingplan_edit')" )
    public R updateById(@Valid @RequestBody SysPartIqcVendorRuleInsertOrUpdateDto dto) {
		R check = checkDto(dto);
		if (check != null){
			return check;
		}
		Integer recid = dto.getRecid();
		SysPartIqcVendorRuleEntity entity = sysPartIqcVendorRuleService.getById(recid);
		if (entity==null){
			return R.failed("数据不存在");
		}
		BeanUtils.copyProperties(dto, entity);
        return R.ok(sysPartIqcVendorRuleService.saveOrUpdate(entity));
    }

    /**
     * 通过id删除IQC测试项目管理
     * @param ids RECID列表
     * @return R
     */
    @Operation(summary = "通过id删除IQC测试项目管理" , description = "通过id删除IQC测试项目管理" )
    @SysLog("通过id删除IQC测试项目管理" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('sy_sqcsamplingplan_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPartIqcVendorRuleService.removeBatchByIds(CollUtil.toList(ids)));
    }





    /**
     * 导出excel 表格
     * @param sysPartIqcVendorRule 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcVendoRule_export')" )
    public List<SysPartIqcVendorRuleEntity> export(SysPartIqcVendorRuleEntity sysPartIqcVendorRule) {
        return sysPartIqcVendorRuleService.list(Wrappers.query(sysPartIqcVendorRule));
    }

    @Operation(summary ="根据一个料号复制信息到另一个料号" )
    @PostMapping("/copySysPart")
    public R<Void> copySysPart(@RequestBody PartIqcCopySysPartReqVo req) {
        sysPartIqcVendorRuleService.copySysPart(req);
        return R.ok();
    }

}