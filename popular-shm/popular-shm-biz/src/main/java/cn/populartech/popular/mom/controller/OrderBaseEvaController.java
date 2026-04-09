package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.VO.OrderEvaVo;
import cn.populartech.popular.mom.dto.OrderEvaDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.OrderBaseDetailService;
import cn.populartech.popular.mom.service.OrderBaseEvaHtService;
import cn.populartech.popular.mom.service.OrderDetailEvaService;
import cn.populartech.popular.mom.service.impl.OrderBaseHtServiceImpl;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.OrderBaseEvaService;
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
import java.util.List;
import java.util.Map;

/**
 * eva订单信息
 *
 * @author popular
 * @date 2026-01-26 11:03:40
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderBaseEva" )
@Tag(description = "orderBaseEva" , name = "eva订单信息管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderBaseEvaController {

    private final  OrderBaseEvaService orderBaseEvaService;

    @Autowired
    private OrderBaseEvaHtService htService;
    @Autowired
    private OrderDetailEvaService detailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderBaseEva eva订单信息
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_view')" )
    public R getOrderBaseEvaPage(@ParameterObject Page page,@ParameterObject OrderBaseEvaEntity orderBaseEva) {
        return R.ok(orderBaseEvaService.getOrderBaseEvaPage(page, orderBaseEva));
    }


    /**
     * 通过id查询eva订单信息
     * @param evaOrderId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{evaOrderId}" )
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_view')" )
    public R getById(@PathVariable("evaOrderId" ) Long evaOrderId) {
        return R.ok(orderBaseEvaService.getById(evaOrderId));
    }

    /**
     * 新增eva订单信息
     * @param orderBaseEva eva订单信息
     * @return R
     */
    @Operation(summary = "新增eva订单信息" , description = "新增eva订单信息" )
    @SysLog("新增eva订单信息" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_add')" )
    @Transactional(rollbackFor = Exception.class)
    public R save(@RequestBody OrderEvaDto orderBaseEva) {
        PopularUser user = SecurityUtils.getUser();
        OrderBaseEvaEntity queryModel = new OrderBaseEvaEntity();
        queryModel.setShmNo(orderBaseEva.getShmNo());
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<OrderBaseEvaEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderBaseEvaEntity> list = orderBaseEvaService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_orderBase_001");
            return R.failed(map);
        }
        orderBaseEva.setTenantId(user.getTenantId());
        orderBaseEva.setDeptId(user.getDeptId());
        orderBaseEva.setCreateBy(user.getUsername());
        orderBaseEva.setOrderStatus("START");
        orderBaseEva.setCreateTime(LocalDateTime.now());
        orderBaseEvaService.save(orderBaseEva);
        OrderBaseEvaHtEntity htEntity = new OrderBaseEvaHtEntity();
        BeanUtils.copyProperties(orderBaseEva,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);

        List<Map> detailList = orderBaseEva.getDetailList();
        if(null != detailList && !detailList.isEmpty()){
            for(Map map : detailList){
                OrderDetailEvaEntity detailEntity = new OrderDetailEvaEntity();
                detailEntity.setShmNo(orderBaseEva.getShmNo());
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                detailEntity.setQty(   Double.parseDouble(String.valueOf(map.get("qty")))  );
                detailEntity.setCreateBy(user.getUsername());
                detailEntity.setCreateTime(LocalDateTime.now());
                detailEntity.setEvaOrderId(orderBaseEva.getEvaOrderId());
                detailEntity.setTenantId(user.getTenantId());
                detailEntity.setCreateBy(user.getUsername());
                detailEntity.setCreateTime(LocalDateTime.now());
                detailEntity.setDeptId(user.getDeptId());
                detailService.save(detailEntity);
            }
        }
        // detailService.saveBatch(entityList);
        return R.ok();
    }

    /**
     * 修改eva订单信息
     * @param orderBaseEva eva订单信息
     * @return R
     */
    @Operation(summary = "修改eva订单信息" , description = "修改eva订单信息" )
    @SysLog("修改eva订单信息" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_edit')" )
    @Transactional(rollbackFor = Exception.class)
    public R updateById(@RequestBody OrderEvaDto orderBaseEva) {
        PopularUser user = SecurityUtils.getUser();
        orderBaseEva.setUpdateBy(user.getUsername());
        orderBaseEva.setUpdateTime(LocalDateTime.now());

        OrderBaseEvaHtEntity htEntity = new OrderBaseEvaHtEntity();
        BeanUtils.copyProperties(orderBaseEva, htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);

        List<Map> detailList = orderBaseEva.getDetailList();
        if (null != detailList && !detailList.isEmpty()) {
            for (Map map : detailList) {
                OrderDetailEvaEntity detailEntity = new OrderDetailEvaEntity();
                detailEntity.setQty(   Double.parseDouble(String.valueOf(map.get("qty")))  );
                detailEntity.setSizeId(Long.parseLong((String) map.get("sizeId")));
                if (null == map.get("detailId")) {
                    detailEntity.setTenantId(user.getTenantId());
                    detailEntity.setDeptId(user.getDeptId());
                    detailEntity.setEvaOrderId(orderBaseEva.getEvaOrderId());
                    detailEntity.setShmNo(orderBaseEva.getShmNo());
                    detailEntity.setCreateBy(user.getUsername());
                    detailEntity.setCreateTime(LocalDateTime.now());
                    detailService.save(detailEntity);
                    continue;
                }
                detailEntity.setDetailId(Long.parseLong((String) map.get("detailId")));
               // detailEntity.setQty((double) map.get("qty"));
                detailEntity.setSizeId(Long.parseLong((String) map.get("sizeId")));
                detailService.updateById(detailEntity);
            }
        }
        return R.ok(orderBaseEvaService.updateById(orderBaseEva));
    }
    /**
     * 通过id删除eva订单信息
     * @param ids evaOrderId列表
     * @return R
     */
    @Operation(summary = "通过id删除eva订单信息" , description = "通过id删除eva订单信息" )
    @SysLog("通过id删除eva订单信息" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderBaseEvaService.removeBatchByIds(CollUtil.toList(ids)));
    }

    /**
     * 导出excel 表格
     * @param orderBaseEva 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderBaseEva_export')" )
    public List<OrderBaseEvaEntity> export(OrderBaseEvaEntity orderBaseEva) {
        return orderBaseEvaService.list(Wrappers.query(orderBaseEva));
    }

    @PostMapping("/import")
    @PreAuthorize("@pms.hasPermission('mom_orderEva_import')")
    public R importOrderBase(@RequestExcel List<OrderEvaVo> excelVOList, BindingResult bindingResult) throws Exception {
        return orderBaseEvaService.importOrderBase(excelVOList, bindingResult);
    }
}