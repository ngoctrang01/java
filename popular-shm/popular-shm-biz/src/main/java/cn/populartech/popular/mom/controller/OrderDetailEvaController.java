package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.OrderDetailEvaEntity;
import cn.populartech.popular.mom.service.OrderDetailEvaService;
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
 * eva订单详情表
 *
 * @author popular
 * @date 2026-01-26 11:17:31
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderDetailEva" )
@Tag(description = "orderDetailEva" , name = "eva订单详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderDetailEvaController {

    private final  OrderDetailEvaService orderDetailEvaService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderDetailEva eva订单详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
  //  @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_view')" )
    public R getOrderDetailEvaPage(@ParameterObject Page page,@ParameterObject OrderDetailEvaEntity orderDetailEva) {
        LambdaQueryWrapper<OrderDetailEvaEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(true,OrderDetailEvaEntity::getEvaOrderId,orderDetailEva.getEvaOrderId());
        wrapper.orderByDesc(OrderDetailEvaEntity::getCreateTime);
        return R.ok(orderDetailEvaService.page(page, wrapper));
    }


    /**
     * 通过id查询eva订单详情表
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/detailId" )
    @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_view')" )
    public R getById(@PathVariable("detailId" ) Long detailid) {
        return R.ok(orderDetailEvaService.getById(detailid));
    }

    /**
     * 新增eva订单详情表
     * @param orderDetailEva eva订单详情表
     * @return R
     */
    @Operation(summary = "新增eva订单详情表" , description = "新增eva订单详情表" )
    @SysLog("新增eva订单详情表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_add')" )
    public R save(@RequestBody OrderDetailEvaEntity orderDetailEva) {
        return R.ok(orderDetailEvaService.save(orderDetailEva));
    }

    /**
     * 修改eva订单详情表
     * @param orderDetailEva eva订单详情表
     * @return R
     */
    @Operation(summary = "修改eva订单详情表" , description = "修改eva订单详情表" )
    @SysLog("修改eva订单详情表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_edit')" )
    public R updateById(@RequestBody OrderDetailEvaEntity orderDetailEva) {
        return R.ok(orderDetailEvaService.updateById(orderDetailEva));
    }

    /**
     * 通过id删除eva订单详情表
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除eva订单详情表" , description = "通过id删除eva订单详情表" )
    @SysLog("通过id删除eva订单详情表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderDetailEvaService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderDetailEva 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderDetailEva_export')" )
    public List<OrderDetailEvaEntity> export(OrderDetailEvaEntity orderDetailEva) {
        return orderDetailEvaService.list(Wrappers.query(orderDetailEva));
    }
}