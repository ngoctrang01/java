package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.SysShiftHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.SysShiftInfoService;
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
import java.util.List;
import java.util.Map;

/**
 * 班次信息表
 *
 * @author popular
 * @date 2025-12-25 17:52:04
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysShiftInfo" )
@Tag(description = "sysShiftInfo" , name = "班次信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysShiftInfoController {

    private final  SysShiftInfoService sysShiftInfoService;

    @Autowired
    private SysShiftHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysShiftInfo 班次信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_view')" )
    public R getSysShiftInfoPage(@ParameterObject Page page,@ParameterObject SysShiftInfoEntity sysShiftInfo) {
        LambdaQueryWrapper<SysShiftInfoEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(null != sysShiftInfo.getClassId(),SysShiftInfoEntity::getClassId,sysShiftInfo.getClassId());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,SysShiftInfoEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(SysShiftInfoEntity::getCreateTime);
        return R.ok(sysShiftInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询班次信息表
     * @param shiftId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{shiftId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_view')" )
    public R getById(@PathVariable("shiftId" ) Long shiftId) {
        return R.ok(sysShiftInfoService.getById(shiftId));
    }

    /**
     * 新增班次信息表
     * @param sysShiftInfo 班次信息表
     * @return R
     */
    @Operation(summary = "新增班次信息表" , description = "新增班次信息表" )
    @SysLog("新增班次信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_add')" )
    public R save(@RequestBody SysShiftInfoEntity sysShiftInfo) {
        if(StringUtils.isEmpty(sysShiftInfo.getShiftCode())){
            Map map = I18Utils.getMessageI18Info("exception_code_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        SysShiftInfoEntity queryModel = new SysShiftInfoEntity();
        queryModel.setShiftCode(sysShiftInfo.getShiftCode());
        queryModel.setShiftId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<SysShiftInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<SysShiftInfoEntity> list = sysShiftInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }
        sysShiftInfo.setShiftId(null);
        sysShiftInfo.setTenantId(user.getTenantId());
        sysShiftInfo.setDeptId(user.getDeptId());
        sysShiftInfo.setCreateBy(user.getUsername());
        sysShiftInfo.setCreateTime(LocalDateTime.now());
        sysShiftInfoService.save(sysShiftInfo);
        SysShiftHtEntity htEntity = new SysShiftHtEntity();
        BeanUtils.copyProperties(sysShiftInfo,htEntity);
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改班次信息表
     * @param sysShiftInfo 班次信息表
     * @return R
     */
    @Operation(summary = "修改班次信息表" , description = "修改班次信息表" )
    @SysLog("修改班次信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_edit')" )
    public R updateById(@RequestBody SysShiftInfoEntity sysShiftInfo) {
        PopularUser user = SecurityUtils.getUser();
        sysShiftInfo.setUpdateBy(user.getUsername());
        sysShiftInfo.setUpdateTime(LocalDateTime.now());
        SysShiftHtEntity htEntity = new SysShiftHtEntity();
        BeanUtils.copyProperties(sysShiftInfo,htEntity);
        htService.save(htEntity);
        return R.ok(sysShiftInfoService.updateById(sysShiftInfo));
    }


    @GetMapping("/getShiftList")
    public List getShiftList(@RequestParam("classId") Object classId) {
        PopularUser user = SecurityUtils.getUser();
        SysShiftInfoEntity shiftInfoEntity = new SysShiftInfoEntity();
        shiftInfoEntity.setTenantId(user.getTenantId());
        QueryWrapper<SysShiftInfoEntity> wrapper = Wrappers.query(shiftInfoEntity);
        if(null !=classId){
            //wrapper.like("shift_name",shiftName).or().like("shift_code",shiftName);
            wrapper.eq("class_id",classId);
        }
        return  sysShiftInfoService.list(wrapper);
    }

    /**
     * 通过id删除班次信息表
     * @param ids shiftId列表
     * @return R
     */
    @Operation(summary = "通过id删除班次信息表" , description = "通过id删除班次信息表" )
    @SysLog("通过id删除班次信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(sysShiftInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysShiftInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysShiftInfo_export')" )
    public List<SysShiftInfoEntity> export(SysShiftInfoEntity sysShiftInfo) {
        return sysShiftInfoService.list(Wrappers.query(sysShiftInfo));
    }
}