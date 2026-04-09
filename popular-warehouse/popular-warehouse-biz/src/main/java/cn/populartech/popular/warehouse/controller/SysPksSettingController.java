package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.SysPksSettingEntity;
import cn.populartech.popular.warehouse.service.SysPksSettingService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * 包装设定
 *
 * @author popular
 * @date 2024-10-22 14:52:54
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPksSetting" )
@Tag(description = "sysPksSetting" , name = "包装设定管理" )
public class SysPksSettingController {

    private final  SysPksSettingService sysPksSettingService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPksSetting 包装设定
     * @return
     */
    @GetMapping("/page" )
	@Inner(value = false)
    public R getSysPksSettingPage( Page page,  SysPksSettingEntity sysPksSetting) {
        return sysPksSettingService.getSysPksSettingPage(page, sysPksSetting);
    }


    /**
     * 通过id查询包装设定
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('warehouse_sysPksSetting_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPksSettingService.getById(id));
    }

    /**
     * 新增包装设定
     * @param sysPksSetting 包装设定
     * @return R
     */
    @Operation(summary = "新增包装设定" , description = "新增包装设定" )
    @SysLog("新增包装设定" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('warehouse_sysPksSetting_add')" )
    public R save(@RequestBody SysPksSettingEntity sysPksSetting) {
		PopularUser user = SecurityUtils.getUser();
		sysPksSetting.setTenantId(user.getTenantId().intValue());
		sysPksSetting.setDeptId(user.getDeptId());
		sysPksSetting.setCreateTime(LocalDateTime.now());
		sysPksSetting.setCreateBy(user.getId().intValue());
        return R.ok(sysPksSettingService.save(sysPksSetting));
    }

    /**
     * 修改包装设定
     * @param sysPksSetting 包装设定
     * @return R
     */
    @Operation(summary = "修改包装设定" , description = "修改包装设定" )
    @SysLog("修改包装设定" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('warehouse_sysPksSetting_edit')" )
    public R updateById(@RequestBody SysPksSettingEntity sysPksSetting) {
		PopularUser user = SecurityUtils.getUser();
		sysPksSetting.setUpdateTime(LocalDateTime.now());
		sysPksSetting.setUpdateUserid(user.getId().intValue());
        return R.ok(sysPksSettingService.updateById(sysPksSetting));
    }

    /**
     * 通过id删除包装设定
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除包装设定" , description = "通过id删除包装设定" )
    @SysLog("通过id删除包装设定" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('warehouse_sysPksSetting_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPksSettingService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysPksSetting 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('warehouse_sysPksSetting_export')" )
    public List<SysPksSettingEntity> export(SysPksSettingEntity sysPksSetting,Integer[] ids) {
        return sysPksSettingService.list(Wrappers.lambdaQuery(sysPksSetting).in(ArrayUtil.isNotEmpty(ids), SysPksSettingEntity::getId, ids));
    }
}