package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderdetailEntity;
import cn.populartech.popular.warehouse.service.WmsTransferOrderdetailService;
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
 * 调拨单详情
 *
 * @author popular
 * @date 2025-03-14 16:30:37
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsTransferOrderdetail" )
@Tag(description = "wmsTransferOrderdetail" , name = "调拨单详情管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsTransferOrderdetailController {

    private final WmsTransferOrderdetailService wmsTransferOrderdetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsTransferOrderdetail 调拨单详情
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_view')" )
    public R getWmsTransferOrderdetailPage(@ParameterObject Page page,@ParameterObject WmsTransferOrderdetailEntity wmsTransferOrderdetail) {
        LambdaQueryWrapper<WmsTransferOrderdetailEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsTransferOrderdetailService.getWmsTransferOrderdetailPage(page, wmsTransferOrderdetail));
    }


    /**
     * 通过id查询调拨单详情
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsTransferOrderdetailService.getById(id));
    }

    /**
     * 新增调拨单详情
     * @param wmsTransferOrderdetail 调拨单详情
     * @return R
     */
    @Operation(summary = "新增调拨单详情" , description = "新增调拨单详情" )
    @SysLog("新增调拨单详情" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_add')" )
    public R save(@RequestBody WmsTransferOrderdetailEntity wmsTransferOrderdetail) {
		PopularUser user = SecurityUtils.getUser();
		wmsTransferOrderdetail.setTenantId(user.getTenantId().intValue());
        return R.ok(wmsTransferOrderdetailService.save(wmsTransferOrderdetail));
    }

    /**
     * 修改调拨单详情
     * @param wmsTransferOrderdetail 调拨单详情
     * @return R
     */
    @Operation(summary = "修改调拨单详情" , description = "修改调拨单详情" )
    @SysLog("修改调拨单详情" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_edit')" )
    public R updateById(@RequestBody WmsTransferOrderdetailEntity wmsTransferOrderdetail) {
		PopularUser user = SecurityUtils.getUser();
		wmsTransferOrderdetail.setUpdateTime(LocalDateTime.now());
		wmsTransferOrderdetail.setUpdateUser(user.getId().intValue());
        return R.ok(wmsTransferOrderdetailService.updateById(wmsTransferOrderdetail));
    }

    /**
     * 通过id删除调拨单详情
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除调拨单详情" , description = "通过id删除调拨单详情" )
    @SysLog("通过id删除调拨单详情" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsTransferOrderdetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsTransferOrderdetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrderdetail_export')" )
    public List<WmsTransferOrderdetailEntity> export(WmsTransferOrderdetailEntity wmsTransferOrderdetail) {
        return wmsTransferOrderdetailService.list(Wrappers.query(wmsTransferOrderdetail));
    }
}