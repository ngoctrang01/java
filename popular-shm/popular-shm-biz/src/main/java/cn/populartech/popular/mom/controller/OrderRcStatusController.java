package cn.populartech.popular.mom.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.OrderRcStatusEntity;
import cn.populartech.popular.mom.service.OrderRcStatusService;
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
 * 取号详情表
 *
 * @author popular
 * @date 2025-12-30 17:00:11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderRcStatus" )
@Tag(description = "orderRcStatus" , name = "取号详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderRcStatusController {

    private final  OrderRcStatusService orderRcStatusService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderRcStatus 取号详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    public R getOrderRcStatusPage(@ParameterObject Page page,@ParameterObject OrderRcStatusEntity orderRcStatus) {
        LambdaQueryWrapper<OrderRcStatusEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(StringUtils.isNotEmpty(orderRcStatus.getWorkOrder()),OrderRcStatusEntity::getWorkOrder,orderRcStatus.getWorkOrder());
        wrapper.eq(null != orderRcStatus.getShiftId(),OrderRcStatusEntity::getShiftId,orderRcStatus.getShiftId());
        wrapper.eq(null != orderRcStatus.getMachineId(),OrderRcStatusEntity::getMachineId,orderRcStatus.getMachineId());
        wrapper.eq(StringUtils.isNotEmpty(orderRcStatus.getEffectiveDate()),OrderRcStatusEntity::getEffectiveDate,orderRcStatus.getEffectiveDate());
        wrapper.orderByDesc(OrderRcStatusEntity::getCreateTime);
        return R.ok(orderRcStatusService.getOrderRcStatusPage( page,orderRcStatus));
    }



    /**
     * 新增取号详情表
     * @param orderRcStatus 取号详情表
     * @return R
     */
    @Operation(summary = "新增取号详情表" , description = "新增取号详情表" )
    @SysLog("新增取号详情表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderRcStatus_add')" )
    public R save(@RequestBody OrderRcStatusEntity orderRcStatus) {
        return R.ok(orderRcStatusService.save(orderRcStatus));
    }

    /**
     * 修改取号详情表
     * @param orderRcStatus 取号详情表
     * @return R
     */
    @Operation(summary = "修改取号详情表" , description = "修改取号详情表" )
    @SysLog("修改取号详情表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderRcStatus_edit')" )
    public R updateById(@RequestBody OrderRcStatusEntity orderRcStatus) {
        return R.ok(orderRcStatusService.updateById(orderRcStatus));
    }




    /**
     * 导出excel 表格
     * @param orderRcStatus 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderRcStatus_export')" )
    public List<OrderRcStatusEntity> export(OrderRcStatusEntity orderRcStatus) {
        return orderRcStatusService.list(Wrappers.query(orderRcStatus));
    }

	/**
	 * 扫码获取取号详情表
	 * @param serialNumber 序列号
	 * @return excel 文件流
	 */
	@GetMapping("/getInfoBySerialNumber/{serialNumber}")
	public OrderRcStatusEntity getInfoBySerialNumber(@PathVariable String serialNumber) {
		LambdaQueryWrapper<OrderRcStatusEntity> orderRcStatusEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
		orderRcStatusEntityLambdaQueryWrapper.eq(OrderRcStatusEntity::getSerialNumber,serialNumber);
		return orderRcStatusService.getOne(orderRcStatusEntityLambdaQueryWrapper);
	}
}