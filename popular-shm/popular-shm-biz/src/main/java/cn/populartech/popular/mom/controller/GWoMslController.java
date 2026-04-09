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
import cn.populartech.popular.mom.util.ExcelUtil;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.GWoMsl;
import cn.populartech.popular.mom.service.GWoMslService;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * 料站表表头
 *
 * @author pigx code generator
 * @date 2023-02-03 15:45:26
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/gwomsl" )
@Tag(description = "gwomsl", name = "料站表表头管理")
public class GWoMslController {

    private final  GWoMslService gWoMslService;
	private static Logger logger = LoggerFactory.getLogger(GWoMslController.class);
    /**
     * 分页查询
     * @param page 分页对象
     * @param gWoMsl 料站表表头
     * @return
     */

    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_gwomsl_view')" )
    public R getGWoMslPage(Page page, GWoMsl gWoMsl) {
//		GWoMsl queryModel = new  GWoMsl();
//
//		if(null !=gWoMsl.getSide() && 0!=gWoMsl.getSide()){
//			queryModel.setSide(gWoMsl.getSide());
//		}
//		if(StringUtil.isNotEmpty(gWoMsl.getStatus()) ){
//			queryModel.setStatus(gWoMsl.getStatus());
//		}
//		if(null != gWoMsl.getPartId()&& 0!=gWoMsl.getPartId() ){
//			queryModel.setPartId(gWoMsl.getPartId());
//		}
//
//		if(null != gWoMsl.getMachineId()&& 0!=gWoMsl.getMachineId() ){
//			queryModel.setMachineId(gWoMsl.getMachineId());
//		}
//
//		PopularUser user = SecurityUtils.getUser();
//		queryModel.setTenantId(user.getTenantId().intValue());
//		QueryWrapper mslQueryWrapper = Wrappers.query(queryModel);
//
//
//		if(!StringUtil.isEmpty(gWoMsl.getWorkOrder())){
//			mslQueryWrapper.like("work_order",gWoMsl.getWorkOrder());
//		}

    	return R.ok(gWoMslService.getGWoMslPage(page,gWoMsl));
    }


    /**
     * 通过id查询料站表表头
     * @param woSequence id
     * @return R
     */
    @GetMapping("/{woSequence}" )
    @PreAuthorize("@pms.hasPermission('mom_gwomsl_view')" )
    public R getById(@PathVariable("woSequence" ) String woSequence) {
        return R.ok(gWoMslService.getById(woSequence));
    }

    /**
     * 新增料站表表头
     * @param gWoMsl 料站表表头
     * @return R
     */
    @SysLog("新增料站表表头" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_gwomsl_add')" )
    public R save(@RequestBody GWoMsl gWoMsl) {
        return R.ok(gWoMslService.saveInfo(gWoMsl));
    }

    /**
     * 修改料站表表头
     * @param gWoMsl 料站表表头
     * @return R
     */
    @SysLog("修改料站表表头" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_gwomsl_edit')" )
    public R updateById(@RequestBody GWoMsl gWoMsl) {
        return R.ok(gWoMslService.updateInfo(gWoMsl));
    }


	/**
	 * 通过id删除料站表表头
	 * @param ids woSequence列表
	 * @return R
	 */
	@Operation(summary = "通过id删除料站表表头" , description = "通过id删除料站表表头" )
	@SysLog("通过id删除料站表表头" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_gwomsl_del')" )
	public R<Boolean> removeById(@RequestBody String[] ids) {
		return R.ok(gWoMslService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param gWoMsl 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_gwomsl_export')" )
    public List<GWoMsl> export(GWoMsl gWoMsl) {
        return gWoMslService.list(Wrappers.query(gWoMsl));
    }


	@RequestMapping(value = "/mslDetailImportExcel", method = RequestMethod.POST)
	@PreAuthorize("@pms.hasPermission('mom_gwomsl_exportin')" )
	public R importExcel(@RequestParam("excelFile") MultipartFile excelFile) throws Exception {
		String name = excelFile.getOriginalFilename();
		logger.info("处理excel文件>>>>>>>"+name);
		gWoMslService.dealExcel(excelFile.getInputStream());

		return R.ok();
	}

	@RequestMapping(value = "/excelTemplate", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Resource> excel2007Export(HttpServletResponse response, HttpServletRequest request) {
		try {
			ClassPathResource cpr = new ClassPathResource("/template/mslDetail.xlsx");
			InputStream is = cpr.getInputStream();
			Workbook workbook = new XSSFWorkbook(is);
			String fileName = "mslDetail.xlsx";
			ExcelUtil.downLoadExcel(fileName, response, workbook);
		} catch (FileNotFoundException e) {
			logger.error(e.getLocalizedMessage());
		} catch (IOException e) {
			logger.error(e.getLocalizedMessage());
		}
		return new ResponseEntity<Resource>(HttpStatus.OK);
	}
}
