package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsOutStockEntity;
import cn.populartech.popular.warehouse.service.WmsOutStockService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 成品出库表
 *
 * @author pig
 * @date 2023-10-09 17:14:44
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsOutStock" )
@Tag(description = "wmsOutStock" , name = "成品出库表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsOutStockController {

    private final  WmsOutStockService wmsOutStockService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsOutStock 成品出库表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_view')" )
    public R getWmsOutStockPage(@ParameterObject Page page,@ParameterObject WmsOutStockEntity wmsOutStock) {
        LambdaQueryWrapper<WmsOutStockEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsOutStockService.page(page, wrapper));
    }


    /**
     * 通过id查询成品出库表
     * @param outId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{outId}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_view')" )
    public R getById(@PathVariable("outId" ) Integer outId) {
        return R.ok(wmsOutStockService.getById(outId));
    }

    /**
     * 新增成品出库表
     * @param wmsOutStock 成品出库表
     * @return R
     */
    @Operation(summary = "新增成品出库表" , description = "新增成品出库表" )
    @SysLog("新增成品出库表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_add')" )
    public R save(@RequestBody WmsOutStockEntity wmsOutStock) {
        return R.ok(wmsOutStockService.save(wmsOutStock));
    }

    /**
     * 修改成品出库表
     * @param wmsOutStock 成品出库表
     * @return R
     */
    @Operation(summary = "修改成品出库表" , description = "修改成品出库表" )
    @SysLog("修改成品出库表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_edit')" )
    public R updateById(@RequestBody WmsOutStockEntity wmsOutStock) {
        return R.ok(wmsOutStockService.updateById(wmsOutStock));
    }

    /**
     * 通过id删除成品出库表
     * @param ids outId列表
     * @return R
     */
    @Operation(summary = "通过id删除成品出库表" , description = "通过id删除成品出库表" )
    @SysLog("通过id删除成品出库表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsOutStockService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsOutStock 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsOutStock_export')" )
    public List<WmsOutStockEntity> export(WmsOutStockEntity wmsOutStock) {
        return wmsOutStockService.list(Wrappers.query(wmsOutStock));
    }
}