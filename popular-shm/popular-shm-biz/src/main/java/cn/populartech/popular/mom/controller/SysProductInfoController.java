package cn.populartech.popular.mom.controller;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysProductInfoEntity;
import cn.populartech.popular.mom.service.SysProductInfoService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * 产品信息
 *
 * @author popular
 * @date 2024-11-22 16:40:10
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysProductInfo" )
@Tag(description = "sysProductInfo" , name = "产品信息管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysProductInfoController {

    private final  SysProductInfoService sysProductInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysProductInfo 产品信息
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_view')" )
    public R getSysProductInfoPage(@ParameterObject Page page, @ParameterObject SysProductInfoEntity sysProductInfo) {
        LambdaQueryWrapper<SysProductInfoEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysProductInfoService.page(page, wrapper));
    }


    /**
     * 通过id查询产品信息
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysProductInfoService.getById(id));
    }

    /**
     * 新增产品信息
     * @param sysProductInfo 产品信息
     * @return R
     */
    @Operation(summary = "新增产品信息" , description = "新增产品信息" )
    @SysLog("新增产品信息" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_add')" )
    public R save(@RequestBody SysProductInfoEntity sysProductInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysProductInfo.setTenantId(user.getTenantId().intValue());
		sysProductInfo.setCreateUserid(user.getId().intValue());
		String secret = UUID.randomUUID().toString(true);
		sysProductInfo.setProductSecret(secret);
        return R.ok(sysProductInfoService.save(sysProductInfo));
    }

    /**
     * 修改产品信息
     * @param sysProductInfo 产品信息
     * @return R
     */
    @Operation(summary = "修改产品信息" , description = "修改产品信息" )
    @SysLog("修改产品信息" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_edit')" )
    public R updateById(@RequestBody SysProductInfoEntity sysProductInfo) {
        return R.ok(sysProductInfoService.updateById(sysProductInfo));
    }

    /**
     * 通过id删除产品信息
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除产品信息" , description = "通过id删除产品信息" )
    @SysLog("通过id删除产品信息" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysProductInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysProductInfo 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysProductInfo_export')" )
    public List<SysProductInfoEntity> export(SysProductInfoEntity sysProductInfo,Integer[] ids) {
        return sysProductInfoService.list(Wrappers.lambdaQuery(sysProductInfo).in(ArrayUtil.isNotEmpty(ids), SysProductInfoEntity::getId, ids));
    }
}