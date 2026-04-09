package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.alibaba.druid.sql.dialect.h2.visitor.H2ASTVisitor;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsEntity;
import cn.populartech.popular.warehouse.service.WmsReturnGoodsService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 退货表
 *
 * @author pig
 * @date 2023-10-04 20:18:09
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsReturnGoods" )
@Tag(description = "wmsReturnGoods" , name = "退货表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsReturnGoodsController {

    private final  WmsReturnGoodsService wmsReturnGoodsService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsReturnGoods 退货表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R getWmsReturnGoodsPage(@ParameterObject Page page,@ParameterObject WmsReturnGoodsEntity wmsReturnGoods) {
        //LambdaQueryWrapper<WmsReturnGoodsEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsReturnGoodsService.getAllReturnGoods(page, wmsReturnGoods));
    }


    /**
     * 通过id查询退货表
     * @param returnId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{returnId}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_view')" )
    public R getById(@PathVariable("returnId" ) String returnId) {
        return R.ok(wmsReturnGoodsService.getById(returnId));
    }

    /**
     * 新增退货表
     * @param wmsReturnGoods 退货表
     * @return R
     */
    @Operation(summary = "新增退货表" , description = "新增退货表" )
    @SysLog("新增退货表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_add')" )
    public R save(@RequestBody WmsReturnGoodsEntity wmsReturnGoods) {
		PopularUser user = SecurityUtils.getUser();
		wmsReturnGoods.setTenantId(Long.valueOf(user.getTenantId().intValue()));
		wmsReturnGoods.setEnabled(1);
		Map queryMap = new HashMap();
		queryMap.put("return_no",wmsReturnGoods.getReturnNo());
		List<WmsReturnGoodsEntity> list = wmsReturnGoodsService.getBaseMapper().selectByMap(queryMap);
		if(null !=list && list.size()>0){
			return R.failed("退货单号重复，请修改单号！");
		}
        return R.ok(wmsReturnGoodsService.save(wmsReturnGoods));
    }

    /**
     * 修改退货表
     * @param wmsReturnGoods 退货表
     * @return R
     */
    @Operation(summary = "修改退货表" , description = "修改退货表" )
    @SysLog("修改退货表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_edit')" )
    public R updateById(@RequestBody WmsReturnGoodsEntity wmsReturnGoods) {
        return R.ok(wmsReturnGoodsService.updateById(wmsReturnGoods));
    }

    /**
     * 通过id删除退货表
     * @param ids returnId列表
     * @return R
     */
    @Operation(summary = "通过id删除退货表" , description = "通过id删除退货表" )
    @SysLog("通过id删除退货表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsReturnGoodsService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsReturnGoods 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsReturnGoods_export')" )
    public List<WmsReturnGoodsEntity> export(WmsReturnGoodsEntity wmsReturnGoods) {
        return wmsReturnGoodsService.list(Wrappers.query(wmsReturnGoods));
    }
}