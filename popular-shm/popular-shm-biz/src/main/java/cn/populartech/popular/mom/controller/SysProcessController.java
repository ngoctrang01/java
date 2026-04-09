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
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.dto.SysProcessDto;
import cn.populartech.popular.mom.entity.SysOperateType;
import cn.populartech.popular.mom.entity.SysProcess;
import cn.populartech.popular.mom.service.SysOperateTypeService;
import cn.populartech.popular.mom.service.SysProcessService;
import cn.populartech.popular.mom.service.WmsMaterialRecordService;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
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
 * @date 2022-12-27 14:34:52
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysprocess" )

@Tag(description = "sysprocess", name = "管理")
public class SysProcessController {

    private final SysProcessService sysProcessService;

	private final SysOperateTypeService sysOperateTypeService;

	private final WmsMaterialRecordService recordService;
    /**
     * 分页查询
     * @param page 分页对象
     * @return
     */

    @GetMapping("/page" )
    //@PreAuthorize("@pms.hasPermission('mom_sysprocess_view')" )
    public R getSysProcessPage(Page page, SysProcessDto sysProcessDto) {
		return R.ok(sysProcessService.getSysProcessByPage(page,sysProcessDto));
    }


    /**
     * 通过id查询
     * @param processId id
     * @return R
     */

    @GetMapping("/{processId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysprocess_view')" )
    public R getById(@PathVariable("processId" ) Integer processId) {
        return R.ok(sysProcessService.getById(processId));
    }

    /**
     * 新增
     * @param sysProcess 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysprocess_add')" )
    public R save(@RequestBody SysProcess sysProcess) {
		String processCode =sysProcess.getProcessCode();
		if(StringUtils.isEmpty(processCode)) {
			return R.failed("制程代码不能为空！");
		}
		if(StringUtils.isEmpty(sysProcess.getProcessName())) {
			return R.failed("制程名称不能为空！");
		}
//		if(null == sysProcess.getOperateId()) {
//			return R.failed("制程类型不能为空！");
//		}
//		if(null == sysProcess.getWarehouseId()){
//			return R.failed("仓库不能为空！");
//		}
		PopularUser user = SecurityUtils.getUser();
		SysProcess queryModel = new SysProcess();
		queryModel.setTenantId(user.getTenantId());
		queryModel.setProcessCode(processCode);
		queryModel.setStageId(sysProcess.getStageId());
		QueryWrapper<SysProcess> queryWrapper = Wrappers.query(queryModel);
		List<SysProcess> list = sysProcessService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
			return R.failed("制程代码已存在，请修改代码！");
		}
    	return R.ok(sysProcessService.saveSysProcess(sysProcess));
    }

    /**
     * 修改
     * @param sysProcess 
     * @return R
     */

    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysprocess_edit')" )
    public R updateById(@RequestBody SysProcess sysProcess) {
        return R.ok(sysProcessService.updateSysprocess(sysProcess));
    }


	/**
	 * 通过id删除${tableComment}
	 * @param ids processId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysprocess_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysProcessService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysProcess 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysprocess_export')" )
    public List<SysProcess> export(SysProcess sysProcess) {
        return sysProcessService.list(Wrappers.query(sysProcess));
    }


	@GetMapping("/getProcessByName")
	public List getProcessByName(@RequestParam("processName") String processName) {
		PopularUser user = SecurityUtils.getUser();
		SysProcess process = new SysProcess();
		process.setTenantId(user.getTenantId());
		QueryWrapper<SysProcess> wrapper = Wrappers.query(process);
		List<Map<String, Object>> list = new ArrayList<>();
		if(!StringUtil.isEmpty(processName)){
			wrapper.like("process_name",processName).or().eq("process_id",processName);
		}
		list.addAll(sysProcessService.listMaps(wrapper));
		return list;
	}

	@GetMapping("/getProcessByPdlineId")
	public List getProcessByPdlineId(@RequestParam("pdlineId") String pdlineId,@RequestParam("processName") String processName) {
		return sysProcessService.getProcessByPdlineId(pdlineId,processName);
	}


	@GetMapping("/getOperateTypeByName")
	public List getOperateTypeByName(@RequestParam("operateId") Object operateId, @RequestParam("ids") String ids) {
		PopularUser user = SecurityUtils.getUser();
		SysOperateType operateType = new SysOperateType();
		operateType.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysOperateType> wrapper = Wrappers.query(operateType);
		List<Map<String, Object>> list = new ArrayList<>();
		if(StringUtils.isNotEmpty((String)operateId)){
			wrapper.like("type_name",operateId).or().eq("operate_id",operateId);
		}
		if (StringUtils.isNotEmpty(ids)){
			String[] str = ids.split(",");
			wrapper.in("type_name", str);
		}
		list.addAll(sysOperateTypeService.listMaps(wrapper));
		return list;
	}

	@GetMapping("/getProcessList")
	public JSONObject getProcessList(@RequestParam("lotNo") String lotNo) {

		return recordService.getRecordList(lotNo);
	}

	@Operation(summary = "获取qc类型制程下拉列表")
	@GetMapping("/getListByQcOperateType")
	public R<List<BasePullDownVo>> getListByQcOperateType(BasePullDownVo req){
		return R.ok(sysProcessService.getListByQcOperateType(req));
	}

}
