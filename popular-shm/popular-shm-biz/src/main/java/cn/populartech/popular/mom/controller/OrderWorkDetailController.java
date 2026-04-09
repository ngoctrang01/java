package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;
import cn.populartech.popular.mom.service.OrderWorkDetailService;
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
import java.util.Map;

/**
 * 工单详情表
 *
 * @author popular
 * @date 2025-12-23 15:24:39
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderWorkDetail" )
@Tag(description = "orderWorkDetail" , name = "工单详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderWorkDetailController {

    private final  OrderWorkDetailService orderWorkDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderWorkDetail 工单详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_view')" )
    public R getOrderWorkDetailPage(@ParameterObject Page page,@ParameterObject OrderWorkDetailEntity orderWorkDetail) {
        LambdaQueryWrapper<OrderWorkDetailEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(orderWorkDetailService.page(page, wrapper));
    }



    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/getOrderWorkDetailByWorkId" )
    public R getOrderWorkDetailByWorkId(@ParameterObject OrderWorkDetailEntity orderWorkDetail) {
        return R.ok(orderWorkDetailService.getOrderWorkDetailByWorkId(orderWorkDetail));
    }




    /**
     * 通过id查询工单详情表
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/detailId" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_view')" )
    public R getById(@PathVariable("detailId" ) Long detailId) {
        return R.ok(orderWorkDetailService.getById(detailId));
    }

    /**
     * 新增工单详情表
     * @param orderWorkDetail 工单详情表
     * @return R
     */
    @Operation(summary = "新增工单详情表" , description = "新增工单详情表" )
    @SysLog("新增工单详情表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_add')" )
    public R save(@RequestBody OrderWorkDetailEntity orderWorkDetail) {
        return R.ok(orderWorkDetailService.save(orderWorkDetail));
    }

    /**
     * 修改工单详情表
     * @param orderWorkDetail 工单详情表
     * @return R
     */
    @Operation(summary = "修改工单详情表" , description = "修改工单详情表" )
    @SysLog("修改工单详情表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_edit')" )
    public R updateById(@RequestBody OrderWorkDetailEntity orderWorkDetail) {
        return R.ok(orderWorkDetailService.updateById(orderWorkDetail));
    }


    @SysLog("修改工单详情表" )
    @PostMapping("/updateByList")
    public R updateByList(@RequestBody OrderWorkDto workDto) {

        return R.ok();
    }

    /**
     * 通过id删除工单详情表
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除工单详情表" , description = "通过id删除工单详情表" )
    @SysLog("通过id删除工单详情表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderWorkDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderWorkDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDetail_export')" )
    public List<OrderWorkDetailEntity> export(OrderWorkDetailEntity orderWorkDetail) {
        return orderWorkDetailService.list(Wrappers.query(orderWorkDetail));
    }


    @SysLog("修改工单详情表" )
    @PostMapping("/getMaterialList")
    public R getMaterialList(@RequestBody OrderWorkDto workDto) {
        return R.ok( orderWorkDetailService.getMaterialList(workDto));
    }
}