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
import com.alibaba.fastjson.JSONObject;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.GWoBaseDto;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.GWoBase;
import cn.populartech.popular.mom.service.GWoBaseService;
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
 * 工单主表
 *
 * @author pigx code generator
 * @date 2023-02-02 10:27:53
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/gwobase" )
@Tag(description = "gwobase", name = "工单主表管理")
public class GWoBaseController {

    private final  GWoBaseService gWoBaseService;

    /**
     * 分页查询
     * @param page 分页对象getPdlineList
     * @param gWoBase 工单主表
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_gwobase_view')" )
    public R getGWoBasePage(Page page, GWoBase gWoBase) {
//		GWoBase queryModel = new  GWoBase();
//		if(null !=gWoBase.getPartId() && 0!=gWoBase.getPartId()){
//			queryModel.setPartId(gWoBase.getPartId());
//		}
//		if(null !=gWoBase.getDefaultPdlineId() && 0!=gWoBase.getDefaultPdlineId()){
//			queryModel.setDefaultPdlineId(gWoBase.getDefaultPdlineId());
//		}
//		if(null !=gWoBase.getDefaultPdlineId() && 0!=gWoBase.getDefaultPdlineId()){
//			queryModel.setDefaultPdlineId(gWoBase.getDefaultPdlineId());
//		}
//		PopularUser user = SecurityUtils.getUser();
//		queryModel.setTenantId(user.getTenantId().intValue());
//		QueryWrapper baseQueryWrapper = Wrappers.query(queryModel);
//
//		if(!StringUtil.isEmpty(gWoBase.getWorkOrder())){
//			baseQueryWrapper.like("work_order",gWoBase.getWorkOrder());
//		}
//		if(!StringUtil.isEmpty(gWoBase.getWoType())){
//			baseQueryWrapper.like("wo_type",gWoBase.getWoType());
//		}
//		if(!StringUtil.isEmpty(gWoBase.getWoType())){
//			baseQueryWrapper.like("wo_type",gWoBase.getWoType());
//		}

        return R.ok(gWoBaseService.getGWoBasePage(page, gWoBase));
    }


    /**
     * 通过id查询工单主表
     * @param workOrder id
     * @return R
     */
    @GetMapping("/{workOrder}" )
    @PreAuthorize("@pms.hasPermission('mom_gwobase_view')" )
    public R getById(@PathVariable("workOrder" ) String workOrder) {
        return R.ok(gWoBaseService.getById(workOrder));
    }

    /**
     * 新增工单主表
     * @param gWoBase 工单主表
     * @return R
     */
    @SysLog("新增工单主表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_gwobase_add')" )
    public R save(@RequestBody GWoBaseDto gWoBase) {
        return gWoBaseService.saveInfo(gWoBase);
    }

    /**
     * 修改工单主表
     * @param gWoBase 工单主表
     * @return R
     */
    @SysLog("修改工单主表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_gwobase_edit')" )
    public R updateById(@RequestBody GWoBaseDto gWoBase) {
        return R.ok(gWoBaseService.updateInfo(gWoBase));
    }

	/**
	 * 通过id删除工单主表
	 * @param ids ${pk.attrName}列表
	 * @return R
	 */
	@Operation(summary = "通过id删除工单主表" , description = "通过id删除工单主表" )
	@SysLog("通过id删除工单主表" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_gwobase_del')" )
	public R<Boolean> removeById(@RequestBody String[] ids) {
		return R.ok(gWoBaseService.removeBatchByIds(CollUtil.toList(ids)));
	}


	/**
     * 导出excel 表格
     * @param gWoBase 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_gwobase_export')" )
    public List<GWoBase> export(GWoBase gWoBase) {
        return gWoBaseService.list(Wrappers.query(gWoBase));
    }

    @Inner(value = false)
	@GetMapping("/getGwoBaseList")
	public List getGwoBaseList(@RequestParam("workOrder") Object workOrder) {
		PopularUser user = SecurityUtils.getUser();
		GWoBase gWoBase = new GWoBase();
		///gWoBase.setTenantId(user.getTenantId().intValue());
		QueryWrapper<GWoBase> wrapper = Wrappers.query(gWoBase);

		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=workOrder){
			wrapper.like("work_order",workOrder);
		}
		list.addAll(gWoBaseService.listMaps(wrapper));
		return list;
	}


	@GetMapping("/getPkspecByWorkorder" )
	@Inner(value = false)
	public R getPkspecByWorkorder(  String workOrder) {
		return gWoBaseService.getPkspecByWorkorder(workOrder);
	}

	@Operation(summary = "包装提交接口")
	@PostMapping("/submitPkspecInfo" )
	@Inner(value = false)
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject submitPkspecInfo(@RequestBody JSONObject object) throws Exception {
	//	JSONObject result = new JSONObject();
		return  gWoBaseService.submitPkspecInfo(object);
	}

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/getPkspecNumber" )
	@Inner(value = false)
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject getPkspecNumber(@RequestBody JSONObject object) throws Exception {
		//	JSONObject result = new JSONObject();
		return  gWoBaseService.getPkspecNumber(object);
	}

	@Operation(summary = "根据料号或者料号id获取料号列表")
	@PostMapping("/bindingMacInfo" )
	@Inner(value = false)
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject bindingMacInfo(@RequestBody JSONObject object) throws Exception {
		//	JSONObject result = new JSONObject();
		return  gWoBaseService.bindingMacInfo(object);
	}

	@PostMapping("/getPakeListByWorkorder" )
	@Inner(value = false)
//	@PreAuthorize("@pms.hasPermission('generator_enterprise_view')" )
	public JSONObject getPakeListByWorkorder(@RequestBody JSONObject object) throws Exception {
		//	JSONObject result = new JSONObject();
		return  gWoBaseService.getPakeListByWorkorder(object);
	}


}