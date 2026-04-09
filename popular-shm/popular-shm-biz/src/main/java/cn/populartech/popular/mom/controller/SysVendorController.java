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
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysPartVO;
import cn.populartech.popular.mom.VO.SysVendorVo;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysVendor;
import cn.populartech.popular.mom.service.SysVendorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-11 16:05:42
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysvendor" )
@Tag(description = "供应商管理", name = "供应商管理")
public class SysVendorController {

    private final  SysVendorService sysVendorService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysVendor 
     * @return
     */
	@Operation(summary = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysvendor_view')" )
    public R getSysVendorPage(Page page, SysVendor sysVendor) {
        return sysVendorService.getSysVendorPage(page,sysVendor);
    }


    /**
     * 通过id查询
     * @param vendorId id
     * @return R
     */
	@Operation(summary = "通过id查询" )
    @GetMapping("/{vendorId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysvendor_view')" )
    public R getById(@PathVariable("vendorId" ) Integer vendorId) {
        return R.ok(sysVendorService.getById(vendorId));
    }

    /**
     * 新增
     * @param sysVendor 
     * @return R
     */
	@Operation(summary = "新增" )
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysvendor_add')" )
    public R save(@RequestBody SysVendor sysVendor) {
		String vendorCode =sysVendor.getVendorCode();
		if(StringUtils.isEmpty(vendorCode)) {
			return R.failed("供应商代码不能为空！");
		}
		if(StringUtils.isEmpty(sysVendor.getVendorName())) {
			return R.failed("供应商名称不能为空！");
		}
		PopularUser user = SecurityUtils.getUser();
		SysVendor queryModel = new SysVendor();
		queryModel.setTenantId(user.getTenantId().intValue());
		queryModel.setVendorCode(vendorCode);
		QueryWrapper<SysVendor> queryWrapper = Wrappers.query(queryModel);
		List<SysVendor> list = sysVendorService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("供应商代码已存在，请修改供应商代码！");
		}
        return R.ok(sysVendorService.saveVendor(sysVendor));
    }

    /**
     * 修改
     * @param sysVendor 
     * @return R
     */
	@Operation(summary = "修改" )
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysvendor_edit')" )
    public R updateById(@RequestBody SysVendor sysVendor) {
        return R.ok(sysVendorService.updateVendor(sysVendor));
    }




	/**
	 * 通过id删除${tableComment}
	 * @param ids vendorId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysvendor_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysVendorService.removeBatchByIds(CollUtil.toList(ids)));
	}

	@GetMapping("/getVendorList" )
	@Operation(summary = "根据id或者名称获取供应商列表" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getVendorList(@RequestParam(value = "vendorId",required = false) Object vendorId) {
		QueryWrapper<SysVendor> wrapper = new QueryWrapper<>();
		PopularUser user = SecurityUtils.getUser();
		wrapper.last("limit 500");
		wrapper.eq("tenant_id",user.getTenantId().intValue());
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != vendorId){
			wrapper.like("vendor_name",vendorId);
			wrapper.or().eq("vendor_id",vendorId);
		}

		list.addAll(sysVendorService.listMaps(wrapper));

		return list;
	}


	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_sysvendor_import')")
	public R importVendor(@RequestExcel List<SysVendorVo> excelVOList, BindingResult bindingResult) {
		return sysVendorService.importVendor(excelVOList, bindingResult);
	}


    /**
     * 导出excel 表格
     * @param sysVendor 查询条件
     * @return excel 文件流
     */
	@Operation(summary = "导出excel 表格" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysvendor_export')" )
    public List<SysVendor> export(SysVendor sysVendor) {
        return sysVendorService.list(Wrappers.query(sysVendor));
    }
}
