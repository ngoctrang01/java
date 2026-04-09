package cn.populartech.popular.warehouse.controller;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.entity.SysPkspecEntity;
import cn.populartech.popular.warehouse.service.SysPkspecService;
import org.springframework.security.access.prepost.PreAuthorize;
import cn.populartech.popular.common.excel.annotation.ResponseExcel;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpHeaders;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 包装
 *
 * @author popular
 * @date 2024-10-18 10:43:33
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sysPkspec" )
@Tag(description = "sysPkspec" , name = "包装管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class SysPkspecController {

    private final  SysPkspecService sysPkspecService;

    /**
     * 分页查询
     * @param page 分页对象
     * @param sysPkspec 包装
     * @return
     */
    @Operation(summary = "分页查询" , description = "分页查询" )
    @GetMapping("/page" )
 	@Inner(value = false)
    public R getSysPkspecPage(@ParameterObject Page page, @ParameterObject SysPkspecEntity sysPkspec) {
        LambdaQueryWrapper<SysPkspecEntity> wrapper = Wrappers.lambdaQuery();
		wrapper.like(SysPkspecEntity::getPkspecName, sysPkspec.getPkspecName());
		if(!StringUtils.isEmpty(sysPkspec.getEnabled())){
			wrapper.eq(SysPkspecEntity::getEnabled, sysPkspec.getEnabled());
		}
		PopularUser user = SecurityUtils.getUser();
		if(null != user){
			wrapper.eq(SysPkspecEntity::getTenantId, user.getTenantId().intValue());
		}
        return R.ok(sysPkspecService.page(page, wrapper));
    }


    /**
     * 通过id查询包装
     * @param pksId id
     * @return R
     */
    @Operation(summary = "通过id查询" , description = "通过id查询" )
    @GetMapping("/{pksId}" )
    @PreAuthorize("@pms.hasPermission('wms_sysPkspec_view')" )
    public R getById(@PathVariable("pksId" ) Integer pksId) {
        return R.ok(sysPkspecService.getById(pksId));
    }

    /**
     * 新增包装
     * @param sysPkspec 包装
     * @return R
     */
    @Operation(summary = "新增包装" , description = "新增包装" )
    @SysLog("新增包装" )
    @PostMapping
    @PreAuthorize("@pms.hasPermission('wms_sysPkspec_add')" )
    public R save(@RequestBody SysPkspecEntity sysPkspec) {
		PopularUser user = SecurityUtils.getUser();
		sysPkspec.setTenantId(user.getTenantId().intValue());
        return R.ok(sysPkspecService.save(sysPkspec));
    }

    /**
     * 修改包装
     * @param sysPkspec 包装
     * @return R
     */
    @Operation(summary = "修改包装" , description = "修改包装" )
    @SysLog("修改包装" )
    @PutMapping
    @PreAuthorize("@pms.hasPermission('wms_sysPkspec_edit')" )
    public R updateById(@RequestBody SysPkspecEntity sysPkspec) {
        return R.ok(sysPkspecService.updateById(sysPkspec));
    }

    /**
     * 通过id删除包装
     * @param ids pksId列表
     * @return R
     */
    @Operation(summary = "通过id删除包装" , description = "通过id删除包装" )
    @SysLog("通过id删除包装" )
    @DeleteMapping
    @PreAuthorize("@pms.hasPermission('wms_sysPkspec_del')" )
    public R removeById(@RequestBody Integer[] ids) {
        return R.ok(sysPkspecService.removeBatchByIds(CollUtil.toList(ids)));
    }


    /**
     * 导出excel 表格
     * @param sysPkspec 查询条件
   	 * @param ids 导出指定ID
     * @return excel 文件流
     */
    @ResponseExcel
    @GetMapping("/export")
    @PreAuthorize("@pms.hasPermission('wms_sysPkspec_export')" )
    public List<SysPkspecEntity> export(SysPkspecEntity sysPkspec,Integer[] ids) {
        return sysPkspecService.list(Wrappers.lambdaQuery(sysPkspec).in(ArrayUtil.isNotEmpty(ids), SysPkspecEntity::getPksId, ids));
    }

	@GetMapping("/getSysmodelByName")
	public List getSysPkspecList(@RequestParam("pksId") Object pksId) {
		PopularUser user = SecurityUtils.getUser();
		SysPkspecEntity sysModel = new SysPkspecEntity();
		sysModel.setTenantId(user.getTenantId().intValue());
		QueryWrapper<SysPkspecEntity> wrapper = Wrappers.query(sysModel);
		//wrapper.last("limit 100");
		List<Map<String, Object>> list = new ArrayList<>();
		if(null !=pksId){
			wrapper.like("pkspec_name",pksId).or().eq("pks_id",pksId);
		}
		list.addAll(sysPkspecService.listMaps(wrapper));
		return list;
	}
}