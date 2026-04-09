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
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRoute;
import cn.populartech.popular.mom.service.SysRouteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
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
 * @date 2023-02-15 15:22:55
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysroute" )
@Tag(description = "sysroute", name = "管理")
public class SysRouteController {

    private final  SysRouteService sysRouteService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRoute
     * @return
     */
	@Operation(summary = "分页查询" , description = "分页查询" )
	@GetMapping("/page" )
	@PreAuthorize("@pms.hasPermission('mom_sysroute_view')" )
	public R<Page<SysRoute>> getsysRoutePage(Page page, SysRoute sysRoute) {
		PopularUser user = SecurityUtils.getUser();
		LambdaQueryWrapper<SysRoute> wrapper = Wrappers.lambdaQuery();
		wrapper.like(StrUtil.isNotBlank(sysRoute.getRouteName()),SysRoute::getRouteName,sysRoute.getRouteName());
		wrapper.eq(StrUtil.isNotBlank(sysRoute.getEnabled()),SysRoute::getEnabled,sysRoute.getEnabled());
		wrapper.eq(true,SysRoute::getTenantId,user.getTenantId());
		wrapper.orderByDesc(SysRoute::getCreateTime);
		return R.ok(sysRouteService.page(page, wrapper));
	}

    /**
     * 通过id查询
     * @param routeId id
     * @return R
     */
    @GetMapping("/{routeId}" )
    public R getById(@PathVariable("routeId" ) Integer routeId) {
        return R.ok(sysRouteService.getById(routeId));
    }

    /**
     * 新增
     * @param sysRoute
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    public R save(@RequestBody SysRoute sysRoute) {
        return sysRouteService.saveSysRouet(sysRoute);
    }

    /**
     * 修改
     * @param sysRoute
     * @return R
     */

    @SysLog("修改" )
    @PutMapping

    public R updateById(@RequestBody SysRoute sysRoute) {
        return R.ok(sysRouteService.updateSysRoute(sysRoute));
    }

	/**
	 * 通过id删除${tableComment}
	 * @param ids routeId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysroute_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysRouteService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysRoute 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")

    public List<SysRoute> export(SysRoute sysRoute) {
        return sysRouteService.list(Wrappers.query(sysRoute));
    }


	@GetMapping("/queryModel" )
	public R queryModel(@Param("id")int id ) {
		return R.ok(sysRouteService.queryModel(id));
	}


	@PostMapping("/saveModel")
	public R saveModel(@RequestBody JSONObject jsonParam){
		sysRouteService.saveModel(jsonParam);
		return R.ok();
	}

	@GetMapping("/getRouteList")
	public List getRouteList(@RequestParam("routeId") Object routeId) {
		PopularUser user = SecurityUtils.getUser();
		SysRoute sysRoute = new SysRoute();
		sysRoute.setEnabled("Y");
		sysRoute.setTenantId(user.getTenantId());
		QueryWrapper<SysRoute> wrapper = Wrappers.query(sysRoute);
		//wrapper.last("limit 100");
		wrapper.orderByDesc("create_time");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != routeId && !"".equals(routeId)){
			wrapper.like("route_name",routeId);
		}
		list.addAll(sysRouteService.listMaps(wrapper));
		return list;
	}


	@GetMapping("/getStartProcessId")
	public List getStartProcessId(@RequestParam("routeId") Object routeId) {
		List<Map<String, Object>> list = new ArrayList<>();
		list.addAll(sysRouteService.getStartProcessId(routeId));
		return list;
	}

	@GetMapping("/getEndProcessId")
	public List getEndProcessId(@RequestParam("routeId") Object routeId) {
		List<Map<String, Object>> list = new ArrayList<>();
		list.addAll(sysRouteService.getStartProcessId(routeId));
		return list;
	}



}
