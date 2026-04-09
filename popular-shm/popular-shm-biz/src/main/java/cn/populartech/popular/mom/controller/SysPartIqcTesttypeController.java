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

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.SysPartIqcTesttypePageReq;
import cn.populartech.popular.mom.dto.SysPartIqcTesttypePageResp;
import cn.populartech.popular.mom.entity.SysPartIqcTestitemEntity;
import cn.populartech.popular.mom.entity.SysPartIqcTesttypeEntity;
import cn.populartech.popular.mom.entity.SysTestItem;
import cn.populartech.popular.mom.service.SysQcSamplingPlanService;
import cn.populartech.popular.mom.service.SysTestItemTypeService;
import cn.populartech.popular.mom.service.impl.SysPartIqcTestitemServiceImpl;
import cn.populartech.popular.mom.service.impl.SysPartIqcTesttypeServiceImpl;
import cn.populartech.popular.mom.service.impl.SysPartIqcVendorRuleService;
import cn.populartech.popular.mom.service.impl.SysTestItemServiceImpl;
import cn.populartech.popular.mom.util.CheckRecordExist;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;


/**
 * IQC测试项目管理-大项表单
 *
 * @author pig
 * @date 2023-04-25 18:24:35
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartIqcTesttype" )
@Tag(description = "品质资料-IQC测试项目管理-大项表单" , name = "品质资料-IQC测试项目管理-大项表单管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartIqcTesttypeController {

	private final SysPartIqcTesttypeServiceImpl sysPartIqcTesttypeService;
	private final SysPartIqcVendorRuleService sysPartIqcVendorRuleService;
	private final SysTestItemTypeService sysTestItemTypeService;
	private final SysTestItemServiceImpl sysTestItemService;
	private final SysQcSamplingPlanService sysQcSamplingPlanService;
	private final SysPartIqcTestitemServiceImpl partIqcTestitemService;

	/**
	 * 分页查询
	 * @param req 分页对象
	 * @param req IQC测试项目管理-大项表单
	 * @return
	 */
	@Operation(summary = "分页查询" , description = "分页查询" )
	@GetMapping("/page" )
	@PreAuthorize("@pms.hasPermission('mom_sysPartIqcTesttype_view')" )
	public R<Page<SysPartIqcTesttypePageResp>> getSysPartIqcTesttypePage(Page page, @Valid SysPartIqcTesttypePageReq req) {

		Page<SysPartIqcTesttypePageResp> respPage= sysPartIqcTesttypeService.getBaseMapper().getPage(page,req);
		return R.ok(respPage);
	}


	/**
	 * 通过id查询IQC测试项目管理-大项表单
	 * @param id id
	 * @return R
	 */
	@Operation(summary = "通过id查询" , description = "通过id查询" )
	@GetMapping("/{id}" )
	@PreAuthorize("@pms.hasPermission('mom_sysPartIqcTesttype_view')" )
	public R<SysPartIqcTesttypeEntity> getById(@PathVariable("id" ) Integer id) {
		return R.ok(sysPartIqcTesttypeService.getById(id));
	}

	/**
	 * 新增IQC测试项目管理-大项表单
	 * @param sysPartIqcTesttype IQC测试项目管理-大项表单
	 * @return R
	 */
	@Operation(summary = "新增IQC测试项目管理-大项表单" , description = "新增IQC测试项目管理-大项表单" )
	@SysLog("新增IQC测试项目管理-大项表单" )
	@PostMapping
	@PreAuthorize("@pms.hasPermission('mom_sysPartIqcTesttype_add')" )
	@Transactional
	public R<Boolean> save(@Valid @RequestBody SysPartIqcTesttypeEntity sysPartIqcTesttype) {
		check(sysPartIqcTesttype);
		sysPartIqcTesttype.setId(null);
		Integer recid =sysPartIqcTesttype.getRecid();
		Integer itemTypeId= sysPartIqcTesttype.getItemTypeId();
		PopularUser user = SecurityUtils.getUser();
		sysPartIqcTesttype.setTenantId(user.getTenantId().intValue());

		//查 sys_test_item
		SysTestItem item = new SysTestItem();
		item.setItemTypeId(itemTypeId);
		item.setEnabled("Y");
		 Wrapper<SysTestItem> wrapper = Wrappers.query(item);
		List<SysTestItem> itemList = sysTestItemService.list(wrapper);
		//写sys_part_iqc_testitem
		if(null != itemList && itemList.size()>0){
			List<SysPartIqcTestitemEntity> entitieList = new ArrayList<>();
				for(SysTestItem itemBean : itemList){
					SysPartIqcTestitemEntity entity = new SysPartIqcTestitemEntity();
					entity.setTenantId(user.getTenantId().intValue());
					entity.setCreateUserid(user.getId().intValue());
					entity.setRecid(recid);
					entity.setItemTypeId(itemTypeId);
					entity.setItemId(itemBean.getItemId());
				//	entitieList.add(entity);
					try{
						partIqcTestitemService.save(entity);
					}catch (Exception e){

					}
				}
			//partIqcTestitemService.saveBatch(entitieList);
		}
		return R.ok(sysPartIqcTesttypeService.save(sysPartIqcTesttype));
	}

	private void check(SysPartIqcTesttypeEntity sysPartIqcTesttype) {

		//CheckRecordExist.check(sysPartIqcTesttype,
		//		SysPartIqcTesttypeEntity::getItemTypeId,
		//		sysTestItemTypeService::getById);
		//
		//CheckRecordExist.check(sysPartIqcTesttype,
		//		SysPartIqcTesttypeEntity::getSamplingId,
		//		sysQcSamplingPlanService::getById);
		//
		//CheckRecordExist.check(sysPartIqcTesttype,
		//		SysPartIqcTesttypeEntity::getRecid,
		//		sysPartIqcVendorRuleService::getById);

		boolean itemTypeRepeat = sysPartIqcTesttypeService.lambdaQuery()
				.ne(sysPartIqcTesttype.getId() != null, SysPartIqcTesttypeEntity::getId, sysPartIqcTesttype.getId())
				.eq(SysPartIqcTesttypeEntity::getItemTypeId, sysPartIqcTesttype.getItemTypeId())
				.eq(SysPartIqcTesttypeEntity::getRecid, sysPartIqcTesttype.getRecid())
				.count() > 0;

		if (itemTypeRepeat) {
			throw new CheckedException("测试类型已经存在");
		}



	}

	/**
	 * 修改IQC测试项目管理-大项表单
	 * @param sysPartIqcTesttype IQC测试项目管理-大项表单
	 * @return R
	 */
	@Operation(summary = "修改IQC测试项目管理-大项表单" , description = "修改IQC测试项目管理-大项表单" )
	@SysLog("修改IQC测试项目管理-大项表单" )
	@PutMapping
	@PreAuthorize("@pms.hasPermission('sys_qcsamplingplan_edit')" )
	public R<Boolean> updateById(@Valid  @RequestBody SysPartIqcTesttypeEntity sysPartIqcTesttype) {
//		checkId(sysPartIqcTesttype);
//		check(sysPartIqcTesttype);
		return R.ok(sysPartIqcTesttypeService.updateById(sysPartIqcTesttype));
	}

	private void checkId(SysPartIqcTesttypeEntity sysPartIqcTesttype) {
		CheckRecordExist.check(sysPartIqcTesttype,
				SysPartIqcTesttypeEntity::getId,
				sysPartIqcTesttypeService::getById);
	}

	/**
	 * 通过id删除IQC测试项目管理-大项表单
	 * @param ids id列表
	 * @return R
	 */
	@Operation(summary = "通过id删除IQC测试项目管理-大项表单" , description = "通过id删除IQC测试项目管理-大项表单" )
	@SysLog("通过id删除IQC测试项目管理-大项表单" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('sy_sqcsamplingplan_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		if (ids==null || ids.length == 0) {
			throw new CheckedException("请选择要删除的记录");
		}
		return R.ok(sysPartIqcTesttypeService.removeBatchByIds(CollUtil.toList(ids)));
	}


