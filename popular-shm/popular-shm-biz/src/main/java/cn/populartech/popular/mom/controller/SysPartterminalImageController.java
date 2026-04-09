package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.mom.dto.PartterminalImageDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysPartterminalImageEntity;
import cn.populartech.popular.mom.service.SysPartterminalImageService;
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
 * @date 2024-06-13 16:44:11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartterminalImage" )
@Tag(description = "sysPartterminalImage" , name = "${tableComment}管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartterminalImageController {

    private final  SysPartterminalImageService sysPartterminalImageService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPartterminalImage ${tableComment}
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_view')" )
    public R getSysPartterminalImagePage(@ParameterObject Page page,@ParameterObject SysPartterminalImageEntity sysPartterminalImage) {
//        LambdaQueryWrapper<SysPartterminalImageEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.eq(null!=sysPartterminalImage.getTemterminId(),SysPartterminalImageEntity::getTemterminId,sysPartterminalImage.getTemterminId());
        return R.ok(sysPartterminalImageService.getSysPartterminalImagePage(page, sysPartterminalImage));
    }


    /**
     * 通过id查询${tableComment}
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPartterminalImageService.getById(id));
    }

    /**
     * 新增${tableComment}
     * @param sysPartterminalImage ${tableComment}
     * @return R
     */
    @Operation(summary = "新增${tableComment}" , description = "新增${tableComment}" )
    @SysLog("新增${tableComment}" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_add')" )
    public R save(@RequestBody PartterminalImageDto sysPartterminalImage) {
        return sysPartterminalImageService.saveInfo(sysPartterminalImage);
    }

    /**
     * 修改${tableComment}
     * @param sysPartterminalImage ${tableComment}
     * @return R
     */
    @Operation(summary = "修改${tableComment}" , description = "修改${tableComment}" )
    @SysLog("修改${tableComment}" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_edit')" )
    public R updateById(@RequestBody SysPartterminalImageEntity sysPartterminalImage) {
        return R.ok(sysPartterminalImageService.updateById(sysPartterminalImage));
    }

    /**
     * 通过id删除${tableComment}
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除${tableComment}" , description = "通过id删除${tableComment}" )
    @SysLog("通过id删除${tableComment}" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPartterminalImageService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysPartterminalImage 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysPartterminalImage_export')" )
    public List<SysPartterminalImageEntity> export(SysPartterminalImageEntity sysPartterminalImage) {
        return sysPartterminalImageService.list(Wrappers.query(sysPartterminalImage));
    }
}