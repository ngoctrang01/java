package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.SysRepairInfoVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysRepairInfoEntity;
import cn.populartech.popular.mom.service.SysRepairInfoService;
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
import java.util.Map;

/**
 * 维修记录
 *
 * @author popular
 * @date 2025-09-03 16:39:52
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysRepairInfo" )
@Tag(description = "sysRepairInfo" , name = "维修记录管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysRepairInfoController {

    private final  SysRepairInfoService sysRepairInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysRepairInfo 维修记录
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysRepairInfo_view')" )
    public R getSysRepairInfoPage(@ParameterObject Page page,@ParameterObject SysRepairInfoEntity sysRepairInfo) {
        return sysRepairInfoService.getSysRepairInfoPage(page, sysRepairInfo);
    }


    /**
     * 通过id查询维修记录
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysRepairInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysRepairInfoService.getById(id));
    }

    /**
     * 新增维修记录
     * @param sysRepairInfo 维修记录
     * @return R
     */
    @Operation(summary = "新增维修记录" , description = "新增维修记录" )
    @SysLog("新增维修记录" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysRepairInfo_add')" )
    public R save(@RequestBody SysRepairInfoEntity sysRepairInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysRepairInfo.setCreateTime(LocalDateTime.now());
		sysRepairInfo.setCreateUser(user.getId());
		sysRepairInfo.setTenantId(user.getTenantId());
        return R.ok(sysRepairInfoService.save(sysRepairInfo));
    }

    /**
     * 修改维修记录
     * @param sysRepairInfo 维修记录
     * @return R
     */
    @Operation(summary = "修改维修记录" , description = "修改维修记录" )
    @SysLog("修改维修记录" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysRepairInfo_edit')" )
    public R updateById(@RequestBody SysRepairInfoEntity sysRepairInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysRepairInfo.setUdpateTime(LocalDateTime.now());
		sysRepairInfo.setUpdateUser(user.getId());
        return R.ok(sysRepairInfoService.updateById(sysRepairInfo));
    }

    /**
     * 通过id删除维修记录
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除维修记录" , description = "通过id删除维修记录" )
    @SysLog("通过id删除维修记录" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysRepairInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysRepairInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysRepairInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    public List<SysRepairInfoVo>  export(SysRepairInfoEntity sysRepairInfo) {
        return sysRepairInfoService.export(sysRepairInfo);
    }
}