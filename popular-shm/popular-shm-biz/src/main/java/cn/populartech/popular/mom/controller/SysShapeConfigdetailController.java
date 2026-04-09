package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysShapeConfigdetailEntity;
import cn.populartech.popular.mom.service.SysShapeConfigdetailService;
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
 * 工艺设置详情表
 *
 * @author popular
 * @date 2025-12-16 10:36:53
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysShapeConfigdetail" )
@Tag(description = "sysShapeConfigdetail" , name = "工艺设置详情表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysShapeConfigdetailController {

    private final  SysShapeConfigdetailService sysShapeConfigdetailService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysShapeConfigdetail 工艺设置详情表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_view')" )
    public R getSysShapeConfigdetailPage(@ParameterObject Page page,@ParameterObject SysShapeConfigdetailEntity sysShapeConfigdetail) {
        LambdaQueryWrapper<SysShapeConfigdetailEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysShapeConfigdetailService.page(page, wrapper));
    }


    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/getShapedetailByConfigId" )
    public R getShapedetailByConfigId(@ParameterObject SysShapeConfigdetailEntity sysShapeConfigdetail) {
        return R.ok(sysShapeConfigdetailService.getShapedetailByConfigId( sysShapeConfigdetail));
    }


    /**
     * 通过id查询工艺设置详情表
     * @param ${pk.attrName} id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{deteailId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_view')" )
    public R getById(@PathVariable("deteailId" ) Long deteailId) {
        return R.ok(sysShapeConfigdetailService.getById(deteailId));
    }

    /**
     * 新增工艺设置详情表
     * @param sysShapeConfigdetail 工艺设置详情表
     * @return R
     */
    @Operation(summary = "新增工艺设置详情表" , description = "新增工艺设置详情表" )
    @SysLog("新增工艺设置详情表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_add')" )
    public R save(@RequestBody SysShapeConfigdetailEntity sysShapeConfigdetail) {
        return R.ok(sysShapeConfigdetailService.save(sysShapeConfigdetail));
    }

    /**
     * 修改工艺设置详情表
     * @param sysShapeConfigdetail 工艺设置详情表
     * @return R
     */
    @Operation(summary = "修改工艺设置详情表" , description = "修改工艺设置详情表" )
    @SysLog("修改工艺设置详情表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_edit')" )
    public R updateById(@RequestBody SysShapeConfigdetailEntity sysShapeConfigdetail) {
        return R.ok(sysShapeConfigdetailService.updateById(sysShapeConfigdetail));
    }

    /**
     * 通过id删除工艺设置详情表
     * @param ids ${pk.attrName}列表
     * @return R
     */
    @Operation(summary = "通过id删除工艺设置详情表" , description = "通过id删除工艺设置详情表" )
    @SysLog("通过id删除工艺设置详情表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(sysShapeConfigdetailService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysShapeConfigdetail 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfigdetail_export')" )
    public List<SysShapeConfigdetailEntity> export(SysShapeConfigdetailEntity sysShapeConfigdetail) {
        return sysShapeConfigdetailService.list(Wrappers.query(sysShapeConfigdetail));
    }
}