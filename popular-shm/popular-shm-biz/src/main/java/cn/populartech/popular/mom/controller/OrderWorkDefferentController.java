package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.OrderWorkDefferentEntity;
import cn.populartech.popular.mom.service.OrderWorkDefferentService;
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
 * 调换单信息
 *
 * @author popular
 * @date 2025-12-26 19:55:06
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/orderWorkDefferent" )
@Tag(description = "orderWorkDefferent" , name = "调换单信息管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderWorkDefferentController {

    private final  OrderWorkDefferentService orderWorkDefferentService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param orderWorkDefferent 调换单信息
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_view')" )
    public R getOrderWorkDefferentPage(@ParameterObject Page page,@ParameterObject OrderWorkDefferentEntity orderWorkDefferent) {
        LambdaQueryWrapper<OrderWorkDefferentEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(orderWorkDefferentService.page(page, wrapper));
    }


    @GetMapping("/getOrderColorDerrerent" )
    public R getOrderColorDerrerent(@ParameterObject OrderWorkDefferentEntity orderWorkDefferent) {
      return R.ok(orderWorkDefferentService.getOrderColorDerrerent( orderWorkDefferent));
    }

    @GetMapping("/getOrderModelDerrerent" )
    public R getOrderModelDerrerent(@ParameterObject OrderWorkDefferentEntity orderWorkDefferent) {
        return R.ok(orderWorkDefferentService.getOrderModelDerrerent( orderWorkDefferent));
    }



    /**
     * 通过id查询调换单信息
     * @param differentId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{differentId}" )
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_view')" )
    public R getById(@PathVariable("differentId" ) Long differentId) {
        return R.ok(orderWorkDefferentService.getById(differentId));
    }

    /**
     * 新增调换单信息
     * @param orderWorkDefferent 调换单信息
     * @return R
     */
    @Operation(summary = "新增调换单信息" , description = "新增调换单信息" )
    @SysLog("新增调换单信息" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_add')" )
    public R save(@RequestBody OrderWorkDefferentEntity orderWorkDefferent) {
        return R.ok(orderWorkDefferentService.save(orderWorkDefferent));
    }

    /**
     * 修改调换单信息
     * @param orderWorkDefferent 调换单信息
     * @return R
     */
    @Operation(summary = "修改调换单信息" , description = "修改调换单信息" )
    @SysLog("修改调换单信息" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_edit')" )
    public R updateById(@RequestBody OrderWorkDefferentEntity orderWorkDefferent) {
        return R.ok(orderWorkDefferentService.updateById(orderWorkDefferent));
    }

    /**
     * 通过id删除调换单信息
     * @param ids differentId列表
     * @return R
     */
    @Operation(summary = "通过id删除调换单信息" , description = "通过id删除调换单信息" )
    @SysLog("通过id删除调换单信息" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(orderWorkDefferentService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param orderWorkDefferent 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_orderWorkDefferent_export')" )
    public List<OrderWorkDefferentEntity> export(OrderWorkDefferentEntity orderWorkDefferent) {
        return orderWorkDefferentService.list(Wrappers.query(orderWorkDefferent));
    }
}