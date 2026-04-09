package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.MachineTypeHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.MachineTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 机台类型表
 *
 * @author popular
 * @date 2025-12-18 14:30:23
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/machineType" )
@Tag(description = "machineType" , name = "机台类型表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class MachineTypeController {

    private final  MachineTypeService machineTypeService;
    @Autowired
    private  MachineTypeHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param machineType 机台类型表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_machineType_view')" )
    public R getMachineTypePage(@ParameterObject Page page,@ParameterObject MachineTypeEntity machineType) {
        LambdaQueryWrapper<MachineTypeEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.like(StrUtil.isNotBlank(machineType.getMachineTypeCode()),MachineTypeEntity::getMachineTypeCode,machineType.getMachineTypeCode());
		wrapper.like(StrUtil.isNotBlank(machineType.getMachineTypeName()),MachineTypeEntity::getMachineTypeName,machineType.getMachineTypeName());
		wrapper.eq(StrUtil.isNotBlank(machineType.getEnabled()),MachineTypeEntity::getEnabled,machineType.getEnabled());
        wrapper.orderByDesc(MachineTypeEntity::getCreateTime);
        return R.ok(machineTypeService.page(page, wrapper));
    }


    /**
     * 通过id查询机台类型表
     * @param machineTypeId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{machineTypeId}" )
    @PreAuthorize("@pms.hasPermission('mom_machineType_view')" )
    public R getById(@PathVariable("machineTypeId" ) Long machineTypeId) {
        return R.ok(machineTypeService.getById(machineTypeId));
    }

    /**
     * 新增机台类型表
     * @param machineType 机台类型表
     * @return R
     */
    @Operation(summary = "新增机台类型表" , description = "新增机台类型表" )
    @SysLog("新增机台类型表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_machineType_add')" )
    public R save(@RequestBody MachineTypeEntity machineType) {
        if(StringUtils.isEmpty(machineType.getMachineTypeCode())){
            Map map = I18Utils.getMessageI18Info("exception_code_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        MachineTypeEntity queryModel = new MachineTypeEntity();
        queryModel.setMachineTypeCode(machineType.getMachineTypeCode());
        queryModel.setMachineTypeId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<MachineTypeEntity> nameWrapper = Wrappers.query(queryModel);
        List<MachineTypeEntity> list = machineTypeService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }

        machineType.setMachineTypeId(null);
        machineType.setTenantId(user.getTenantId());
        machineType.setDeptId(user.getDeptId());
        machineType.setCreateBy(user.getUsername());
        machineType.setCreateTime(LocalDateTime.now());
        machineTypeService.save(machineType);
        MachineTypeHtEntity htEntity = new MachineTypeHtEntity();
        BeanUtils.copyProperties(machineType,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改机台类型表
     * @param machineType 机台类型表
     * @return R
     */
    @Operation(summary = "修改机台类型表" , description = "修改机台类型表" )
    @SysLog("修改机台类型表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_machineType_edit')" )
    public R updateById(@RequestBody MachineTypeEntity machineType) {
        PopularUser user = SecurityUtils.getUser();
        machineType.setUpdateBy(user.getUsername());
        machineType.setUpdateTime(LocalDateTime.now());
        MachineTypeHtEntity htEntity = new MachineTypeHtEntity();
        BeanUtils.copyProperties(machineType,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(machineTypeService.updateById(machineType));
    }


    @GetMapping("/getMachineTypeList")
    public List getMachineTypeList(@RequestParam("typeName") Object typeName) {
        PopularUser user = SecurityUtils.getUser();
        MachineTypeEntity brandEntity = new MachineTypeEntity();
        brandEntity.setTenantId(user.getTenantId());
        QueryWrapper<MachineTypeEntity> wrapper = Wrappers.query(brandEntity);
        if(null !=typeName){
            wrapper.like("machine_type_code",typeName).or().like("machine_type_name",typeName);
        }
        return machineTypeService.list(wrapper);
    }


    /**
     * 通过id删除机台类型表
     * @param ids machineTypeId列表
     * @return R
     */
    @Operation(summary = "通过id删除机台类型表" , description = "通过id删除机台类型表" )
    @SysLog("通过id删除机台类型表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_machineType_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(machineTypeService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param machineType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_machineType_export')" )
    public List<MachineTypeEntity> export(MachineTypeEntity machineType) {
        return machineTypeService.list(Wrappers.query(machineType));
    }
}