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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysBom;
import cn.populartech.popular.mom.service.SysBomService;
import io.swagger.v3.oas.annotations.Operation;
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
 * @date 2023-03-07 17:26:10
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysbom" )
@Tag(description = "sysbom", name = "管理")
public class SysBomController {

    private final  SysBomService sysBomService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysBom 
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysbom_view')" )
    public R getSysBomPage(Page page, SysBom sysBom) {
        return R.ok(sysBomService.getSysBomPage(page, sysBom));
    }


    /**
     * 通过id查询
     * @param bomId id
     * @return R
     */

    @GetMapping("/{bomId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysbom_view')" )
    public R getById(@PathVariable("bomId" ) Integer bomId) {
        return R.ok(sysBomService.getById(bomId));
    }

    /**
     * 新增
     * @param sysBom 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysbom_add')" )
    public R save(@RequestBody SysBom sysBom) {
		String customerCode =sysBom.getBomCode();
		if(StringUtils.isEmpty(customerCode)) {
			return R.failed("编码不能为空！");
		}
		if(StringUtils.isEmpty(sysBom.getBomName())) {
			return R.failed("BOM名称不能为空！");
		}
		if(null == sysBom.getPartId()){
			return R.failed("料号不能为空！");
		}
		PopularUser user = SecurityUtils.getUser();
		SysBom queryModel = new SysBom();
		queryModel.setTenantId(user.getTenantId().intValue());
		queryModel.setPartId(sysBom.getPartId());
		queryModel.setBomType(sysBom.getBomType());
		queryModel.setEnabled("Y");
		QueryWrapper<SysBom> queryWrapper = Wrappers.query(queryModel);
		List<SysBom> list = sysBomService.getBaseMapper().selectList(queryWrapper);
		if(sysBom.getEnabled().equals("Y") && null !=list && list.size()>0){
			return R.failed("该料号已配置BOM可用的生产/返工，请检查！");
		}
        return R.ok(sysBomService.saveInfo(sysBom));
    }

    /**
     * 修改
     * @param sysBom 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysbom_edit')" )
    public R updateById(@RequestBody SysBom sysBom) {
        return R.ok(sysBomService.updateInfo(sysBom));
    }

    /**
     * 通过id删除
     * @param bomId id
     * @return R
     */
//    @SysLog("通过id删除" )
//    @DeleteMapping("/{bomId}" )
//    @PreAuthorize("@pms.hasPermission('mom_sysbom_del')" )
//    public R removeById(@PathVariable Integer bomId) {
//        return R.ok(sysBomService.removeById(bomId));
//    }

	/**
	 * 通过id删除${tableComment}
	 * @param ids bomId列表
	 * @return R
	 */
		@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
		@SysLog("通过id删除${tableComment}" )
		@DeleteMapping
		@PreAuthorize("@pms.hasPermission('mom_sysbom_del')" )
		public R<Boolean> removeById(@RequestBody Integer[] ids) {
			return R.ok(sysBomService.removeBatchByIds(CollUtil.toList(ids)));
		}

    /**
     * 导出excel 表格
     * @param sysBom 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysbom_export')" )
    public List<SysBom> export(SysBom sysBom) {
        return sysBomService.list(Wrappers.query(sysBom));
    }



}
