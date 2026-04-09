package cn.populartech.popular.mom.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.ProductBrandHtEntity;
import cn.populartech.popular.mom.entity.SysAttrtypeHtEntity;
import cn.populartech.popular.mom.service.SysAttrtypeHtService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.mom.entity.SysAttributeTypeEntity;
import cn.populartech.popular.mom.service.SysAttributeTypeService;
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
 * 属性类型
 *
 * @author popular
 * @date 2025-05-26 14:38:05
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysAttributeType" )
@Tag(description = "sysAttributeType" , name = "属性类型管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysAttributeTypeController {

    private final  SysAttributeTypeService sysAttributeTypeService;
    @Autowired
    private SysAttrtypeHtService htService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysAttributeType 属性类型
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_view')" )
    public R getSysAttributeTypePage(@ParameterObject Page page,@ParameterObject SysAttributeTypeEntity sysAttributeType) {
		PopularUser user = SecurityUtils.getUser();
        LambdaQueryWrapper<SysAttributeTypeEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.like(StrUtil.isNotBlank(sysAttributeType.getTypeName()),SysAttributeTypeEntity::getTypeName,sysAttributeType.getTypeName());
		wrapper.eq(true,SysAttributeTypeEntity::getTenantId,user.getTenantId());
        wrapper.orderByDesc(SysAttributeTypeEntity::getCreateTime);
        return R.ok(sysAttributeTypeService.page(page, wrapper));
    }


    /**
     * 通过id查询属性类型
     * @param id id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{id}" )
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_view')" )
    public R getById(@PathVariable("id" ) Integer id) {
        return R.ok(sysAttributeTypeService.getById(id));
    }

    /**
     * 新增属性类型
     * @param sysAttributeType 属性类型
     * @return R
     */
    @Operation(summary = "新增属性类型" , description = "新增属性类型" )
    @SysLog("新增属性类型" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_add')" )
    public R save(@RequestBody SysAttributeTypeEntity sysAttributeType) {
		PopularUser user = SecurityUtils.getUser();
		sysAttributeType.setCreateBy(user.getUsername());
		sysAttributeType.setTenantId(user.getTenantId());
		sysAttributeType.setCreateTime(LocalDateTime.now());
        sysAttributeType.setDeptId(user.getDeptId());
        sysAttributeTypeService.save(sysAttributeType);
        SysAttrtypeHtEntity htEntity = new SysAttrtypeHtEntity();
        BeanUtils.copyProperties(sysAttributeType,htEntity);
        htEntity.setOperation("ADD");
        htService.save(htEntity);
        return R.ok();
    }

	@GetMapping("/getAttributeTypeList")
	public List getAttributeTypeList(@RequestParam("typeName") Object typeName) {
		PopularUser user = SecurityUtils.getUser();
		SysAttributeTypeEntity attributeInfoEntity = new SysAttributeTypeEntity();
		attributeInfoEntity.setTenantId(user.getTenantId());
		QueryWrapper<SysAttributeTypeEntity> wrapper = Wrappers.query(attributeInfoEntity);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=typeName){
			wrapper.like("type_name",typeName).or().eq("type_id",typeName);
		}
		list.addAll(sysAttributeTypeService.listMaps(wrapper));
		return list;
	}

    /**
     * 修改属性类型
     * @param sysAttributeType 属性类型
     * @return R
     */
    @Operation(summary = "修改属性类型" , description = "修改属性类型" )
    @SysLog("修改属性类型" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_edit')" )
    public R updateById(@RequestBody SysAttributeTypeEntity sysAttributeType) {PopularUser user = SecurityUtils.getUser();
		sysAttributeType.setUpdateBy(user.getUsername());
		sysAttributeType.setTenantId(user.getTenantId());
		sysAttributeType.setUpdateTime(LocalDateTime.now());

        SysAttrtypeHtEntity htEntity = new SysAttrtypeHtEntity();
        BeanUtils.copyProperties(sysAttributeType,htEntity);
        htEntity.setOperation("UPPDATE");
        htService.save(htEntity);

        return R.ok(sysAttributeTypeService.updateById(sysAttributeType));
    }

    /**
     * 通过id删除属性类型
     * @param ids id列表
     * @return R
     */
    @Operation(summary = "通过id删除属性类型" , description = "通过id删除属性类型" )
    @SysLog("通过id删除属性类型" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysAttributeTypeService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysAttributeType 查询条件
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('mom_sysAttributeType_export')" )
    public List<SysAttributeTypeEntity> export(SysAttributeTypeEntity sysAttributeType) {
        return sysAttributeTypeService.list(Wrappers.query(sysAttributeType));
    }
}