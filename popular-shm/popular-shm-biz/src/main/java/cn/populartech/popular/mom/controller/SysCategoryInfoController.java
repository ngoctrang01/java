package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysCategoryInfoEntity;
import cn.populartech.popular.mom.service.SysCategoryInfoService;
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
 * 设备品类
 *
 * @author popular
 * @date 2024-12-04 16:39:05
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysCategoryInfo" )
@Tag(description = "sysCategoryInfo" , name = "设备品类管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysCategoryInfoController {

    private final  SysCategoryInfoService sysCategoryInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysCategoryInfo 设备品类
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_view')" )
    public R getSysCategoryInfoPage(@ParameterObject Page page, @ParameterObject SysCategoryInfoEntity sysCategoryInfo) {
        LambdaQueryWrapper<SysCategoryInfoEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysCategoryInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询设备品类
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysCategoryInfoService.getById(id));
    }

    /**
     * 新增设备品类
     * @param sysCategoryInfo 设备品类
     * @return R
     */
    @Operation(summary = "新增设备品类" , description = "新增设备品类" )
    @SysLog("新增设备品类" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_add')" )
    public R save(@RequestBody SysCategoryInfoEntity sysCategoryInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysCategoryInfo.setTenantId(user.getTenantId().intValue());
		sysCategoryInfo.setCreateUserid(user.getId().intValue());
		sysCategoryInfo.setCreateTime(LocalDateTime.now());
        return R.ok(sysCategoryInfoService.save(sysCategoryInfo));
    }

    /**
     * 修改设备品类
     * @param sysCategoryInfo 设备品类
     * @return R
     */
    @Operation(summary = "修改设备品类" , description = "修改设备品类" )
    @SysLog("修改设备品类" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_edit')" )
    public R updateById(@RequestBody SysCategoryInfoEntity sysCategoryInfo) {
        return R.ok(sysCategoryInfoService.updateById(sysCategoryInfo));
    }

    /**
     * 通过id删除设备品类
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除设备品类" , description = "通过id删除设备品类" )
    @SysLog("通过id删除设备品类" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysCategoryInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysCategoryInfo 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysCategoryInfo_export')" )
    public List<SysCategoryInfoEntity> export(SysCategoryInfoEntity sysCategoryInfo,Integer[] ids) {
        return sysCategoryInfoService.list(Wrappers.lambdaQuery(sysCategoryInfo).in(ArrayUtil.isNotEmpty(ids), SysCategoryInfoEntity::getId, ids));
    }
}