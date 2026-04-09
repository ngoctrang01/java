package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.SysClassHtService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.SysClassInfoService;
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
 * 班别信息表
 *
 * @author popular
 * @date 2025-12-25 17:51:11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysClassInfo" )
@Tag(description = "sysClassInfo" , name = "班别信息表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysClassInfoController {

    private final  SysClassInfoService sysClassInfoService;

    @Autowired
    private SysClassHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysClassInfo 班别信息表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_view')" )
    public R getSysClassInfoPage(@ParameterObject Page page,@ParameterObject SysClassInfoEntity sysClassInfo) {
        LambdaQueryWrapper<SysClassInfoEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.like(StringUtils.isNotEmpty(sysClassInfo.getClassCode()),SysClassInfoEntity::getClassCode,sysClassInfo.getClassCode());
        wrapper.like(StringUtils.isNotEmpty(sysClassInfo.getClassName()),SysClassInfoEntity::getClassName,sysClassInfo.getClassName());
        PopularUser user = SecurityUtils.getUser();
        wrapper.eq(true,SysClassInfoEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(SysClassInfoEntity::getCreateTime);
        return R.ok(sysClassInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询班别信息表
     * @param classId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{classId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_view')" )
    public R getById(@PathVariable("classId" ) Long classId) {
        return R.ok(sysClassInfoService.getById(classId));
    }

    /**
     * 新增班别信息表
     * @param sysClassInfo 班别信息表
     * @return R
     */
    @Operation(summary = "新增班别信息表" , description = "新增班别信息表" )
    @SysLog("新增班别信息表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_add')" )
    public R save(@RequestBody SysClassInfoEntity sysClassInfo) {
        if(StringUtils.isEmpty(sysClassInfo.getClassCode())){
            Map map = I18Utils.getMessageI18Info("exception_code_001");
            return R.failed(map);
        }
        PopularUser user = SecurityUtils.getUser();
        SysClassInfoEntity queryModel = new SysClassInfoEntity();
        queryModel.setClassCode(sysClassInfo.getClassCode());
        queryModel.setClassId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<SysClassInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<SysClassInfoEntity> list = sysClassInfoService.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }
        sysClassInfo.setClassId(null);
        sysClassInfo.setTenantId(user.getTenantId());
        sysClassInfo.setDeptId(user.getDeptId());
        sysClassInfo.setCreateBy(user.getUsername());
        sysClassInfo.setCreateTime(LocalDateTime.now());
        sysClassInfoService.save(sysClassInfo);
        SysClassHtEntity htEntity = new SysClassHtEntity();
        BeanUtils.copyProperties(sysClassInfo,htEntity);
        htService.save(htEntity);
        return R.ok();
    }

    /**
     * 修改班别信息表
     * @param sysClassInfo 班别信息表
     * @return R
     */
    @Operation(summary = "修改班别信息表" , description = "修改班别信息表" )
    @SysLog("修改班别信息表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_edit')" )
    public R updateById(@RequestBody SysClassInfoEntity sysClassInfo) {
        PopularUser user = SecurityUtils.getUser();
        sysClassInfo.setUpdateBy(user.getUsername());
        sysClassInfo.setUpdateTime(LocalDateTime.now());
        SysClassHtEntity htEntity = new SysClassHtEntity();
        BeanUtils.copyProperties(sysClassInfo,htEntity);
        htService.save(htEntity);
        return R.ok(sysClassInfoService.updateById(sysClassInfo));
    }

    @PostMapping("/setDefaultClass")
    public R setDefaultClass(@RequestBody SysClassInfoEntity sysClassInfo){
        sysClassInfoService.setDefaultClass(sysClassInfo);
        return R.ok();
    }


    @GetMapping("/getClassList")
    public List getClassList(@RequestParam("className") Object className) {
        PopularUser user = SecurityUtils.getUser();
        SysClassInfoEntity shiftInfoEntity = new SysClassInfoEntity();
        shiftInfoEntity.setTenantId(user.getTenantId());
        QueryWrapper<SysClassInfoEntity> wrapper = Wrappers.query(shiftInfoEntity);
        if(null !=className){
            wrapper.like("class_name",className).or().like("class_code",className);
        }
        return  sysClassInfoService.list(wrapper);
    }

    /**
     * 通过id删除班别信息表
     * @param ids classId列表
     * @return R
     */
    @Operation(summary = "通过id删除班别信息表" , description = "通过id删除班别信息表" )
    @SysLog("通过id删除班别信息表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_del')" )
    public R removeById(@RequestBody Long[] ids) {
        return R.ok(sysClassInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysClassInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysClassInfo_export')" )
    public List<SysClassInfoEntity> export(SysClassInfoEntity sysClassInfo) {
        return sysClassInfoService.list(Wrappers.query(sysClassInfo));
    }
}