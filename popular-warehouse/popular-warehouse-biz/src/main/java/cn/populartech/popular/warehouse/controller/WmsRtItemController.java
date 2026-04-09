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
import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.warehouse.dto.WmsRtItemPageReq;
import cn.populartech.popular.warehouse.dto.WmsRtItemPageResp;
import cn.populartech.popular.warehouse.service.SysPartService;
import cn.populartech.popular.warehouse.service.impl.WmsRtItemServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsRtnoServiceImpl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsRtItemEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import cn.populartech.popular.warehouse.util.CheckRecordExist;
import javax.validation.Valid;

import java.util.List;


/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsRtItem" )
@Tag(description = "收料管理-收料单-项次" , name = "收料管理-收料单-项次管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsRtItemController {

    private final WmsRtItemServiceImpl wmsRtItemService;

	private final WmsRtnoServiceImpl wmsRtnoService;

	private final SysPartService sysPartService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req 收料管理-收料单-项次
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_view')" )
    public R<Page<WmsRtItemPageResp>> getwmsRtItemPage(Page page, WmsRtItemPageReq req) {
		Page<WmsRtItemPageResp> resp = wmsRtItemService.getPage(page, req);
        return R.ok(resp);
    }


    /**
     * 通过id查询收料管理-收料单-项次
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_view')" )
    public R<WmsRtItemEntity> getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsRtItemService.getById(id));
    }

    /**
     * 新增收料管理-收料单-项次
     * @param wmsRtItem 收料管理-收料单-项次
     * @return R
     */
    @Operation(summary = "新增收料管理-收料单-项次" , description = "新增收料管理-收料单-项次" )
    @SysLog("新增收料管理-收料单-项次" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_add')" )
    public R<Boolean> save(@Valid @RequestBody WmsRtItemEntity wmsRtItem) {
        check(wmsRtItem);
        return R.ok(wmsRtItemService.save(wmsRtItem));
    }

    /**
     * 修改收料管理-收料单-项次
     * @param wmsRtItem 收料管理-收料单-项次
     * @return R
     */
    @Operation(summary = "修改收料管理-收料单-项次" , description = "修改收料管理-收料单-项次" )
    @SysLog("修改收料管理-收料单-项次" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody WmsRtItemEntity wmsRtItem) {
        checkId(wmsRtItem);
        check(wmsRtItem);
        return R.ok(wmsRtItemService.updateById(wmsRtItem));
    }

    private void checkId(WmsRtItemEntity wmsRtItem) {
		CheckRecordExist.check(wmsRtItem,
				WmsRtItemEntity::getId,
				wmsRtItemService::getById);
    }

    private void check(WmsRtItemEntity wmsRtItem) {
		CheckRecordExist.check(wmsRtItem,
				WmsRtItemEntity::getRtId,
				wmsRtnoService::getById);
		CheckRecordExist.check(wmsRtItem,
				WmsRtItemEntity::getPartId,
				sysPartService::getById);
		Long count = wmsRtItemService.lambdaQuery()
				.ne(wmsRtItem.getId() != null, WmsRtItemEntity::getId, wmsRtItem.getId())
				.eq(WmsRtItemEntity::getRtId, wmsRtItem.getRtId())
				.eq(WmsRtItemEntity::getPartId, wmsRtItem.getPartId()).count();
		if (count>0){
			throw new CheckedException("当前料号已存在");
		}
	}


    /**
     * 通过id删除收料管理-收料单-项次
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除收料管理-收料单-项次" , description = "通过id删除收料管理-收料单-项次" )
    @SysLog("通过id删除收料管理-收料单-项次" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsRtItemService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
	 * 导出excel 表格
	 *
	 * @param wmsRtItem 查询条件
	 * @return excel 文件流
	 */
    @Operation(summary = "导出收料管理-收料单-项次" , description = "导出收料管理-收料单-项次" )
    @ResponseExcel(name = "数据")
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsRtItem_export')" )
    public List<WmsRtItemPageResp> export(WmsRtItemPageReq req) {
		Page<WmsRtItemPageResp> resp = wmsRtItemService.getPage(new Page<>(1, Integer.MAX_VALUE, false), req);
		List<WmsRtItemPageResp> records = resp.getRecords();
		return records;
    }
}