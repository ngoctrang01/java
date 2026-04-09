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
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysModel;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysFactory;
import cn.populartech.popular.mom.service.SysFactoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-02-08 14:44:45
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysfactory" )

@Tag(description = "sysfactory", name = "管理")
public class SysFactoryController {

    private final  SysFactoryService sysFactoryService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysFactory 
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysfactory_view')" )
    public R getSysFactoryPage(Page page, SysFactory sysFactory) {
		return sysFactoryService.getSysFactoryPage(page, sysFactory);
    }


    /**
     * 通过id查询
     * @param factoryId id
     * @return R
     */

    @GetMapping("/{factoryId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysfactory_view')" )
    public R getById(@PathVariable("factoryId" ) Integer factoryId) {
        return R.ok(sysFactoryService.getById(factoryId));
    }

    /**
     * 新增
     * @param sysFactory 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfactory_add')" )
    public R save(@RequestBody SysFactory sysFactory) {
        return sysFactoryService.saveInfo(sysFactory);
    }

    /**
     * 修改
     * @param sysFactory 
     * @return R
     */

    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysfactory_edit')" )
    public R updateById(@RequestBody SysFactory sysFactory) {
        return R.ok(sysFactoryService.updateInfo(sysFactory));
    }

    /**
     * 通过id删除
     * @param factoryId id
     * @return R
     */

//    @SysLog("通过id删除" )
//    @DeleteMapping("/{factoryId}" )
//    @PreAuthorize("@pms.hasPermission('mom_sysfactory_del')" )
//    public R removeById(@PathVariable Integer factoryId) {
//        return R.ok(sysFactoryService.removeById(factoryId));
//    }



	/**
	 * 通过id删除${tableComment}
	 * @param ids factoryId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysfactory_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysFactoryService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysFactory 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysfactory_export')" )
    public List<SysFactory> export(SysFactory sysFactory) {
        return sysFactoryService.list(Wrappers.query(sysFactory));
    }


	@GetMapping("/getFactoryList")
	public List getFactoryList(@RequestParam("factoryId") Object factoryId) {
		PopularUser user = SecurityUtils.getUser();
		SysFactory sysFactory = new SysFactory();
		sysFactory.setTenantId(user.getTenantId());
		QueryWrapper<SysFactory> wrapper = Wrappers.query(sysFactory);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=factoryId){
			wrapper.like("FACTORY_NAME",factoryId).or().eq("FACTORY_ID",factoryId);
		}
		list.addAll(sysFactoryService.listMaps(wrapper));
		return list;
	}
}
