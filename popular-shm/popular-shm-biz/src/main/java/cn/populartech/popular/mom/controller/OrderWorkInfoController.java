package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.OrderWorkDetailService;
import cn.populartech.popular.mom.service.OrderWorkInfoHtService;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.OrderWorkInfoService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 工单记录表
 *
 * @author popular
 * @date 2025-12-22 16:17:34
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderWorkInfo" )
@Tag(description = "orderWorkInfo" , name = "工单记录表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderWorkInfoController {

    private final  OrderWorkInfoService orderWorkInfoService;

    @Autowired
    private OrderWorkInfoHtService htService;
    @Autowired
    private OrderWorkDetailService orderWorkDetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderWorkInfo 工单记录表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_view')" )
    public R getOrderWorkInfoPage(@ParameterObject Page page,@ParameterObject OrderWorkInfoEntity orderWorkInfo) {
        return R.ok(orderWorkInfoService.getOrderWorkInfoPage(page, orderWorkInfo));
    }


    /**
     * 通过id查询工单记录表
     * @param workId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{workId}" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_view')" )
    public R getById(@PathVariable("workId" ) Long workId) {
        return R.ok(orderWorkInfoService.getById(workId));
    }

    /**
     * 新增工单记录表
     * @param orderWorkInfo 工单记录表
     * @return R
     */
    @Operation(summary = "新增工单记录表" , description = "新增工单记录表" )
    @SysLog("新增工单记录表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_add')" )
    public R save(@RequestBody OrderWorkDto orderWorkInfo) {
      return   orderWorkInfoService.saveInfo(orderWorkInfo);
    }

    @PostMapping("/copy")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_copy')" )
    public R copy(@RequestBody OrderWorkDto orderWorkInfo) {
        return   orderWorkInfoService.copy(orderWorkInfo);
    }

    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/getOrderWorkDetailByMachine" )
    public R getOrderWorkDetailByMachine(@ParameterObject OrderWorkDto orderWorkDetail) {
        return R.ok(orderWorkInfoService.getOrderWorkDetailByMachine(orderWorkDetail));
    }

    /**
     * 修改工单记录表
     * @param orderWorkInfo 工单记录表
     * @return R
     */
    @Operation(summary = "修改工单记录表" , description = "修改工单记录表" )
    @SysLog("修改工单记录表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_edit')" )
    @Transactional
    public R updateById(@RequestBody OrderWorkDto orderWorkInfo) {
        orderWorkInfoService.updateInfo(orderWorkInfo);
        return  R.ok();
    }


    @PostMapping("/analysisWorkDetail" )
    public R analysisWorkDetail(@RequestBody OrderWorkDto orderWorkDetail) {
        return orderWorkInfoService.analysisWorkDetail(orderWorkDetail);
    }

    /**
     * 通过id删除工单记录表
     * @param ids workId列表
     * @return R
     */
    @Operation(summary = "通过id删除工单记录表" , description = "通过id删除工单记录表" )
    @SysLog("通过id删除工单记录表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {

        return orderWorkInfoService.removeWorkInfo(ids);
    }


    /**
     * 导出excel 表格
     * @param orderWorkInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkInfo_export')" )
    public List<OrderWorkInfoEntity> export(OrderWorkInfoEntity orderWorkInfo) {
        return orderWorkInfoService.list(Wrappers.query(orderWorkInfo));
    }



    @PostMapping("/getShapeColeList")
    public R getShapeColeList(@RequestBody OrderWorkDto orderWorkInfo) {
        return R.ok(orderWorkInfoService.getShapeColeList(orderWorkInfo));
    }

}