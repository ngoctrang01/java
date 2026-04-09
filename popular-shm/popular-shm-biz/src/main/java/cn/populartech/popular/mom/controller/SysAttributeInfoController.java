package cn.populartech.popular.mom.controller;


import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.AttrBena;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysAttributeInfoEntity;
import cn.populartech.popular.mom.service.SysAttributeInfoService;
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
 * 属性维护
 *
 * @author popular
 * @date 2025-05-26 10:28:16
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysAttributeInfo" )
@Tag(description = "sysAttributeInfo" , name = "属性维护管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysAttributeInfoController {

    private final  SysAttributeInfoService sysAttributeInfoService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysAttributeInfo 属性维护
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_view')" )
    public R getSysAttributeInfoPage(@ParameterObject Page page,@ParameterObject SysAttributeInfoEntity sysAttributeInfo) {
        return R.ok(sysAttributeInfoService.getSysAttributeInfoPage(page, sysAttributeInfo));
    }


    /**
     * 通过id查询属性维护
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysAttributeInfoService.getById(id));
    }

    /**
     * 新增属性维护
     * @param sysAttributeInfo 属性维护
     * @return R
     */
    @Operation(summary = "新增属性维护" , description = "新增属性维护" )
    @SysLog("新增属性维护" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_add')" )
    public R save(@RequestBody SysAttributeInfoEntity sysAttributeInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysAttributeInfo.setCreateBy(user.getUsername());
		sysAttributeInfo.setCreateTime(LocalDateTime.now());
		sysAttributeInfo.setTenantId(user.getTenantId());
        return R.ok(sysAttributeInfoService.save(sysAttributeInfo));
    }

    /**
     * 修改属性维护
     * @param sysAttributeInfo 属性维护
     * @return R
     */
    @Operation(summary = "修改属性维护" , description = "修改属性维护" )
    @SysLog("修改属性维护" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_edit')" )
    public R updateById(@RequestBody SysAttributeInfoEntity sysAttributeInfo) {
		PopularUser user = SecurityUtils.getUser();
		sysAttributeInfo.setUpdateTime(LocalDateTime.now());
		sysAttributeInfo.setUpdateBy(user.getUsername());
        return R.ok(sysAttributeInfoService.updateById(sysAttributeInfo));
    }


	@PostMapping("/getAttributeList")
	public List getAttributeList(@RequestBody AttrBena attrBena) {
		return sysAttributeInfoService.getAttributeList(attrBena);
	}

    /**
     * 通过id删除属性维护
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除属性维护" , description = "通过id删除属性维护" )
    @SysLog("通过id删除属性维护" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysAttributeInfoService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysAttributeInfo 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeInfo_export')" )
    public List<SysAttributeInfoEntity> export(SysAttributeInfoEntity sysAttributeInfo) {
        return sysAttributeInfoService.list(Wrappers.query(sysAttributeInfo));
    }
}