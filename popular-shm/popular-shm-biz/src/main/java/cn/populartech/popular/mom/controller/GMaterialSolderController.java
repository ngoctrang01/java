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

import cn.populartech.popular.mom.dto.GMaterialSolderDto;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.GMaterialSolder;
import cn.populartech.popular.mom.service.GMaterialSolderService;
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
 * @date 2023-04-11 15:37:08
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/gmaterialsolder" )

@Tag(description = "gmaterialsolder", name = "管理")
public class GMaterialSolderController {

    private final  GMaterialSolderService gMaterialSolderService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param gMaterialSolder 
     * @return
     */

    @GetMapping("/page" )
   // @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_view')" )
    public R getGMaterialSolderPage(Page page, GMaterialSolder gMaterialSolder) {
        return R.ok(gMaterialSolderService.page(page, Wrappers.query(gMaterialSolder)));
    }


    /**
     * 通过id查询
     * @param reelNo id
     * @return R
     */
    @GetMapping("/{reelNo}" )
   // @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_view')" )
    public R getById(@PathVariable("reelNo" ) String reelNo) {
        return R.ok(gMaterialSolderService.getById(reelNo));
    }

    /**
     * 新增
     * @param gMaterialSolder 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
  //  @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_add')" )
    public R save(@RequestBody GMaterialSolderDto gMaterialSolder) {
        return R.ok(gMaterialSolderService.saveInfo(gMaterialSolder));
    }

    /**
     * 修改
     * @param gMaterialSolder 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
  //  @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_edit')" )
    public R updateById(@RequestBody GMaterialSolder gMaterialSolder) {
        return R.ok(gMaterialSolderService.updateById(gMaterialSolder));
    }

    /**
     * 通过id删除
     * @param reelNo id
     * @return R
     */
    @SysLog("通过id删除" )
    @DeleteMapping("/{reelNo}" )
   // @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_del')" )
    public R removeById(@PathVariable String reelNo) {
        return R.ok(gMaterialSolderService.removeById(reelNo));
    }


    /**
     * 导出excel 表格
     * @param gMaterialSolder 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
   // @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_export')" )
    public List<GMaterialSolder> export(GMaterialSolder gMaterialSolder) {
        return gMaterialSolderService.list(Wrappers.query(gMaterialSolder));
    }

	@GetMapping("/getSolderHtList")
	public List getSolderHtList(@RequestParam("reelNo") Object reelNo) {
		return gMaterialSolderService.getSolderHtList(reelNo);
	}


	@PostMapping("/updateState")
	//  @PreAuthorize("@pms.hasPermission('mom_gmaterialsolder_add')" )
	public R updateState(@RequestBody GMaterialSolderDto gMaterialSolder) {
		return R.ok(gMaterialSolderService.updateState(gMaterialSolder));
	}
}
