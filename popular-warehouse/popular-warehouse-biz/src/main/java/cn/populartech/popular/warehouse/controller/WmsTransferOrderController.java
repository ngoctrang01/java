package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.excel.annotation.RequestExcel;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.VO.TransferOrderVo;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderEntity;
import cn.populartech.popular.warehouse.service.WmsTransferOrderService;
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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 调拨单
 *
 * @author popular
 * @date 2025-03-14 16:28:55
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsTransferOrder" )
@Tag(description = "wmsTransferOrder" , name = "调拨单管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsTransferOrderController {

    private final WmsTransferOrderService wmsTransferOrderService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsTransferOrder 调拨单
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_view')" )
    public R getWmsTransferOrderPage(@ParameterObject Page page,@ParameterObject WmsTransferOrderEntity wmsTransferOrder) {
        LambdaQueryWrapper<WmsTransferOrderEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsTransferOrderService.getWmsTransferOrderPage(page, wmsTransferOrder));
    }


    /**
     * 通过id查询调拨单
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsTransferOrderService.getById(id));
    }

    /**
     * 新增调拨单
     * @param wmsTransferOrder 调拨单
     * @return R
     */
    @Operation(summary = "新增调拨单" , description = "新增调拨单" )
    @SysLog("新增调拨单" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_add')" )
    public R save(@RequestBody WmsTransferOrderEntity wmsTransferOrder) {
		PopularUser user = SecurityUtils.getUser();
		wmsTransferOrder.setTenantId(user.getTenantId().intValue());
		wmsTransferOrder.setStatus("0");
		wmsTransferOrder.setCreateUser(user.getId().intValue());
		wmsTransferOrder.setCreateTime(LocalDateTime.now());
        return R.ok(wmsTransferOrderService.save(wmsTransferOrder));
    }

    /**
     * 修改调拨单
     * @param wmsTransferOrder 调拨单
     * @return R
     */
    @Operation(summary = "修改调拨单" , description = "修改调拨单" )
    @SysLog("修改调拨单" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_edit')" )
    public R updateById(@RequestBody WmsTransferOrderEntity wmsTransferOrder) {
		PopularUser user = SecurityUtils.getUser();
		wmsTransferOrder.setUpdateTime(LocalDateTime.now());
		wmsTransferOrder.setUpdateUser(user.getId().intValue());
        return R.ok(wmsTransferOrderService.updateById(wmsTransferOrder));
    }

    /**
     * 通过id删除调拨单
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除调拨单" , description = "通过id删除调拨单" )
    @SysLog("通过id删除调拨单" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsTransferOrderService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsTransferOrder 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_wmsTransferOrder_export')" )
    public List<WmsTransferOrderEntity> export(WmsTransferOrderEntity wmsTransferOrder) {
        return wmsTransferOrderService.list(Wrappers.query(wmsTransferOrder));
    }

	@PostMapping("/import")
	@PreAuthorize("@pms.hasPermission('mom_wmsTransferOrdero_import')")
	public R importTrans(@RequestExcel List<TransferOrderVo> excelVOList, BindingResult bindingResult) throws Exception {
		return wmsTransferOrderService.importTrans(excelVOList, bindingResult);
	}
}