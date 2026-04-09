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

package cn.populartech.popular.warehouse.controller;


import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.warehouse.constants.SelectOption;
import cn.populartech.popular.warehouse.dto.WmsRtnoEntityPageResp;
import cn.populartech.popular.warehouse.dto.WmsRtnoPageReq;
import cn.populartech.popular.warehouse.service.SysVendorService;
import cn.populartech.popular.warehouse.service.impl.WmsRtnoServiceImpl;
import cn.populartech.popular.warehouse.util.CheckRecordExist;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsRtnoEntity;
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
 * 收料管理-收料单
 *
 * @author pig
 * @date 2023-04-27 19:57:27
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsRtno" )
@Tag(description = "收料管理-收料单" , name = "收料管理-收料单管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsRtnoController {

    private final WmsRtnoServiceImpl wmsRtnoService;
	private final SysVendorService sysVendorService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req 收料管理-收料单
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_view')" )
    public R<Page<WmsRtnoEntityPageResp>> getwmsRtnoPage(Page page, WmsRtnoPageReq req) {
		Page<WmsRtnoEntityPageResp> respPage = wmsRtnoService.getBaseMapper().getwmsRtnoPage(page, req);
        return R.ok(respPage);
    }


    /**
     * 通过id查询收料管理-收料单
     * @param rtId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{rtId}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_view')" )
    public R<WmsRtnoEntity> getById(@PathVariable("rtId" ) Integer rtId) {
        return R.ok(wmsRtnoService.getById(rtId));
    }

    /**
     * 新增收料管理-收料单
     * @param wmsRtno 收料管理-收料单
     * @return R
     */
    @Operation(summary = "新增收料管理-收料单" , description = "新增收料管理-收料单" )
    @SysLog("新增收料管理-收料单" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_add')" )
    public R<Boolean> save(@Valid @RequestBody WmsRtnoEntity wmsRtno) {
        check(wmsRtno);
        return R.ok(wmsRtnoService.save(wmsRtno));
    }

    /**
     * 修改收料管理-收料单
     * @param wmsRtno 收料管理-收料单
     * @return R
     */
    @Operation(summary = "修改收料管理-收料单" , description = "修改收料管理-收料单" )
    @SysLog("修改收料管理-收料单" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody WmsRtnoEntity wmsRtno) {
        checkId(wmsRtno);
        check(wmsRtno);
        return R.ok(wmsRtnoService.updateById(wmsRtno));
    }

    private void checkId(WmsRtnoEntity wmsRtno) {
		CheckRecordExist.check(wmsRtno,
				WmsRtnoEntity::getRtId,
				wmsRtnoService::getById);
    }

    private void check(WmsRtnoEntity wmsRtno) {
		CheckRecordExist.check(wmsRtno,
				WmsRtnoEntity::getVendorId,
				sysVendorService::getById);

    }


    /**
     * 通过id删除收料管理-收料单
     * @param ids rtId列表
     * @return R
     */
    @Operation(summary = "通过id删除收料管理-收料单" , description = "通过id删除收料管理-收料单" )
    @SysLog("通过id删除收料管理-收料单" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsRtnoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 获取收料管理-收料单的id和名称-用于下拉选择
     * 可选代码，如果不需要可以删掉
     * @param nameOrId
     * @return R
     */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "获取收料管理-收料单的id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
	    SFunction<WmsRtnoEntity, Object> getName = WmsRtnoEntity::getRtNo;
		SFunction<WmsRtnoEntity, Object> getId = WmsRtnoEntity::getRtId;
		LambdaQueryChainWrapper<WmsRtnoEntity> wrapper = wmsRtnoService.lambdaQuery();
		wrapper.last("limit 100");
		if(null != nameOrId){
			wrapper.like(getName,nameOrId);
			wrapper.or().eq(getId,nameOrId);
		}
		wrapper.select(getName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
             
	}


    /**
	 * 导出excel 表格
	 *
	 * @param wmsRtno 查询条件
	 * @return excel 文件流
	 */
    @Operation(summary = "导出收料管理-收料单" , description = "导出收料管理-收料单" )
    @ResponseExcel(name = "收料单")
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsRtno_export')" )
    public List<WmsRtnoEntityPageResp> export(WmsRtnoPageReq req) {
		Page<WmsRtnoEntityPageResp> respPage = wmsRtnoService.getBaseMapper().getwmsRtnoPage(new Page<>(1, Integer.MAX_VALUE, false), req);
		return respPage.getRecords();
    }
}