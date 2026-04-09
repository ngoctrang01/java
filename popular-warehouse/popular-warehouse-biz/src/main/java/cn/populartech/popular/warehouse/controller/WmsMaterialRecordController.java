package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.WmsMaterialRecordEntity;
import cn.populartech.popular.warehouse.service.WmsMaterialRecordService;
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
 * 排产表
 *
 * @author pig
 * @date 2024-02-29 10:04:56
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/wmsMaterialRecord" )
@Tag(description = "wmsMaterialRecord" , name = "排产表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class WmsMaterialRecordController {

    private final  WmsMaterialRecordService wmsMaterialRecordService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param wmsMaterialRecord 排产表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_view')" )
    public R getWmsMaterialRecordPage(@ParameterObject Page page,@ParameterObject WmsMaterialRecordEntity wmsMaterialRecord) {
        LambdaQueryWrapper<WmsMaterialRecordEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(wmsMaterialRecordService.getMaterialList(page, wmsMaterialRecord));
    }


    /**
     * 通过id查询排产表
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(wmsMaterialRecordService.getById(id));
    }

    /**
     * 新增排产表
     * @param wmsMaterialRecord 排产表
     * @return R
     */
    @Operation(summary = "新增排产表" , description = "新增排产表" )
    @SysLog("新增排产表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_add')" )
    public R save(@RequestBody WmsMaterialRecordEntity wmsMaterialRecord) {
        return R.ok(wmsMaterialRecordService.save(wmsMaterialRecord));
    }

    /**
     * 修改排产表
     * @param wmsMaterialRecord 排产表
     * @return R
     */
    @Operation(summary = "修改排产表" , description = "修改排产表" )
    @SysLog("修改排产表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_edit')" )
    public R updateById(@RequestBody WmsMaterialRecordEntity wmsMaterialRecord) {
		PopularUser user = SecurityUtils.getUser();
		wmsMaterialRecord.setTenantId(user.getTenantId().intValue());
        return R.ok(wmsMaterialRecordService.updateById(wmsMaterialRecord));
    }

    /**
     * 通过id删除排产表
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除排产表" , description = "通过id删除排产表" )
    @SysLog("通过id删除排产表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(wmsMaterialRecordService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param wmsMaterialRecord 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_wmsMaterialRecord_export')" )
    public List<WmsMaterialRecordEntity> export(WmsMaterialRecordEntity wmsMaterialRecord) {
        return wmsMaterialRecordService.list(Wrappers.query(wmsMaterialRecord));
    }
}