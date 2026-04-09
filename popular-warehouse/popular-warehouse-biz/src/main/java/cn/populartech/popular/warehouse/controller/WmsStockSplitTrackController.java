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

import cn.populartech.popular.warehouse.service.impl.WmsStockSplitTrackServiceImpl;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;


/**
 * 库存拆分记录表
 *
 * @author pig
 * @date 2023-05-09 18:30:37
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/WmsStockSplitTrack" )
@Tag(description = "库存拆分记录表管理" , name = "库存拆分记录表" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsStockSplitTrackController {

    private final WmsStockSplitTrackServiceImpl wmsStockSplitTrackService;

//    /**
//     * 分页查询
//     * @param page 分页对象
//     * @param wmsStockSplitTrack 库存拆分记录表
//     * @return
//     */
//    @Operation(summary = "分页查询" , description = "分页查询" )
//    @GetMapping("/page" )
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_view')" )
//    public R<Page<WmsStockSplitTrackEntity>> getwmsStockSplitTrackPage(Page page, WmsStockSplitTrackEntity wmsStockSplitTrack) {
//        LambdaQueryWrapper<WmsStockSplitTrackEntity> wrapper = Wrappers.lambdaQuery();
//        return R.ok(wmsStockSplitTrackService.page(page, wrapper));
//    }


//    /**
//     * 通过id查询库存拆分记录表
//     * @param id id
//     * @return R
//     */
//    @Operation(summary = "通过id查询" , description = "通过id查询" )
//    @GetMapping("/{id}" )
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_view')" )
//    public R<WmsStockSplitTrackEntity> getById(@PathVariable("id" ) Integer id) {
//        return R.ok(wmsStockSplitTrackService.getById(id));
//    }
//
//    /**
//     * 新增库存拆分记录表
//     * @param wmsStockSplitTrack 库存拆分记录表
//     * @return R
//     */
//    @Operation(summary = "新增库存拆分记录表" , description = "新增库存拆分记录表" )
//    @SysLog("新增库存拆分记录表" )
//    @PostMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_add')" )
//    public R<Boolean> save(@Valid @RequestBody WmsStockSplitTrackEntity wmsStockSplitTrack) {
//        check(wmsStockSplitTrack);
//        return R.ok(wmsStockSplitTrackService.save(wmsStockSplitTrack));
//    }
//
//    /**
//     * 修改库存拆分记录表
//     * @param wmsStockSplitTrack 库存拆分记录表
//     * @return R
//     */
//    @Operation(summary = "修改库存拆分记录表" , description = "修改库存拆分记录表" )
//    @SysLog("修改库存拆分记录表" )
//    @PutMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_edit')" )
//    public R<Boolean> updateById(@Valid  @RequestBody WmsStockSplitTrackEntity wmsStockSplitTrack) {
//        checkId(wmsStockSplitTrack);
//        check(wmsStockSplitTrack);
//        return R.ok(wmsStockSplitTrackService.updateById(wmsStockSplitTrack));
//    }
//
//    private void checkId(WmsStockSplitTrackEntity wmsStockSplitTrack) {
//	CheckRecordExist.check(wmsStockSplitTrack,
//			WmsStockSplitTrackEntity::getId,
//			wmsStockSplitTrackService::getById);
//    }
//
//    private void check(WmsStockSplitTrackEntity wmsStockSplitTrack) {
//        // TODO 添加校验逻辑
//    }
//
//
//    /**
//     * 通过id删除库存拆分记录表
//     * @param ids id列表
//     * @return R
//     */
//    @Operation(summary = "通过id删除库存拆分记录表" , description = "通过id删除库存拆分记录表" )
//    @SysLog("通过id删除库存拆分记录表" )
//    @DeleteMapping
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_del')" )
//    public R<Boolean> removeById(@RequestBody Integer[] ids) {
//        return R.ok(wmsStockSplitTrackService.removeBatchByIds(CollUtil.toList(ids)));
//    }
//
//
//    /**
//     * 获取库存拆分记录表的id和名称-用于下拉选择
//     * 可选代码，如果不需要可以删掉
//     * @param nameOrId
//     * @return R
//     */
//	@GetMapping("/getIdAndName" )
//	@Operation(summary = "获取库存拆分记录表的id和名称-用于下拉选择" )
//	public R<List<SelectOption>> getSelectOptions(@Parameter(description = "请输入名称或者id") @RequestParam(value = "nameOrId",required = false) Object nameOrId) {
//
//               SFunction<WmsStockSplitTrackEntity, Object> getName = WmsStockSplitTrackEntity::getName;
//		SFunction<WmsStockSplitTrackEntity, Object> getId = WmsStockSplitTrackEntity::getId;
//		LambdaQueryChainWrapper<WmsStockSplitTrackEntity> wrapper = wmsStockSplitTrackService.lambdaQuery();
//		wrapper.last("limit 100");
//		if(null != nameOrId){
//			wrapper.like(getName,nameOrId);
//			wrapper.or().eq(getId,nameOrId);
//		}
//		wrapper.select(getName, getId);
//		return R.ok(wrapper.list().stream().map(e->new SelectOption(getName.apply(e),getId.apply(e))).collect(Collectors.toList()));
//
//	}
//
//
//    /**
//     * 导出excel 表格
//     * @param wmsStockSplitTrack 查询条件
//     * @return excel 文件流
//     */
//    @Operation(summary = "导出库存拆分记录表" , description = "导出库存拆分记录表" )
//    @ResponseExcel
//    @GetMapping("/export")
//    @PreAuthorize("@pms.hasPermission('warehouse_WmsStockSplitTrack_export')" )
//    public List<WmsStockSplitTrackEntity> export(WmsStockSplitTrackEntity wmsStockSplitTrack) {
//        return wmsStockSplitTrackService.list(Wrappers.query(wmsStockSplitTrack));
//    }
}