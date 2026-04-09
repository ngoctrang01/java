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
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysScraper;
import cn.populartech.popular.mom.service.SysScraperService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-17 19:19:54
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysscraper" )
@Tag(description = "sysscraper", name = "管理")
public class SysScraperController {

    private final  SysScraperService sysScraperService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysScraper 
     * @return
     */
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysscraper_view')" )
    public R getSysScraperPage(Page page, SysScraper sysScraper) {
		SysScraper scraper = new  SysScraper();
		if(!StringUtil.isEmpty(sysScraper.getEnabled())){
			scraper.setEnabled(sysScraper.getEnabled());
		}
		PopularUser user = SecurityUtils.getUser();
		scraper.setTenantId(user.getTenantId().intValue());
		QueryWrapper scraperQueryWrapper = Wrappers.query(scraper);
		if(!StringUtil.isEmpty(sysScraper.getScraperCode())){
			scraperQueryWrapper.like("scraper_code",sysScraper.getScraperCode());
		}
        return R.ok(sysScraperService.page(page,scraperQueryWrapper));
    }


    /**
     * 通过id查询
     * @param scraperId id
     * @return R
     */
    @GetMapping("/{scraperId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysscraper_view')" )
    public R getById(@PathVariable("scraperId" ) Integer scraperId) {
        return R.ok(sysScraperService.getById(scraperId));
    }

    /**
     * 新增
     * @param sysScraper 
     * @return R
     */
    @SysLog("新增" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysscraper_add')" )
    public R save(@RequestBody SysScraper sysScraper) {
        return sysScraperService.saveScraper(sysScraper);
    }

    /**
     * 修改
     * @param sysScraper 
     * @return R
     */
    @SysLog("修改" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysscraper_edit')" )
    public R updateById(@RequestBody SysScraper sysScraper) {
        return R.ok(sysScraperService.updateScraper(sysScraper));
    }


	/**
	 * 通过id删除${tableComment}
	 * @param ids scraperId列表
	 * @return R
	 */
	@Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
	@SysLog("通过id删除${tableComment}" )
	@DeleteMapping
	@PreAuthorize("@pms.hasPermission('mom_sysscraper_del')" )
	public R<Boolean> removeById(@RequestBody Integer[] ids) {
		return R.ok(sysScraperService.removeBatchByIds(CollUtil.toList(ids)));
	}
    /**
     * 导出excel 表格
     * @param sysScraper 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysscraper_export')" )
    public List<SysScraper> export(SysScraper sysScraper) {
        return sysScraperService.list(Wrappers.query(sysScraper));
    }
}
