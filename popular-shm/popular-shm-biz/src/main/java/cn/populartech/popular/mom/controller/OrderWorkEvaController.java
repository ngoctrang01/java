package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.mom.dto.WorkEvaDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.OrderWorkEvaEntity;
import cn.populartech.popular.mom.service.OrderWorkEvaService;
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
 * eva派工
 *
 * @author popular
 * @date 2026-01-30 11:05:35
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderWorkEva" )
@Tag(description = "orderWorkEva" , name = "eva派工管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderWorkEvaController {

    private final  OrderWorkEvaService orderWorkEvaService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderWorkEva eva派工
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_view')" )
    public R getOrderWorkEvaPage(@ParameterObject Page page,@ParameterObject OrderWorkEvaEntity orderWorkEva) {
        return R.ok(orderWorkEvaService.getOrderWorkEvaPage(page, orderWorkEva));
    }


    /**
     * 通过id查询eva派工
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/evaWorkId" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_view')" )
    public R getById(@PathVariable("evaWorkId" ) Long evaWorkId) {
        return R.ok(orderWorkEvaService.getById(evaWorkId));
    }

    /**
     * 新增eva派工
     * @param orderWorkEva eva派工
     * @return R
     */
    @Operation(summary = "新增eva派工" , description = "新增eva派工" )
    @SysLog("新增eva派工" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_add')" )
    public R save(@RequestBody OrderWorkEvaEntity orderWorkEva) {
        return R.ok(orderWorkEvaService.save(orderWorkEva));
    }

    /**
     * 修改eva派工
     * @param orderWorkEva eva派工
     * @return R
     */
    @Operation(summary = "修改eva派工" , description = "修改eva派工" )
    @SysLog("修改eva派工" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_edit')" )
    public R updateById(@RequestBody OrderWorkEvaEntity orderWorkEva) {
        return R.ok(orderWorkEvaService.updateById(orderWorkEva));
    }


    @SysLog("派工操作" )
    @PostMapping("/dispatchWork")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_dispatch')" )
    public R dispatchWork(@RequestBody WorkEvaDto orderWorkEva) {
        return orderWorkEvaService.dispatchWork(orderWorkEva);
    }

    /**
     * 通过id删除eva派工
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除eva派工" , description = "通过id删除eva派工" )
    @SysLog("通过id删除eva派工" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderWorkEvaService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderWorkEva 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkEva_export')" )
    public List<OrderWorkEvaEntity> export(OrderWorkEvaEntity orderWorkEva) {
        return orderWorkEvaService.list(Wrappers.query(orderWorkEva));
    }



}