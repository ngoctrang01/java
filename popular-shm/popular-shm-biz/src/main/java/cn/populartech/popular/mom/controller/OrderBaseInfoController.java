package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.dto.OrderBaseDto;
import cn.populartech.popular.mom.dto.OrderInfoDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.OrderBaseDetailService;
import cn.populartech.popular.mom.service.impl.OrderBaseDetailServiceImpl;
import cn.populartech.popular.mom.service.impl.OrderBaseHtServiceImpl;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.OrderBaseInfoService;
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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 订单信息主表
 *
 * @author popular
 * @date 2025-12-19 10:13:48
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderBaseInfo" )
@Tag(description = "orderBaseInfo" , name = "订单信息主表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderBaseInfoController {

    private final  OrderBaseInfoService orderBaseInfoService;
    @Autowired
    private OrderBaseHtServiceImpl htService;
    @Autowired
    private OrderBaseDetailService detailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderBaseInfo 订单信息主表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_view')" )
    public R getOrderBaseInfoPage(@ParameterObject Page page,@ParameterObject OrderBaseInfoEntity orderBaseInfo) {
//        LambdaQueryWrapper<OrderBaseInfoEntity> wrapper = Wrappers.lambdaQuery();
//        wrapper.like(StrUtil.isNotBlank(orderBaseInfo.getOrderNo()),OrderBaseInfoEntity::getOrderNo, orderBaseInfo.getOrderNo());
//        wrapper.like(StrUtil.isNotBlank(orderBaseInfo.getJhvNo()),OrderBaseInfoEntity::getJhvNo, orderBaseInfo.getJhvNo());
//        wrapper.like(StrUtil.isNotBlank(orderBaseInfo.getShmNo()),OrderBaseInfoEntity::getShmNo, orderBaseInfo.getShmNo());
//        wrapper.eq(null !=orderBaseInfo.getShapeId(),OrderBaseInfoEntity::getShapeId, orderBaseInfo.getShapeId());
//        wrapper.eq(StrUtil.isNotBlank(orderBaseInfo.getOrderStatus()),OrderBaseInfoEntity::getOrderStatus, orderBaseInfo.getOrderStatus());
//        wrapper.orderByDesc(OrderBaseInfoEntity::getCreateTime);
        return R.ok(orderBaseInfoService.getOrderBaseInfoPage(page, orderBaseInfo));
    }


    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/getOrderBaseListPage" )
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_view')" )
    public R getOrderBaseListPage(@ParameterObject Page page,@ParameterObject OrderBaseDto orderBaseInfo) {
        return R.ok(orderBaseInfoService.getOrderBaseListPage(page, orderBaseInfo));
    }


    /**
     * 通过id查询订单信息主表
     * @param orderId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{orderId}" )
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_view')" )
    public R getById(@PathVariable("orderId" ) Long orderId) {
        return R.ok(orderBaseInfoService.getById(orderId));
    }

    /**
     * 新增订单信息主表
     * @param orderBaseInfo 订单信息主表
     * @return R
     */
    @Operation(summary = "新增订单信息主表" , description = "新增订单信息主表" )
    @SysLog("新增订单信息主表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_add')" )
    @Transactional
    public R save(@RequestBody OrderInfoDto orderBaseInfo) {
        PopularUser user = SecurityUtils.getUser();
        OrderBaseInfoEntity queryModel = new OrderBaseInfoEntity();
        queryModel.setShmNo(orderBaseInfo.getShmNo());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<OrderBaseInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderBaseInfoEntity> list = orderBaseInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_orderBase_001");
            return R.failed(map);
        }
        orderBaseInfo.setTenantId(user.getTenantId());
        orderBaseInfo.setDeptId(user.getDeptId());
        orderBaseInfo.setCreateBy(user.getUsername());
        orderBaseInfo.setOrderStatus("START");
        orderBaseInfo.setCreateTime(LocalDateTime.now());
        orderBaseInfoService.save(orderBaseInfo);
        OrderBaseHtEntity htEntity = new OrderBaseHtEntity();
        BeanUtils.copyProperties(orderBaseInfo,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);


        List<Map> detailList = orderBaseInfo.getDetailList();
        if(null != detailList && !detailList.isEmpty()){
            for(Map map : detailList){
                OrderBaseDetailEntity detailEntity = new OrderBaseDetailEntity();
                detailEntity.setShmNo(orderBaseInfo.getShmNo());
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                detailEntity.setQty((int)map.get("qty"));
                detailEntity.setCreateBy(user.getUsername());
                detailEntity.setCreateTime(LocalDateTime.now());
                detailEntity.setOrderId(orderBaseInfo.getOrderId());
                detailEntity.setTenantId(user.getTenantId());
                detailEntity.setCreateBy(user.getUsername());
                detailEntity.setCreateTime(LocalDateTime.now());
                detailEntity.setDeptId(user.getDeptId());
                detailService.save(detailEntity);
               // entityList.add(detailEntity);
            }
        }
       // detailService.saveBatch(entityList);
        return R.ok();
    }

    /**
     * 修改订单信息主表
     * @param orderBaseInfo 订单信息主表
     * @return R
     */
    @Operation(summary = "修改订单信息主表" , description = "修改订单信息主表" )
    @SysLog("修改订单信息主表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_edit')" )
    @Transactional
    public R updateById(@RequestBody OrderInfoDto orderBaseInfo) {
        PopularUser user = SecurityUtils.getUser();
//        OrderBaseInfoEntity queryModel = new OrderBaseInfoEntity();
//        queryModel.setShmNo(orderBaseInfo.getShmNo());
//        queryModel.setTenantId(user.getTenantId());
//        QueryWrapper<OrderBaseInfoEntity> nameWrapper = Wrappers.query(queryModel);
//        List<OrderBaseInfoEntity> list = orderBaseInfoService.list(nameWrapper);
//        if(null != list && list.size()>0){
//            Map map = I18Utils.getMessageI18Info("exception_orderBase_001");
//            return R.failed(map);
//        }
        orderBaseInfo.setUpdateBy(user.getUsername());
        orderBaseInfo.setUpdateTime(LocalDateTime.now());

        OrderBaseHtEntity htEntity = new OrderBaseHtEntity();
        BeanUtils.copyProperties(orderBaseInfo,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);

        List<Map> detailList = orderBaseInfo.getDetailList();
        if(null != detailList && !detailList.isEmpty()){
            for(Map map : detailList){
                OrderBaseDetailEntity detailEntity = new OrderBaseDetailEntity();
                detailEntity.setQty((int)map.get("qty"));
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                if(null ==map.get("detailId")){
                    detailEntity.setTenantId(user.getTenantId());
                    detailEntity.setDeptId(user.getDeptId());
                    detailEntity.setOrderId(orderBaseInfo.getOrderId());
                    detailEntity.setShmNo(orderBaseInfo.getShmNo());
                    detailEntity.setCreateBy(user.getUsername());
                    detailEntity.setCreateTime(LocalDateTime.now());
                    detailService.save(detailEntity);
                    continue;
                }
                detailEntity.setDetailId(Long.parseLong((String)map.get("detailId")));
                detailEntity.setQty((int)map.get("qty"));
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                detailService.updateById(detailEntity);
            }
        }

        return R.ok(orderBaseInfoService.updateById(orderBaseInfo));
    }

    /**
     * 通过id删除订单信息主表
     * @param ids shmNo列表
     * @return R
     */
    @Operation(summary = "通过id删除订单信息主表" , description = "通过id删除订单信息主表" )
    @SysLog("通过id删除订单信息主表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderBaseInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderBaseInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_export')" )
    public List<OrderBaseInfoEntity> export(OrderBaseInfoEntity orderBaseInfo) {
        return orderBaseInfoService.list(Wrappers.query(orderBaseInfo));
    }

    @PostMapping("/import")
    @PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_import')")
    public R importOrderBase(@RequestExcel List<OrderBaseInfoVo> excelVOList, BindingResult bindingResult) throws Exception {
        return orderBaseInfoService.importOrderBase(excelVOList, bindingResult);
    }
	/**
	 * 正序订单列表
	 * @return R
	 */
	@Operation(summary = "正序订单列表" , description = "正序订单列表" )
	@GetMapping("/getOrderBaseNotYet")
	@PreAuthorize("@pms.hasPermission('mom_orderBaseInfo_view')" )
	public R getOrderBaseNotYet() {
		return R.ok(orderBaseInfoService.getOrderBaseNotYet());
	}

}