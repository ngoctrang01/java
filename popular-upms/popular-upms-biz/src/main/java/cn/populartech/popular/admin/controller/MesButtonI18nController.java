package cn.populartech.popular.admin.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.admin.api.entity.MesButtonI18nEntity;
import cn.populartech.popular.common.security.annotation.Inner;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

import cn.populartech.popular.admin.service.MesButtonI18nService;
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
 * 按钮报错国际化
 *
 * @author popular
 * @date 2025-12-09 17:43:41
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/mesButtonI18n" )
@Tag(description = "mesButtonI18n" , name = "按钮报错国际化管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class MesButtonI18nController {

    private final  MesButtonI18nService mesButtonI18nService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param mesButtonI18n 按钮报错国际化
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_view')" )
    public R getMesButtonI18nPage(@ParameterObject Page page,@ParameterObject MesButtonI18nEntity mesButtonI18n) {
        LambdaQueryWrapper<MesButtonI18nEntity> wrapper = Wrappers.lambdaQuery();
        if(StringUtils.isNotEmpty(mesButtonI18n.getName())){
            wrapper.like(MesButtonI18nEntity::getName, mesButtonI18n.getName());
        }
        if(StringUtils.isNotEmpty(mesButtonI18n.getEn())){
            wrapper.like(MesButtonI18nEntity::getEn, mesButtonI18n.getEn());
        }
        if(StringUtils.isNotEmpty(mesButtonI18n.getVi())){
            wrapper.like(MesButtonI18nEntity::getVi, mesButtonI18n.getVi());
        }

        if(StringUtils.isNotEmpty(mesButtonI18n.getZhCn())){
            wrapper.like(MesButtonI18nEntity::getZhCn, mesButtonI18n.getZhCn());
        }

        if(StringUtils.isNotEmpty(mesButtonI18n.getZhHant())){
            wrapper.like(MesButtonI18nEntity::getZhHant, mesButtonI18n.getZhHant());
        }

        if(StringUtils.isNotEmpty(mesButtonI18n.getType())){
            wrapper.eq(MesButtonI18nEntity::getType, mesButtonI18n.getType());
        }

        if(StringUtils.isNotEmpty(mesButtonI18n.getPlatform())){
            wrapper.eq(MesButtonI18nEntity::getPlatform, mesButtonI18n.getPlatform());
        }
        return R.ok(mesButtonI18nService.page(page, wrapper));
    }


    /**
     * 通过id查询按钮报错国际化
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_view')" )
    public R getById(@PathVariable("id" ) Long id) {
        return R.ok(mesButtonI18nService.getById(id));
    }

    /**
     * 新增按钮报错国际化
     * @param mesButtonI18n 按钮报错国际化
     * @return R
     */
    @Operation(summary = "新增按钮报错国际化" , description = "新增按钮报错国际化" )
    @SysLog("新增按钮报错国际化" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_add')" )
    public R save(@RequestBody MesButtonI18nEntity mesButtonI18n) {
        return R.ok(mesButtonI18nService.save(mesButtonI18n));
    }

    /**
     * 修改按钮报错国际化
     * @param mesButtonI18n 按钮报错国际化
     * @return R
     */
    @Operation(summary = "修改按钮报错国际化" , description = "修改按钮报错国际化" )
    @SysLog("修改按钮报错国际化" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_edit')" )
    public R updateById(@RequestBody MesButtonI18nEntity mesButtonI18n) {
        return R.ok(mesButtonI18nService.updateById(mesButtonI18n));
    }


    @Operation(summary = "获取系统配置-国际化", description = "获取系统配置-国际化")
    @Inner(false)
    @GetMapping("/info")
    public R list(@RequestParam("platform") String platform) {
        return R.ok(mesButtonI18nService.listMap(platform));
    }


    /**
     * 通过id删除按钮报错国际化
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除按钮报错国际化" , description = "通过id删除按钮报错国际化" )
    @SysLog("通过id删除按钮报错国际化" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(mesButtonI18nService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param mesButtonI18n 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('admin_mesButtonI18n_export')" )
    public List<MesButtonI18nEntity> export(MesButtonI18nEntity mesButtonI18n) {
        return mesButtonI18nService.list(Wrappers.query(mesButtonI18n));
    }
}