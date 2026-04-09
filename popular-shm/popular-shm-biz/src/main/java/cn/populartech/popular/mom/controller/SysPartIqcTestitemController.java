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

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.SysPartIqcTestitemPageReq;
import cn.populartech.popular.mom.dto.SysPartIqcVendorRulePageReq;
import cn.populartech.popular.mom.dto.SysPartIqcTestitemPageResp;
import cn.populartech.popular.mom.entity.SysPartIqcTesttypeEntity;
import cn.populartech.popular.mom.entity.SysPartIqcVendorRuleEntity;
import cn.populartech.popular.mom.service.SysTestItemService;
import cn.populartech.popular.mom.service.impl.SysPartIqcTestitemServiceImpl;

import cn.populartech.popular.mom.service.impl.SysPartIqcVendorRuleService;
import cn.populartech.popular.mom.util.CheckRecordExist;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPartIqcTestitemEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;


/**
 * IQC测试项目管理-小项表单
 *
 * @author pig
 * @date 2023-04-25 23:23:48
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartIqcTestitem" )
@Tag(description = "品质资料-IQC测试项目管理-小项表单" , name = "品质资料-IQC测试项目管理-小项表单管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartIqcTestitemController {

    private final SysPartIqcTestitemServiceImpl sysPartIqcTestitemService;
	private final SysPartIqcVendorRuleService sysPartIqcVendorRuleService;
	private final SysTestItemService sysTestItemService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req IQC测试项目管理-小项表单
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
//    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcTestitem_view')" )
    @Inner(value = false)
    public R<Page<SysPartIqcTestitemPageResp>> getsysPartIqcTestitemPage(Page page, SysPartIqcTestitemPageReq req) {
		Page<SysPartIqcTestitemPageResp> resp =  sysPartIqcTestitemService.getBaseMapper().getPage(page,req);
        return R.ok(resp);
    }


    /**
     * 通过id查询IQC测试项目管理-小项表单
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcTestitem_view')" )
    public R<SysPartIqcTestitemEntity> getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPartIqcTestitemService.getById(id));
    }

    /**
     * 新增IQC测试项目管理-小项表单
     * @param sysPartIqcTestitem IQC测试项目管理-小项表单
     * @return R
     */
    @Operation(summary = "新增IQC测试项目管理-小项表单" , description = "新增IQC测试项目管理-小项表单" )
    @SysLog("新增IQC测试项目管理-小项表单" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcTestitem_view')" )
    public R<Boolean> save(@Valid @RequestBody SysPartIqcTestitemEntity sysPartIqcTestitem) {
        check(sysPartIqcTestitem);
		PopularUser user = SecurityUtils.getUser();
		sysPartIqcTestitem.setTenantId(user.getTenantId().intValue());
        return R.ok(sysPartIqcTestitemService.save(sysPartIqcTestitem));
    }

    /**
     * 修改IQC测试项目管理-小项表单
     * @param sysPartIqcTestitem IQC测试项目管理-小项表单
     * @return R
     */
    @Operation(summary = "修改IQC测试项目管理-小项表单" , description = "修改IQC测试项目管理-小项表单" )
    @SysLog("修改IQC测试项目管理-小项表单" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcTestitem_view')" )
    public R<Boolean> updateById(@Valid  @RequestBody SysPartIqcTestitemEntity sysPartIqcTestitem) {
        checkId(sysPartIqcTestitem);
        check(sysPartIqcTestitem);
		return R.ok(sysPartIqcTestitemService.updateById(sysPartIqcTestitem));
    }

    private void checkId(SysPartIqcTestitemEntity sysPartIqcTestitem) {
			CheckRecordExist.check(sysPartIqcTestitem,
			SysPartIqcTestitemEntity::getId,
			sysPartIqcTestitemService::getById);
    }

    private void check(SysPartIqcTestitemEntity sysPartIqcTestitem) {
		if(sysPartIqcTestitem.getUpperLimit()!=null && sysPartIqcTestitem.getLowerLimit()!=null){
			if (sysPartIqcTestitem.getUpperLimit().compareTo(sysPartIqcTestitem.getLowerLimit()) < 0){
				throw new CheckedException("下限数值比上限数值大，请检查！");
			}
		}

		CheckRecordExist.check(sysPartIqcTestitem,
				SysPartIqcTestitemEntity::getRecid,
				sysPartIqcVendorRuleService::getById);
		CheckRecordExist.check(sysPartIqcTestitem,
				SysPartIqcTestitemEntity::getItemId,
				sysTestItemService::getById);

		Integer itemTypeId = sysTestItemService.getById(sysPartIqcTestitem.getItemId()).getItemTypeId();
		Integer reqItemTypeId = sysPartIqcTestitem.getItemTypeId();
		if (!itemTypeId.equals(reqItemTypeId)) {
			throw new CheckedException("测试项目和类型不匹配");
		}

		boolean b = sysPartIqcTestitemService.lambdaQuery()
				.ne(sysPartIqcTestitem.getId() != null, SysPartIqcTestitemEntity::getId, sysPartIqcTestitem.getId())
				.eq(SysPartIqcTestitemEntity::getItemId, sysPartIqcTestitem.getItemId())
				.eq(SysPartIqcTestitemEntity::getRecid, sysPartIqcTestitem.getRecid())
				.eq(SysPartIqcTestitemEntity::getItemTypeId, sysPartIqcTestitem.getItemTypeId())
				.count() > 0;
		if (b){
			throw new CheckedException("小项目不能重复");
		}
	}


    /**
     * 通过id删除IQC测试项目管理-小项表单
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除IQC测试项目管理-小项表单" , description = "通过id删除IQC测试项目管理-小项表单" )
    @SysLog("通过id删除IQC测试项目管理-小项表单" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('sy_sqcsamplingplan_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPartIqcTestitemService.removeBatchByIds(CollUtil.toList(ids)));
    }


//    /**
//     * 获取IQC测试项目管理-小项表单的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取IQC测试项目管理-小项表单的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrderId) {
//
//	    SFunction<SysPartIqcTestitemEntity, Object> getName = SysPartIqcTestitemEntity::getName;
//		SFunction<SysPartIqcTestitemEntity, Object> getId = SysPartIqcTestitemEntity::getId;
//		LambdaQueryChainWrapper<SysPartIqcTestitemEntity> wrapper = sysPartIqcTestitemService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrderId){
//			wrapper.like(getName,nameOrderId);
//			wrapper.or().eq(getId,nameOrderId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(sysPartIqcTestitemService.list(wrapper).stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}


//    /**
//     * 导出excel 表格
//     * @param sysPartIqcTestitem 查询条件
//     * @return excel 文件流
//     */
//    @Operation(summary = "导出IQC测试项目管理-小项表单" , description = "导出IQC测试项目管理-小项表单" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('mom_sysPartIqcTestitem_export')" )
//    public List<SysPartIqcTestitemEntity> export(SysPartIqcTestitemEntity sysPartIqcTestitem) {
//        return sysPartIqcTestitemService.list(Wrappers.query(sysPartIqcTestitem));
//    }
}