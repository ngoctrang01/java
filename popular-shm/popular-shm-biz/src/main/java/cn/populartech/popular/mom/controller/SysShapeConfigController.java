package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.SysShapeConfigDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.SysShapeConfigdetailService;
import cn.populartech.popular.mom.service.impl.SysShapeConfigHtServiceImpl;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.service.SysShapeConfigService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.metrics.web.reactive.client.WebClientExchangeTagsProvider;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 工艺设置主表
 *
 * @author popular
 * @date 2025-12-16 10:36:11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysShapeConfig" )
@Tag(description = "sysShapeConfig" , name = "工艺设置主表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysShapeConfigController {

    private final  SysShapeConfigService sysShapeConfigService;

    @Autowired
    private SysShapeConfigHtServiceImpl htService;
    @Autowired
    private SysShapeConfigdetailService detailService;


    /**
     * 分页查询
     * @param page 分页对象
     * @param sysShapeConfig 工艺设置主表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_view')" )
    public R getSysShapeConfigPage(@ParameterObject Page page,@ParameterObject SysShapeConfigEntity sysShapeConfig) {
        LambdaQueryWrapper<SysShapeConfigEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.orderByDesc(SysShapeConfigEntity::getCreateTime);
        return R.ok(sysShapeConfigService.page(page, wrapper));
    }


    /**
     * 通过id查询工艺设置主表
     * @param configId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{configId}" )
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_view')" )
    public R getById(@PathVariable("configId" ) Long configId) {
        return R.ok(sysShapeConfigService.getById(configId));
    }

    /**
     * 新增工艺设置主表
     * @param sysShapeConfig 工艺设置主表
     * @return R
     */
    @Operation(summary = "新增工艺设置主表" , description = "新增工艺设置主表" )
    @SysLog("新增工艺设置主表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_add')" )
    @Transactional
    public R save(@RequestBody SysShapeConfigDto sysShapeConfig) {
        PopularUser user = SecurityUtils.getUser();
        sysShapeConfig.setConfigId(null);
        sysShapeConfig.setTenantId(user.getTenantId());
        sysShapeConfig.setDeptId(user.getDeptId());
        sysShapeConfig.setCreateBy(user.getUsername());
        sysShapeConfig.setCreateTime(LocalDateTime.now());
        sysShapeConfigService.save(sysShapeConfig);


        SysShapeConfigHtEntity htEntity = new SysShapeConfigHtEntity();
        BeanUtils.copyProperties(sysShapeConfig,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        List<Map> detailList = sysShapeConfig.getDetailList();
        if(null != detailList && !detailList.isEmpty()){
            for(Map map : detailList){
                SysShapeConfigdetailEntity detailEntity = new SysShapeConfigdetailEntity();
                detailEntity.setConfigId(sysShapeConfig.getConfigId());
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                detailEntity.setBigQty((int)map.get("bigQty"));
                detailEntity.setSmallQty((int)map.get("smallQty")); ;
                detailEntity.setEnabled("Y");
                detailEntity.setCreateBy(user.getUsername());
                detailEntity.setCreateTime(LocalDateTime.now());
                detailEntity.setTenantId(user.getTenantId());
                detailService.save(detailEntity);
              //  entityList.add(detailEntity);
            }
        }
        return R.ok();
    }

    /**
     * 修改工艺设置主表
     * @param sysShapeConfig 工艺设置主表
     * @return R
     */
    @Operation(summary = "修改工艺设置主表" , description = "修改工艺设置主表" )
    @SysLog("修改工艺设置主表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_edit')" )
    public R updateById(@RequestBody SysShapeConfigDto sysShapeConfig) {
        PopularUser user = SecurityUtils.getUser();
        sysShapeConfig.setUpdateBy(user.getUsername());
        sysShapeConfig.setUpdateTime(LocalDateTime.now());
        SysShapeConfigHtEntity htEntity = new SysShapeConfigHtEntity();
        BeanUtils.copyProperties(sysShapeConfig,htEntity);
        htEntity.setOperation("UPDATE");
        htService.save(htEntity);
        List<Map> detailList = sysShapeConfig.getDetailList();
        if(null != detailList && !detailList.isEmpty()){
            for(Map map : detailList){
                SysShapeConfigdetailEntity detailEntity = new SysShapeConfigdetailEntity();
                detailEntity.setConfigId(sysShapeConfig.getConfigId());
                detailEntity.setDetailId(Long.parseLong((String)map.get("detailId")));
                detailEntity.setBigQty((int)map.get("bigQty"));
                detailEntity.setSmallQty((int)map.get("smallQty")); ;
                detailEntity.setSizeId(Long.parseLong((String)map.get("sizeId")));
                detailService.updateById(detailEntity);
            }
        }

        return R.ok(sysShapeConfigService.updateById(sysShapeConfig));
    }

    /**
     * 通过id删除工艺设置主表
     * @param ids configId列表
     * @return R
     */
    @Operation(summary = "通过id删除工艺设置主表" , description = "通过id删除工艺设置主表" )
    @SysLog("通过id删除工艺设置主表" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_del')" )
    public R removeById(@RequestBody Long[] ids) {
        detailService.removeDetailByConfigId( ids);
        return R.ok(sysShapeConfigService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysShapeConfig 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysShapeConfig_export')" )
    public List<SysShapeConfigEntity> export(SysShapeConfigEntity sysShapeConfig) {
        return sysShapeConfigService.list(Wrappers.query(sysShapeConfig));
    }
}