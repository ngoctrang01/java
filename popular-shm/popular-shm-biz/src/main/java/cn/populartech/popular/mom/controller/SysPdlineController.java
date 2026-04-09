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
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.base.BasePullDownVo;
import cn.populartech.popular.mom.dto.QueryListDto;
import cn.populartech.popular.mom.dto.TerminalDto;
import cn.populartech.popular.mom.pdline.PullDownTreminalVo;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPdline;
import cn.populartech.popular.mom.service.SysPdlineService;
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
 * @date 2023-01-11 16:46:39
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/syspdline" )

@Tag(description = "syspdline", name = "管理")
public class SysPdlineController {

    private final  SysPdlineService sysPdlineService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPdline 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_syspdline_view')" )
    public R getSysPdlinePage(Page page, SysPdline sysPdline) {
		return sysPdlineService.getSysPdlinePage(page,sysPdline);
    }


    /**
     * 通过id查询
     * @param pdlineId id
     * @return R
     */

    @GetMapping("/{pdlineId}" )
    @PreAuthorize("@pms.hasPermission('mom_syspdline_view')" )
    public R getById(@PathVariable("pdlineId" ) Integer pdlineId) {
        return R.ok(sysPdlineService.getById(pdlineId));
    }

    /**
     * 新增
     * @param sysPdline 
     * @return R
     */

    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_syspdline_add')" )
    public R save(@RequestBody SysPdline sysPdline) {
        return sysPdlineService.savePdline(sysPdline);
    }

    /**
     * 修改
     * @param sysPdline 
     * @return R
     */

    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_syspdline_edit')" )
    public R updateById(@RequestBody SysPdline sysPdline) {
        return R.ok(sysPdlineService.updatePdline(sysPdline));
    }




	/**
	 * 通过id删除${tableComment}
	 * @param ids pdlineId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_syspdline_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysPdlineService.removeBatchByIds(CollUtil.toList(ids)));
	}

    /**
     * 导出excel 表格
     * @param sysPdline 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_syspdline_export')" )
    public List<SysPdline> export(SysPdline sysPdline) {
        return sysPdlineService.list(Wrappers.query(sysPdline));
    }


	@Inner(value = false)
	@GetMapping("/getPdlineList")
	public List getPdlineList(@RequestParam("pdlineId") Object pdlineId) {
		PopularUser user = SecurityUtils.getUser();
		SysPdline sysPdline = new SysPdline();
		if(null !=user){
			sysPdline.setTenantId(user.getTenantId().intValue());
		}
		QueryWrapper<SysPdline> wrapper = Wrappers.query(sysPdline);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=pdlineId){
			wrapper.like("pdline_name",pdlineId).or().eq("pdline_id",pdlineId);
		}
		list.addAll(sysPdlineService.listMaps(wrapper));
		return list;
	}


	@Inner(value = false)
	@GetMapping("/getPdlineLists")
	public List getPdlineLists( QueryListDto listDto) {
		SysPdline sysPdline = new SysPdline();
		sysPdline.setTenantId(Integer.valueOf(listDto.getTenantId()));
		sysPdline.setFactoryId(listDto.getFactoryId());
		QueryWrapper<SysPdline> wrapper = Wrappers.query(sysPdline);
		List<Map<String, Object>> list = new ArrayList<>();

		if(null !=listDto.getValue()){
			wrapper.like("pdline_name",listDto.getValue()).or().eq("pdline_id",listDto.getValue());

		}
		list.addAll(sysPdlineService.listMaps(wrapper));
		return list;
	}



	@GetMapping("/getAllProcess" )
	public R getAllProcess() {
		return R.ok(sysPdlineService.getAllProcess());
	}

	@Inner(value = false)
	@PostMapping("/getAllTerminal" )
	public R getAllProcess(@RequestBody JSONObject jsonParam) {
		return R.ok(sysPdlineService.getAllTerminal(jsonParam));
	}

	@PostMapping("/getTerminalByProcess" )
	@Inner(value =false)
	public R getTerminalByProcess(@RequestBody JSONObject jsonParam) {
		return R.ok(sysPdlineService.getTerminalByProcess(jsonParam));
	}

	@PostMapping("/saveTerminal")
	public R saveTerminal(@RequestBody JSONObject jsonParam){
		sysPdlineService.saveTerminal(jsonParam);
    	return R.ok();
	}
	@GetMapping("/getTreminalByPdlineId")
	public List getTreminalByPdlineId(@RequestParam("pdlineId") Object pdlineId){
		return sysPdlineService.getTreminalByPdlineId(pdlineId);
	}

	@GetMapping("/getOperTypeList")
	public List getOperTypeList(){
		return sysPdlineService.getOperTypeList();
	}

	@PostMapping("/pullDownTreminal")
	public List<BasePullDownVo> pullDownTreminal(PullDownTreminalVo req) {
		List<BasePullDownVo> res = sysPdlineService.pullDownTreminal(req);
		return res;
	}

}
