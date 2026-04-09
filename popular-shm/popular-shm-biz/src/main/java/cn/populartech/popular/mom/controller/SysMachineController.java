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

import cn.hutool.core.util.StrUtil;

import cn.hutool.core.collection.CollUtil;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.enums.SelectOption;
import cn.populartech.popular.mom.util.CheckRecordExist;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysMachineEntity;
import cn.populartech.popular.mom.service.SysMachineService;
import org.apache.commons.lang3.StringUtils;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * ${tableComment}
 *
 * @author jiangchao
 * @date 2023-05-18 15:49:29
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysmachine" )
@Tag(description = "${tableComment}管理" , name = "${tableComment}" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysMachineController {

    private final  SysMachineService sysMachineService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysMachine ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R<Page<SysMachineEntity>> getsysMachinePage(Page page, SysMachineEntity sysMachine) {
//		PopularUser user = SecurityUtils.getUser();
//        LambdaQueryWrapper<SysMachineEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.like(StrUtil.isNotBlank(sysMachine.getMachineCode()),SysMachineEntity::getMachineCode,sysMachine.getMachineCode());
//		wrapper.eq(StrUtil.isNotBlank(sysMachine.getEnabled()),SysMachineEntity::getEnabled,sysMachine.getEnabled());
//		wrapper.eq(true,SysMachineEntity::getTenantId,user.getTenantId().intValue());
        return sysMachineService.getsysMachinePage(page, sysMachine);
    }


    /**
     * 通过id查询${tableComment}
     * @param machineId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{machineId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_view')" )
    public R<SysMachineEntity> getById(@PathVariable("machineId" ) Integer machineId) {
        return R.ok(sysMachineService.getById(machineId));
    }

    /**
     * 新增${tableComment}
     * @param sysMachine ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_add')" )
    public R<Boolean> save(@Valid @RequestBody SysMachineEntity sysMachine) throws Exception {
        check(sysMachine);
        return R.ok(sysMachineService.saveInfo(sysMachine));
    }

    /**
     * 修改${tableComment}
     * @param sysMachine ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody SysMachineEntity sysMachine) throws Exception {
        checkId(sysMachine);
        check(sysMachine);
        return R.ok(sysMachineService.updateInfo(sysMachine));
    }

    private void checkId(SysMachineEntity sysMachine) {
	CheckRecordExist.check(sysMachine,
			SysMachineEntity::getMachineId,
			sysMachineService::getById);
    }

    private void check(SysMachineEntity sysMachine) throws Exception {
		String mainCode = sysMachine.getMainCode();
		if (StringUtils.isBlank(mainCode)){
			throw new Exception("报工机台编码未配置，请检查！");
		}
//		String[] mainArr = mainCode.split(";");
//        // TODO 添加校验逻辑
//		StringBuffer sb = new StringBuffer();
//		for (String str : mainArr) {
//			SysMachineEntity where = new SysMachineEntity();
//			where.setMachineCode(str);
//			QueryWrapper<SysMachineEntity> wrapper = Wrappers.query(where);
//			List<SysMachineEntity> list = sysMachineService.list(wrapper);
//			if (null  == list || list.size() < 1){
//				sb.append(str).append(",");
//			}
//		}
//		if (sb.length() > 0){
//			throw new Exception("填写的报工机台编码["+sb.substring(0, sb.length()).toString()+"]，找不到对应的报工机台，请检查！");
//		}
    }


    /**
     * 通过id删除${tableComment}
     * @param ids machineId列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(sysMachineService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 获取${tableComment}的id和名称-用于下拉选择
     * 可选代码，如果不需要可以删掉
     * @param nameOrId
     * @return R
     */
	@GetMapping("/getIdAndName" )
	@Operation(summary = "获取${tableComment}的id和名称-用于下拉选择" )
	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
		SFunction<SysMachineEntity, Object> getName = SysMachineEntity::getMachineCode;
		SFunction<SysMachineEntity, Object> getId = SysMachineEntity::getMachineId;
		LambdaQueryChainWrapper<SysMachineEntity> wrapper = sysMachineService.lambdaQuery();
		if(null != nameOrId){
			wrapper.like(getName,nameOrId);
			wrapper.or().eq(getId,nameOrId);
		}
		wrapper.select(getName, getId);
		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
             
	}

	@GetMapping("/getSysMachineList" )
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public List getSysMachineList(@RequestParam("machineId") Object machineId) {
		QueryWrapper<SysMachineEntity> wrapper = new QueryWrapper<>();
		wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null != machineId){
			wrapper.like("MACHINE_CODE",machineId);
			wrapper.or().eq("MACHINE_ID",machineId);
		}
		list.addAll(sysMachineService.listMaps(wrapper));
		return list;
	}


    /**
     * 导出excel 表格
     * @param sysMachine 查询条件
     * @return excel 文件流
     */
    @Operation(summary = "导出${tableComment}" , description = "导出${tableComment}" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysmachine_export')" )
    public List<SysMachineEntity> export(SysMachineEntity sysMachine) {
        return sysMachineService.list(Wrappers.query(sysMachine));
    }
}