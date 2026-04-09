package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPartAttrEntity;
import cn.populartech.popular.mom.service.SysPartAttrService;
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
 * 料号属性表
 *
 * @author popular
 * @date 2025-05-26 14:59:45
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartAttr" )
@Tag(description = "sysPartAttr" , name = "料号属性表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartAttrController {

    private final  SysPartAttrService sysPartAttrService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPartAttr 料号属性表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_view')" )
    public R getSysPartAttrPage(@ParameterObject Page page,@ParameterObject SysPartAttrEntity sysPartAttr) {
        LambdaQueryWrapper<SysPartAttrEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.eq(null !=sysPartAttr.getPartId(),SysPartAttrEntity::getPartId,sysPartAttr.getPartId());
        return R.ok(sysPartAttrService.page(page, wrapper));
    }


    /**
     * 通过id查询料号属性表
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPartAttrService.getById(id));
    }

    /**
     * 新增料号属性表
     * @param sysPartAttr 料号属性表
     * @return R
     */
    @Operation(summary = "新增料号属性表" , description = "新增料号属性表" )
    @SysLog("新增料号属性表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_add')" )
    public R save(@RequestBody SysPartAttrEntity sysPartAttr) {
        return R.ok(sysPartAttrService.save(sysPartAttr));
    }

    /**
     * 修改料号属性表
     * @param sysPartAttr 料号属性表
     * @return R
     */
    @Operation(summary = "修改料号属性表" , description = "修改料号属性表" )
    @SysLog("修改料号属性表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_edit')" )
    public R updateById(@RequestBody SysPartAttrEntity sysPartAttr) {
        return R.ok(sysPartAttrService.updateById(sysPartAttr));
    }

    /**
     * 通过id删除料号属性表
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除料号属性表" , description = "通过id删除料号属性表" )
    @SysLog("通过id删除料号属性表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPartAttrService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysPartAttr 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysPartAttr_export')" )
    public List<SysPartAttrEntity> export(SysPartAttrEntity sysPartAttr) {
        return sysPartAttrService.list(Wrappers.query(sysPartAttr));
    }
}