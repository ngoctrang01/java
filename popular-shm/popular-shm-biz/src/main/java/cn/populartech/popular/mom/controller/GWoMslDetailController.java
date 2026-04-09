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
import cn.populartech.popular.mom.dto.GWoBaseDto;
import cn.populartech.popular.mom.dto.GwoMslDetailDto;
import cn.populartech.popular.mom.dto.SubDetailDto;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.GWoMslDetail;
import cn.populartech.popular.mom.service.GWoMslDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 料站表表身
 *
 * @author pigx code generator
 * @date 2023-02-03 15:46:47
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("gwomsldetail" )
@Tag(description = "gwomsldetail", name = "料站表表身管理")
public class GWoMslDetailController {

    private final  GWoMslDetailService gWoMslDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param gWoMslDetail 料站表表身
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_view')" )
    public R getGWoMslDetailPage(Page page, GWoMslDetail gWoMslDetail) {

        return R.ok(gWoMslDetailService.getGWoMslDetailPage(page, gWoMslDetail));
    }


    /**
     * 通过id查询料站表表身
     * @param woSequence id
     * @return R
     */
    @GetMapping("/{woSequence}" )
    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_view')" )
    public R getById(@PathVariable("woSequence" ) String woSequence) {
        return R.ok(gWoMslDetailService.getById(woSequence));
    }

    /**
     * 新增料站表表身
     * @param gWoMslDetail 料站表表身
     * @return R
     */
    @SysLog("新增料站表表身" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_add')" )
    public R save(@RequestBody GWoMslDetail gWoMslDetail) {
		return R.ok(gWoMslDetailService.saveInfo(gWoMslDetail));
	}


	@SysLog("新增替代料" )
	@PostMapping("/saveSubDetail")
	public R saveSubDetail(@RequestBody SubDetailDto subDetailDto) {
		return R.ok(gWoMslDetailService.saveSubDetail(subDetailDto));
	}

    /**
     * 修改料站表表身
     * @param gWoMslDetail 料站表表身
     * @return R
     */
    @SysLog("修改料站表表身" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_edit')" )
    public R updateById(@RequestBody GWoMslDetail gWoMslDetail) {
        return R.ok(gWoMslDetailService.updateInfo(gWoMslDetail));
    }

    /**
     * 通过id删除料站表表身
     * @param woSequence id
     * @return R
     */
//    @ApiOperation(value = "通过id删除料站表表身", notes = "通过id删除料站表表身")
//    @SysLog("通过id删除料站表表身" )
//    @DeleteMapping("/{woSequence}" )
//    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_del')" )
//    public R removeById(@PathVariable String woSequence) {
//        return R.ok(gWoMslDetailService.removeById(woSequence));
//    }

	/**
	 * 通过id删除料站表表身
	 * @param ids ${pk.attrName}列表
	 * @return R
	 */
	@Operation(summary = "通过id删除料站表表身" , description = "通过id删除料站表表身" )
	@SysLog("通过id删除料站表表身" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_gwomsldetail_del')" )
	public R<Boolean> removeById(@RequestBody String[] ids) {
		return R.ok(gWoMslDetailService.removeBatchByIds(CollUtil.toList(ids)));
	}

	@SysLog("新增料站表表身" )
	@PostMapping("/deleteObjByState")
	@PreAuthorize("@pms.hasPermission('mom_gwomsldetail_del')" )
	public R deleteObjByState(@RequestBody GwoMslDetailDto gWoMslDetail) {
		return R.ok(gWoMslDetailService.deleteObjByState(gWoMslDetail));
	}

    /**
     * 导出excel 表格
     * @param gWoMslDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_gwomsldetail_export')" )
    public List<GWoMslDetail> export(GWoMslDetail gWoMslDetail) {
        return gWoMslDetailService.list(Wrappers.query(gWoMslDetail));
    }
}
