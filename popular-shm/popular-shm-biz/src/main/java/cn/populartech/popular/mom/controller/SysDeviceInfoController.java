package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DeviceDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysDeviceInfoEntity;
import cn.populartech.popular.mom.service.SysDeviceInfoService;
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
 * 设备信息
 *
 * @author popular
 * @date 2024-11-28 15:28:41
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysDeviceInfo" )
@Tag(description = "sysDeviceInfo" , name = "设备信息管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysDeviceInfoController {

    private final  SysDeviceInfoService sysDeviceInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysDeviceInfo 设备信息
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_view')" )
    public R getSysDeviceInfoPage(@ParameterObject Page page, @ParameterObject DeviceDto sysDeviceInfo) {
      //  LambdaQueryWrapper<SysDeviceInfoEntity> wrapper = Wrappers.lambdaQuery();
        return sysDeviceInfoService.getSysDeviceInfoPage(page, sysDeviceInfo);
    }


    /**
     * 通过id查询设备信息
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysDeviceInfoService.getById(id));
    }

    /**
     * 新增设备信息
     * @param sysDeviceInfo 设备信息
     * @return R
     */
    @Operation(summary = "新增设备信息" , description = "新增设备信息" )
    @SysLog("新增设备信息" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_add')" )
    public R save(@RequestBody DeviceDto sysDeviceInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysDeviceInfo.setTenantId(user.getTenantId().intValue());
		sysDeviceInfo.setCreateUserid(user.getId().intValue());
		sysDeviceInfo.setCreateTime(LocalDateTime.now());
		sysDeviceInfo.setOnline(0);
        return sysDeviceInfoService.saveInfo(sysDeviceInfo);
    }

    /**
     * 修改设备信息
     * @param sysDeviceInfo 设备信息
     * @return R
     */
    @Operation(summary = "修改设备信息" , description = "修改设备信息" )
    @SysLog("修改设备信息" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_edit')" )
    public R updateById(@RequestBody SysDeviceInfoEntity sysDeviceInfo) {
        return R.ok(sysDeviceInfoService.updateById(sysDeviceInfo));
    }

    /**
     * 通过id删除设备信息
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除设备信息" , description = "通过id删除设备信息" )
    @SysLog("通过id删除设备信息" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysDeviceInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysDeviceInfo 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceInfo_export')" )
    public List<SysDeviceInfoEntity> export(SysDeviceInfoEntity sysDeviceInfo,Integer[] ids) {
        return sysDeviceInfoService.list(Wrappers.lambdaQuery(sysDeviceInfo).in(ArrayUtil.isNotEmpty(ids), SysDeviceInfoEntity::getId, ids));
    }
}