package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysParttemplateTerminalEntity;
import cn.populartech.popular.mom.service.SysParttemplateTerminalService;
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
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-13 16:43:10
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysParttemplateTerminal" )
@Tag(description = "sysParttemplateTerminal" , name = "${tableComment}管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysParttemplateTerminalController {

    private final  SysParttemplateTerminalService sysParttemplateTerminalService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysParttemplateTerminal ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_view')" )
    public R getSysParttemplateTerminalPage(@ParameterObject Page page,@ParameterObject SysParttemplateTerminalEntity sysParttemplateTerminal) {
//        LambdaQueryWrapper<SysParttemplateTerminalEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.eq(null!=sysParttemplateTerminal.getTemplateId(),SysParttemplateTerminalEntity::getTemplateId,sysParttemplateTerminal.getTemplateId());
//		wrapper.eq(null!=sysParttemplateTerminal.getPdlineId(),SysParttemplateTerminalEntity::getPdlineId,sysParttemplateTerminal.getPdlineId());
//		wrapper.eq(null!=sysParttemplateTerminal.getStageId(),SysParttemplateTerminalEntity::getStageId,sysParttemplateTerminal.getStageId());
//		wrapper.eq(null!=sysParttemplateTerminal.getProcessId(),SysParttemplateTerminalEntity::getProcessId,sysParttemplateTerminal.getProcessId());
//		wrapper.eq(null!=sysParttemplateTerminal.getTerminalId(),SysParttemplateTerminalEntity::getTerminalId,sysParttemplateTerminal.getTerminalId());
        return R.ok(sysParttemplateTerminalService.getSysParttemplateTerminalPage(page, sysParttemplateTerminal));
    }


    /**
     * 通过id查询${tableComment}
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysParttemplateTerminalService.getById(id));
    }

    /**
     * 新增${tableComment}
     * @param sysParttemplateTerminal ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_add')" )
    public R save(@RequestBody SysParttemplateTerminalEntity sysParttemplateTerminal) {
        return sysParttemplateTerminalService.saveInfo(sysParttemplateTerminal);
    }

    /**
     * 修改${tableComment}
     * @param sysParttemplateTerminal ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_edit')" )
    public R updateById(@RequestBody SysParttemplateTerminalEntity sysParttemplateTerminal) {
        return R.ok(sysParttemplateTerminalService.updateById(sysParttemplateTerminal));
    }

    /**
     * 通过id删除${tableComment}
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysParttemplateTerminalService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysParttemplateTerminal 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysParttemplateTerminal_export')" )
    public List<SysParttemplateTerminalEntity> export(SysParttemplateTerminalEntity sysParttemplateTerminal) {
        return sysParttemplateTerminalService.list(Wrappers.query(sysParttemplateTerminal));
    }
}