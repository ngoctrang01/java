package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.SysUnitHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.SysUnitService;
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
 * 单位信息表
 *
 * @author popular
 * @date 2025-12-15 17:46:06
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysUnit" )
@Tag(description = "sysUnit" , name = "单位信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysUnitController {

    private final  SysUnitService sysUnitService;

    @Autowired
    private SysUnitHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysUnit 单位信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_view')" )
    public R getSysUnitPage(@ParameterObject Page page,@ParameterObject SysUnitEntity sysUnit) {
        LambdaQueryWrapper<SysUnitEntity> wrapper = Wrappers.lambdaQuery();
        PopularUser user = SecurityUtils.getUser();
        wrapper.like(StrUtil.isNotBlank(sysUnit.getUnitCode()),SysUnitEntity::getUnitCode, sysUnit.getUnitCode());
        wrapper.like(StrUtil.isNotBlank(sysUnit.getUnitName()),SysUnitEntity::getUnitName, sysUnit.getUnitName());
        wrapper.eq(StrUtil.isNotBlank(sysUnit.getEnabled()),SysUnitEntity::getEnabled, sysUnit.getEnabled());
        wrapper.eq(true,SysUnitEntity::getTenantId, user.getTenantId());
        wrapper.orderByDesc(SysUnitEntity::getCreateTime);
        return R.ok(sysUnitService.page(page, wrapper));
    }


    /**
     * 通过id查询单位信息表
     * @param unitId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{unitId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_view')" )
    public R getById(@PathVariable("unitId" ) Long unitId) {
        return R.ok(sysUnitService.getById(unitId));
    }

    /**
     * 新增单位信息表
     * @param sysUnit 单位信息表
     * @return R
     */
    @Operation(summary = "新增单位信息表" , description = "新增单位信息表" )
    @SysLog("新增单位信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_add')" )
    public R save(@RequestBody SysUnitEntity sysUnit) {
        if(StringUtils.isEmpty(sysUnit.getUnitCode())){
            Map map = I18Utils.getMessageI18Info("exception_code_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        SysUnitEntity queryModel = new SysUnitEntity();
        queryModel.setUnitCode(sysUnit.getUnitCode());
        queryModel.setUnitId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<SysUnitEntity> nameWrapper = Wrappers.query(queryModel);
        List<SysUnitEntity> list = sysUnitService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }
        sysUnit.setUnitId(null);
        sysUnit.setTenantId(user.getTenantId());
        sysUnit.setDeptId(user.getDeptId());
        sysUnit.setCreateBy(user.getUsername());
        sysUnit.setCreateTime(LocalDateTime.now());
        sysUnitService.save(sysUnit);
        SysUnitHtEntity htEntity = new SysUnitHtEntity();
        BeanUtils.copyProperties(sysUnit,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改单位信息表
     * @param sysUnit 单位信息表
     * @return R
     */
    @Operation(summary = "修改单位信息表" , description = "修改单位信息表" )
    @SysLog("修改单位信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_edit')" )
    public R updateById(@RequestBody SysUnitEntity sysUnit) {
        PopularUser user = SecurityUtils.getUser();
        sysUnit.setUpdateBy(user.getUsername());
        sysUnit.setUpdateTime(LocalDateTime.now());
        SysUnitHtEntity htEntity = new SysUnitHtEntity();
        BeanUtils.copyProperties(sysUnit,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        return R.ok(sysUnitService.updateById(sysUnit));
    }

    /**
     * 通过id删除单位信息表
     * @param ids unitId列表
     * @return R
     */
    @Operation(summary = "通过id删除单位信息表" , description = "通过id删除单位信息表" )
    @SysLog("通过id删除单位信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(sysUnitService.removeBatchByIds(CollUtil.toList(ids)));
    }


    @GetMapping("/getUnitByName")
    public List getUnitByName(@RequestParam("unitId") Object unitId) {
        PopularUser user = SecurityUtils.getUser();
        SysUnitEntity sysStage = new SysUnitEntity();
        sysStage.setTenantId(user.getTenantId());
        QueryWrapper<SysUnitEntity> wrapper = Wrappers.query(sysStage);
        //wrapper.last("limit 100");
        if(null != unitId){
            wrapper.like("unit_code",unitId).or().like("unit_name",unitId);
        }

        return sysUnitService.list(wrapper);
    }
    /**
     * 导出excel 表格
     * @param sysUnit 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysUnit_export')" )
    public List<SysUnitEntity> export(SysUnitEntity sysUnit) {
        return sysUnitService.list(Wrappers.query(sysUnit));
    }
}