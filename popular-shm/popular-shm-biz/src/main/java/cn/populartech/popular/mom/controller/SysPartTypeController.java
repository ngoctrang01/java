package cn.populartech.popular.mom.controller;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysPartTypeEntity;
import cn.populartech.popular.mom.service.SysPartTypeService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;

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
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 料号类型表
 *
 * @author pig
 * @date 2023-12-05 15:19:56
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPartType" )
@Tag(description = "sysPartType" , name = "料号类型表管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPartTypeController {

    private final SysPartTypeService sysPartTypeService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPartType 料号类型表
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_view')" )
    public R getSysPartTypePage(@ParameterObject Page page,@ParameterObject SysPartTypeEntity sysPartType) {
        LambdaQueryWrapper<SysPartTypeEntity> wrapper = Wrappers.lambdaQuery();
        return R.ok(sysPartTypeService.page(page, wrapper));
    }


    /**
     * 通过id查询料号类型表
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysPartTypeService.getById(id));
    }

    /**
     * 新增料号类型表
     * @param sysPartType 料号类型表
     * @return R
     */
    @Operation(summary = "新增料号类型表" , description = "新增料号类型表" )
    @SysLog("新增料号类型表" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_add')" )
    public R save(@RequestBody SysPartTypeEntity sysPartType) {
		PopularUser user = SecurityUtils.getUser();
		SysPartTypeEntity queryModel = new SysPartTypeEntity();
		queryModel.setTenantId(user.getTenantId());
		queryModel.setCode(sysPartType.getCode());
		QueryWrapper<SysPartTypeEntity> queryWrapper = Wrappers.query(queryModel);
		List<SysPartTypeEntity> list = sysPartTypeService.getBaseMapper().selectList(queryWrapper);
		if(null !=list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_partType_001");
            return R.failed(map);
		}
        sysPartType.setTenantId(user.getTenantId());
        sysPartType.setDeptId(user.getDeptId());
        sysPartType.setPartTypeId(null);
    	return R.ok(sysPartTypeService.save(sysPartType));
    }

    /**
     * 修改料号类型表
     * @param sysPartType 料号类型表
     * @return R
     */
    @Operation(summary = "修改料号类型表" , description = "修改料号类型表" )
    @SysLog("修改料号类型表" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_edit')" )
    public R updateById(@RequestBody SysPartTypeEntity sysPartType) {
        return R.ok(sysPartTypeService.updateById(sysPartType));
    }

    /**
     * 通过id删除料号类型表
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除料号类型表" , description = "通过id删除料号类型表" )
    @SysLog("通过id删除料号类型表" )
	@DeleteMapping("/{id}")
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_del')" )
    public R removeById(@PathVariable Integer id) {
        return R.ok(sysPartTypeService.removeById(id));
    }


    /**
     * 导出excel 表格
     * @param sysPartType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysPartType_export')" )
    public List<SysPartTypeEntity> export(SysPartTypeEntity sysPartType) {
        return sysPartTypeService.list(Wrappers.query(sysPartType));
    }


	@GetMapping("/tree/{id}")
	public R getPartTypeTree(@PathVariable Long id) {
		return R.ok(sysPartTypeService.findPartTypeById(id).stream().map(SysPartTypeEntity::getPartTypeId).collect(Collectors.toList()));
	}

	@Inner(value = false)
	@GetMapping(value = "/tree")
	public R getTree(Long parentId, String name) {
		return R.ok(sysPartTypeService.treePartType(parentId, name));
	}
}