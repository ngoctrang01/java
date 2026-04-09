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
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysCustmoerVo;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysCustomer;
import cn.populartech.popular.mom.service.SysCustomerService;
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
 * @date 2023-01-11 15:18:29
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/syscustomer" )
@Tag(description = "syscustomer", name = "管理")
public class SysCustomerController {

    private final  SysCustomerService sysCustomerService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysCustomer 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_syscustomer_view')" )
    public R getSysCustomerPage(Page page, SysCustomer sysCustomer) {
//		LambdaQueryWrapper<SysCustomer> wrapper = Wrappers.lambdaQuery();
//		wrapper.like(StrUtil.isNotBlank(sysCustomer.getCustomerCode()),SysCustomer::getCustomerCode,sysCustomer.getCustomerCode());
//		wrapper.like(StrUtil.isNotBlank(sysCustomer.getCustomerName()),SysCustomer::getCustomerName,sysCustomer.getCustomerName());
//		wrapper.eq(StrUtil.isNotBlank(sysCustomer.getEnabled()),SysCustomer::getEnabled,sysCustomer.getEnabled());
		return sysCustomerService.getSysCustomerPage(page,sysCustomer);
    }


    /**
     * 通过id查询
     * @param customerId id
     * @return R
     */
    @GetMapping("/{customerId}" )
    @PreAuthorize("@pms.hasPermission('mom_syscustomer_view')" )
    public R getById(@PathVariable("customerId" ) Integer customerId) {
        return R.ok(sysCustomerService.getById(customerId));
    }

    /**
     * 新增
     * @param sysCustomer 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_syscustomer_add')" )
    public R save(@RequestBody SysCustomer sysCustomer) {
		String customerCode =sysCustomer.getCustomerCode();
		if(StringUtils.isEmpty(customerCode)) {
			return R.failed("客户代码不能为空！");
		}
		if(StringUtils.isEmpty(sysCustomer.getCustomerName())) {
			return R.failed("客户名称不能为空！");
		}
		PopularUser user = SecurityUtils.getUser();
		SysCustomer queryModel = new SysCustomer();
		queryModel.setTenantId(user.getTenantId());
		queryModel.setCustomerCode(customerCode);
		QueryWrapper<SysCustomer> queryWrapper = Wrappers.query(queryModel);
		List<SysCustomer> list = sysCustomerService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("客户代码已存在，请修改客户代码！");
		}
    	return R.ok(sysCustomerService.saveCustomer(sysCustomer));
    }

    /**
     * 修改
     * @param sysCustomer 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_syscustomer_edit')" )
    public R updateById(@RequestBody SysCustomer sysCustomer) {
        return R.ok(sysCustomerService.updateCustomer(sysCustomer));
    }

//    /**
//     * 通过id删除
//     * @param customerId id
//     * @return R
//     */
//    @SysLog("通过id删除" )
//    @DeleteMapping("/{customerId}" )
//    @PreAuthorize("@pms.hasPermission('mom_syscustomer_del')" )
//    public R removeById(@PathVariable Integer customerId) {
//        return R.ok(sysCustomerService.removeById(customerId));
//    }


	/**
	 * 通过id删除${tableComment}
	 * @param ids customerId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_syscustomer_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysCustomerService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysCustomer 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_syscustomer_export')" )
    public List<SysCustomer> export(SysCustomer sysCustomer) {
        return sysCustomerService.list(Wrappers.query(sysCustomer));
    }

	@GetMapping("/getCostomerList" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getCostomerList(@RequestParam("customerId") Object customerId) {
		QueryWrapper<SysCustomer> wrapper = new QueryWrapper<>();
//		wrapper.last("limit 100");
		PopularUser user = SecurityUtils.getUser();
		wrapper.eq("tenant_id",user.getTenantId());
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != customerId){
			wrapper.like("customer_name",customerId);
		}

		list.addAll(sysCustomerService.listMaps(wrapper));

		return list;
	}

	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_syscustomer_import')")
	public R importCustomer(@RequestExcel List<SysCustmoerVo> excelVOList, BindingResult bindingResult) {
		return sysCustomerService.importCustomer(excelVOList, bindingResult);
	}
}