//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取IQC测试项目管理-大项表单的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrderId) {
//		SFunction<SysPartIqcTesttypeEntity, Object> getId = SysPartIqcTesttypeEntity::getId;
//		LambdaQueryChainWrapper<SysPartIqcTesttypeEntity> wrapper = sysPartIqcTesttypeService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrderId){
//			wrapper.or().eq(getId,nameOrderId);
//		}
//		wrapper.select( getId);
//		return R.ok(sysPartIqcTesttypeService.list(wrapper).stream().map(e->new SelectOption(getId.apply(e),getId.apply(e))).collect(Collectors.toList()));
//	}
//
//
//	/**
//	 * 导出excel 表格
//	 * @param sysPartIqcTesttype 查询条件
//	 * @return excel 文件流
//	 */
//	@Operation(summary = "导出IQC测试项目管理-大项表单" , description = "导出IQC测试项目管理-大项表单" )
//	@ResponseExcel
//	@GetMapping("/export")
//	@PreAuthorize("@pms.hasPermission('mom_sysPartIqcTesttype_export')" )
//	public List<SysPartIqcTesttypeEntity> export(SysPartIqcTesttypeEntity sysPartIqcTesttype) {
//		return sysPartIqcTesttypeService.list(Wrappers.query(sysPartIqcTesttype));
//	}
}