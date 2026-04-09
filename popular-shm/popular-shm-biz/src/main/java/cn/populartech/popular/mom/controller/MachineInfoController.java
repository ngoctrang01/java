package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.MachineInfoHtEntity;
import cn.populartech.popular.mom.entity.MachineTypeEntity;
import cn.populartech.popular.mom.service.MachineInfoHtService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.MachineInfoEntity;
import cn.populartech.popular.mom.service.MachineInfoService;
import org.springframework.beans.BeanUtils;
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

/**
 * 机台信息记录表
 *
 * @author popular
 * @date 2025-12-18 15:20:15
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/machineInfo" )
@Tag(description = "machineInfo" , name = "机台信息记录表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class MachineInfoController {

    private final  MachineInfoService machineInfoService;
	private final MachineInfoHtService machineInfoHtService;
    /**
     * 分页查询
     * @param page 分页对象
     * @param machineInfo 机台信息记录表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_view')" )
    public R getMachineInfoPage(@ParameterObject Page page,@ParameterObject MachineInfoEntity machineInfo) {
//        LambdaQueryWrapper<MachineInfoEntity> wrapper = Wrappers.lambdaQuery();
//		wrapper.like(StrUtil.isNotBlank(machineInfo.getMachineCode()),MachineInfoEntity::getMachineCode,machineInfo.getMachineCode());
//		wrapper.like(StrUtil.isNotBlank(machineInfo.getMachineName()),MachineInfoEntity::getMachineName,machineInfo.getMachineName());
//		wrapper.eq(StrUtil.isNotBlank(machineInfo.getEnabled()),MachineInfoEntity::getEnabled,machineInfo.getEnabled());
//		wrapper.eq(machineInfo.getTypeId()!=null,MachineInfoEntity::getTypeId,machineInfo.getTypeId());
//        wrapper.orderByDesc(MachineInfoEntity::getCreateTime);
        return R.ok(machineInfoService.getMachineInfoPage(page, machineInfo));
    }


    /**
     * 通过id查询机台信息记录表
     * @param machineId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{machineId}" )
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_view')" )
    public R getById(@PathVariable("machineId" ) Long machineId) {
        return R.ok(machineInfoService.getById(machineId));
    }

    /**
     * 新增机台信息记录表
     * @param machineInfo 机台信息记录表
     * @return R
     */
    @Operation(summary = "新增机台信息记录表" , description = "新增机台信息记录表" )
    @SysLog("新增机台信息记录表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_add')" )
    public R save(@RequestBody MachineInfoEntity machineInfo) {
		PopularUser user = SecurityUtils.getUser();
		machineInfo.setTenantId(user.getTenantId());
		machineInfo.setDeptId(user.getDeptId());
		machineInfo.setCreateBy(user.getUsername());
		machineInfo.setCreateTime(LocalDateTime.now());
		boolean save = machineInfoService.save(machineInfo);
		if (save){
			MachineInfoHtEntity machineInfoHtEntity = new MachineInfoHtEntity();
			BeanUtils.copyProperties(machineInfo,machineInfoHtEntity);
			machineInfoHtEntity.setOperation("ADD");
			machineInfoHtService.save(machineInfoHtEntity);
		}
		return R.ok(save);
    }


    @GetMapping("/getMachineList")
    public List getMachineList(@RequestParam("machineName") Object typeName) {
        PopularUser user = SecurityUtils.getUser();
        MachineInfoEntity machineInfo = new MachineInfoEntity();
        machineInfo.setTenantId(user.getTenantId());
        QueryWrapper<MachineInfoEntity> wrapper = Wrappers.query(machineInfo);
        if(null !=typeName){
            wrapper.like("machine_code",typeName).or().like("machine_name",typeName);
        }
        return machineInfoService.list(wrapper);
    }

    /**
     * 修改机台信息记录表
     * @param machineInfo 机台信息记录表
     * @return R
     */
    @Operation(summary = "修改机台信息记录表" , description = "修改机台信息记录表" )
    @SysLog("修改机台信息记录表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_edit')" )
    public R updateById(@RequestBody MachineInfoEntity machineInfo) {
		PopularUser user = SecurityUtils.getUser();
		machineInfo.setUpdateBy(user.getUsername());
		machineInfo.setUpdateTime(LocalDateTime.now());
		boolean update = machineInfoService.updateById(machineInfo);
		if (update){
			MachineInfoHtEntity machineInfoHtEntity = new MachineInfoHtEntity();
			BeanUtils.copyProperties(machineInfo,machineInfoHtEntity);
			machineInfoHtEntity.setOperation("UPDATE");
			machineInfoHtService.save(machineInfoHtEntity);
		}
        return R.ok(update);
    }

    /**
     * 通过id删除机台信息记录表
     * @param ids machineId列表
     * @return R
     */
    @Operation(summary = "通过id删除机台信息记录表" , description = "通过id删除机台信息记录表" )
    @SysLog("通过id删除机台信息记录表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(machineInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param machineInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_machineInfo_export')" )
    public List<MachineInfoEntity> export(MachineInfoEntity machineInfo) {
        return machineInfoService.list(Wrappers.query(machineInfo));
    }
}