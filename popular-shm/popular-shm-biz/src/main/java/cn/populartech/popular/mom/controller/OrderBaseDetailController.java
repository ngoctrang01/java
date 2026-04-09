package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.OrderDetailHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.OrderBaseDetailService;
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
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 订单详情表
 *
 * @author popular
 * @date 2025-12-19 14:59:19
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderBaseDetail" )
@Tag(description = "orderBaseDetail" , name = "订单详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderBaseDetailController {

    private final  OrderBaseDetailService orderBaseDetailService;
    @Autowired
    private OrderDetailHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderBaseDetail 订单详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    public R getOrderBaseDetailPage(@ParameterObject Page page,@ParameterObject OrderBaseDetailEntity orderBaseDetail) {
//        LambdaQueryWrapper<OrderBaseDetailEntity> wrapper = Wrappers.lambdaQuery();
//        wrapper.eq(null != orderBaseDetail.getOrderId(),OrderBaseDetailEntity::getOrderId,orderBaseDetail.getOrderId());
//        wrapper.orderByDesc(OrderBaseDetailEntity::getCreateTime);
        return orderBaseDetailService.getOrderBaseDetailPage(page, orderBaseDetail);
    }


    /**
     * 通过id查询订单详情表
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{detailId}" )
   // @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_view')" )
    public R getById(@PathVariable("detailId" ) long detailId) {
        return R.ok(orderBaseDetailService.getById(detailId));
    }

    /**
     * 新增订单详情表
     * @param orderBaseDetail 订单详情表
     * @return R
     */
    @Operation(summary = "新增订单详情表" , description = "新增订单详情表" )
    @SysLog("新增订单详情表" )
    @PostMapping
  //  @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_add')" )
    public R save(@RequestBody OrderBaseDetailEntity orderBaseDetail) {
        PopularUser user = SecurityUtils.getUser();
        OrderBaseDetailEntity queryModel = new OrderBaseDetailEntity();
        queryModel.setShmNo(orderBaseDetail.getShmNo());
        queryModel.setSizeId(orderBaseDetail.getSizeId());
        QueryWrapper<OrderBaseDetailEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderBaseDetailEntity> list = orderBaseDetailService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_orderBaseDetail_001");
            return R.failed(map);
        }
        orderBaseDetail.setTenantId(user.getTenantId());
        orderBaseDetail.setDeptId(user.getDeptId());
        orderBaseDetail.setCreateBy(user.getUsername());
        orderBaseDetail.setCreateTime(LocalDateTime.now());
        orderBaseDetailService.save(orderBaseDetail);
        OrderDetailHtEntity htEntity = new OrderDetailHtEntity();
        BeanUtils.copyProperties(orderBaseDetail,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);

        return R.ok();
    }

    /**
     * 修改订单详情表
     * @param orderBaseDetail 订单详情表
     * @return R
     */
    @Operation(summary = "修改订单详情表" , description = "修改订单详情表" )
    @SysLog("修改订单详情表" )
    @PutMapping
   // @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_edit')" )
    public R updateById(@RequestBody OrderBaseDetailEntity orderBaseDetail) {
        PopularUser user = SecurityUtils.getUser();
        OrderBaseDetailEntity queryModel = new OrderBaseDetailEntity();
        queryModel.setShmNo(orderBaseDetail.getShmNo());
        queryModel.setSizeId(orderBaseDetail.getSizeId());
        QueryWrapper<OrderBaseDetailEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderBaseDetailEntity> list = orderBaseDetailService.list(nameWrapper);
//        if(null != list && list.size()>0){
//            Map map = I18Utils.getMessageI18Info("exception_orderBaseDetail_001");
//            return R.failed(map);
//        }

        orderBaseDetail.setUpdateBy(user.getUsername());
        orderBaseDetail.setUpdateTime(LocalDateTime.now());
        OrderDetailHtEntity htEntity = new OrderDetailHtEntity();
        BeanUtils.copyProperties(orderBaseDetail,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(orderBaseDetailService.updateById(orderBaseDetail));
    }

    /**
     * 通过id删除订单详情表
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除订单详情表" , description = "通过id删除订单详情表" )
    @SysLog("通过id删除订单详情表" )
    @DeleteMapping
   // @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_del')" )
    public R removeById(@RequestBody long[] ids) {
        return R.ok(orderBaseDetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderBaseDetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
  //  @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_export')" )
    public List<OrderBaseDetailEntity> export(OrderBaseDetailEntity orderBaseDetail) {
        return orderBaseDetailService.list(Wrappers.query(orderBaseDetail));
    }
}