package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DeviceGroupDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysDeviceGroupEntity;
import cn.populartech.popular.mom.service.SysDeviceGroupService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * 设备分组
 *
 * @author popular
 * @date 2024-11-28 14:57:11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysDeviceGroup" )
@Tag(description = "sysDeviceGroup" , name = "设备分组管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysDeviceGroupController {

    private final  SysDeviceGroupService sysDeviceGroupService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysDeviceGroup 设备分组
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_view')" )
    public R getSysDeviceGroupPage(@ParameterObject Page page, @ParameterObject SysDeviceGroupEntity sysDeviceGroup) {
        LambdaQueryWrapper<SysDeviceGroupEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysDeviceGroupService.page(page, wrapper));
    }


    /**
     * 通过id查询设备分组
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysDeviceGroupService.getById(id));
    }

    /**
     * 新增设备分组
     * @param sysDeviceGroup 设备分组
     * @return R
     */
    @Operation(summary = "新增设备分组" , description = "新增设备分组" )
    @SysLog("新增设备分组" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_add')" )
    public R save(@RequestBody SysDeviceGroupEntity sysDeviceGroup) {
		PopularUser user = SecurityUtils.getUser();
		sysDeviceGroup.setTenantId(user.getTenantId().intValue());
		sysDeviceGroup.setCreateUserid(user.getId().intValue());
		sysDeviceGroup.setCreateTime(LocalDateTime.now());
        return R.ok(sysDeviceGroupService.save(sysDeviceGroup));
    }

    /**
     * 修改设备分组
     * @param sysDeviceGroup 设备分组
     * @return R
     */
    @Operation(summary = "修改设备分组" , description = "修改设备分组" )
    @SysLog("修改设备分组" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_edit')" )
    public R updateById(@RequestBody SysDeviceGroupEntity sysDeviceGroup) {
        return R.ok(sysDeviceGroupService.updateById(sysDeviceGroup));
    }

    /**
     * 通过id删除设备分组
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除设备分组" , description = "通过id删除设备分组" )
    @SysLog("通过id删除设备分组" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysDeviceGroupService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysDeviceGroup 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysDeviceGroup_export')" )
    public List<SysDeviceGroupEntity> export(SysDeviceGroupEntity sysDeviceGroup,Integer[] ids) {
        return sysDeviceGroupService.list(Wrappers.lambdaQuery(sysDeviceGroup).in(ArrayUtil.isNotEmpty(ids), SysDeviceGroupEntity::getId, ids));
    }


	@PostMapping("/removeDevices")
	public R removeDevices(@RequestBody DeviceGroupDto groupDto) {
		return sysDeviceGroupService.removeDevices(groupDto);
	}

	@PostMapping("/addToGroup")
	public R addToGroup(@RequestBody DeviceGroupDto groupDto) {
		return sysDeviceGroupService.addToGroup(groupDto);
	}

	@PostMapping("/clear")
	public R clearGroup(@RequestBody DeviceGroupDto groupDto) {
		return sysDeviceGroupService.clearGroup(groupDto);
	}




}