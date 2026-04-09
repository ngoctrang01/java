package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsDocumentDetailEntity;
import cn.populartech.popular.warehouse.service.WmsDocumentDetailService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 单据详情
 *
 * @author popular
 * @date 2025-02-23 18:17:59
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsDocumentDetail" )
@Tag(description = "wmsDocumentDetail" , name = "单据详情管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsDocumentDetailController {

    private final WmsDocumentDetailService wmsDocumentDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsDocumentDetail 单据详情
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_view')" )
    public R getWmsDocumentDetailPage(@ParameterObject Page page,@ParameterObject WmsDocumentDetailEntity wmsDocumentDetail) {
       // LambdaQueryWrapper<WmsDocumentDetailEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsDocumentDetailService.getWmsDocumentDetailPage(page, wmsDocumentDetail));
    }


    /**
     * 通过id查询单据详情
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsDocumentDetailService.getById(id));
    }

    /**
     * 新增单据详情
     * @param wmsDocumentDetail 单据详情
     * @return R
     */
    @Operation(summary = "新增单据详情" , description = "新增单据详情" )
    @SysLog("新增单据详情" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_add')" )
    public R save(@RequestBody WmsDocumentDetailEntity wmsDocumentDetail) {
		PopularUser user = SecurityUtils.getUser();
		wmsDocumentDetail.setTenantId(user.getTenantId().intValue());
		wmsDocumentDetail.setCreateId(user.getId().intValue());
        return R.ok(wmsDocumentDetailService.save(wmsDocumentDetail));
    }

    /**
     * 修改单据详情
     * @param wmsDocumentDetail 单据详情
     * @return R
     */
    @Operation(summary = "修改单据详情" , description = "修改单据详情" )
    @SysLog("修改单据详情" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_edit')" )
    public R updateById(@RequestBody WmsDocumentDetailEntity wmsDocumentDetail) {
		PopularUser user = SecurityUtils.getUser();
		wmsDocumentDetail.setUpdateTime(LocalDateTime.now());
		wmsDocumentDetail.setUpdateId(user.getId().intValue());
        return R.ok(wmsDocumentDetailService.updateById(wmsDocumentDetail));
    }

    /**
     * 通过id删除单据详情
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除单据详情" , description = "通过id删除单据详情" )
    @SysLog("通过id删除单据详情" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsDocumentDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsDocumentDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsDocumentDetail_export')" )
    public List<WmsDocumentDetailEntity> export(WmsDocumentDetailEntity wmsDocumentDetail) {
        return wmsDocumentDetailService.list(Wrappers.query(wmsDocumentDetail));
    }
}