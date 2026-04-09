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

package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.warehouse.util.CheckRecordExist;
import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.dto.QmsIqcLotEntityExcelDto;
import cn.populartech.popular.warehouse.dto.QmsIqcLotPageReq;
import cn.populartech.popular.warehouse.dto.QmsIqcLotPageResp;
import cn.populartech.popular.warehouse.entity.QmsIqcLotEntity;
import cn.populartech.popular.warehouse.enums.QmsIqcLotEntityEnum;
import cn.populartech.popular.warehouse.service.SysPartService;
import cn.populartech.popular.warehouse.service.SysVendorService;
import cn.populartech.popular.warehouse.service.impl.QmsIqcLotServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsRtnoServiceImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 收料送检批
 *
 * @author pig
 * @date 2023-05-08 15:56:02
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/qmsIqcLot" )
@Tag(description = "收料管理-送检批" , name = "收料管理-送检批" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class QmsIqcLotController {

    private final QmsIqcLotServiceImpl qmsIqcLotService;
	private final WmsRtnoServiceImpl wmsRtnoService;
	private final SysVendorService sysVendorService;
	private final SysPartService sysPartService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param req 收料送检批
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_view')" )
    public R<Page<QmsIqcLotPageResp>> getQmsIqcLotPage(Page page, QmsIqcLotPageReq req) {
		Page<QmsIqcLotPageResp> respPage = qmsIqcLotService.getBaseMapper().page(page, req);
        return R.ok(respPage);
    }


    /**
     * 通过id查询收料送检批
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_view')" )
    public R<QmsIqcLotEntity> getById(@PathVariable("id" ) Integer id) {
        return R.ok(qmsIqcLotService.getById(id));
    }

    /**
     * 新增收料送检批
     * @param qmsIqcLot 收料送检批
     * @return R
     */
    @Operation(summary = "新增收料送检批" , description = "新增收料送检批" )
    @SysLog("新增收料送检批" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_add')" )
    public R<Boolean> save(@Valid @RequestBody QmsIqcLotEntity qmsIqcLot) {
        check(qmsIqcLot);
		qmsIqcLot.setId(null);
        return R.ok(qmsIqcLotService.save(qmsIqcLot));
    }

    /**
     * 修改收料送检批
     * @param qmsIqcLot 收料送检批
     * @return R
     */
    @Operation(summary = "修改收料送检批" , description = "修改收料送检批" )
    @SysLog("修改收料送检批" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_edit')" )
    public R<Boolean> updateById(@Valid  @RequestBody QmsIqcLotEntity qmsIqcLot) {
        checkId(qmsIqcLot);
        check(qmsIqcLot);
        return R.ok(qmsIqcLotService.updateById(qmsIqcLot));
    }

    private void checkId(QmsIqcLotEntity qmsIqcLot) {
		CheckRecordExist.check(qmsIqcLot,
			QmsIqcLotEntity::getId,
			qmsIqcLotService::getById);
    }

    private void check(QmsIqcLotEntity qmsIqcLot) {
		CheckRecordExist.check(qmsIqcLot,
				QmsIqcLotEntity::getPartId,
				sysPartService::getById);
		CheckRecordExist.check(qmsIqcLot,
				QmsIqcLotEntity::getVendorId,
				sysVendorService::getById);
		CheckRecordExist.check(qmsIqcLot,
				QmsIqcLotEntity::getRtId,
				wmsRtnoService::getById);
		boolean exists = qmsIqcLotService.lambdaQuery()
				.ne(qmsIqcLot.getId() != null, QmsIqcLotEntity::getId, qmsIqcLot.getId())
				.eq(QmsIqcLotEntity::getLotNo, qmsIqcLot.getLotNo())
				.exists();
		if (exists){
			throw new CheckedException("批次号已存在");
		}
	}


    /**
     * 通过id删除收料送检批
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除收料送检批" , description = "通过id删除收料送检批" )
    @SysLog("通过id删除收料送检批" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_del')" )
    public R<Boolean> removeById(@RequestBody Integer[] ids) {
        return R.ok(qmsIqcLotService.removeBatchByIds(CollUtil.toList(ids)));
    }


//    /**
//     * 获取收料送检批的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取收料送检批的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<QmsIqcLotEntity, Object> getName = QmsIqcLotEntity::getName;
//		SFunction<QmsIqcLotEntity, Object> getId = QmsIqcLotEntity::getId;
//		LambdaQueryChainWrapper<QmsIqcLotEntity> wrapper = qmsIqcLotService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}


    /**
	 * 导出excel 表格
	 *
	 * @param qmsIqcLot 查询条件
	 * @return excel 文件流
	 */
    @Operation(summary = "导出收料送检批" , description = "导出收料送检批" )
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_qmsIqcLot_export')" )
    public List<QmsIqcLotEntityExcelDto> export(QmsIqcLotPageReq req) {
		Page<QmsIqcLotPageResp> respPage = qmsIqcLotService.getBaseMapper().page(new Page<>(1, Integer.MAX_VALUE, false), req);
		List<QmsIqcLotEntityExcelDto> records = respPage.getRecords().stream().map(e -> {
			QmsIqcLotEntityExcelDto resp = new QmsIqcLotEntityExcelDto();
			BeanUtils.copyProperties(e, resp);
			resp.setStatus(QmsIqcLotEntityEnum.getDescByCode(e.getStatus()));
			return resp;
		}).collect(Collectors.toList());
		return records;
    }
}