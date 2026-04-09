package cn.populartech.popular.warehouse.controller;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsWarehouseType;
import cn.populartech.popular.warehouse.service.WmsWarehouseTypeService;
import cn.populartech.popular.warehouse.util.WmsUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/wms" )
@Tag(description = "仓库类型", name = "仓库类型")
public class WmsWarehouseTypeController {

	private final WmsWarehouseTypeService wmsWarehouseTypeService;

	@SysLog("新增仓库类型记录表" )
	@Operation(summary = "新增仓库类型记录表" )
	@PostMapping("/save" )
	@PreAuthorize("@pms.hasPermission('wms_warehouse_type_add')" )
	public R save(@RequestBody WmsWarehouseType wmsWarehouseType) throws Exception {
		if (StringUtils.isBlank(wmsWarehouseType.getTypeName())) {
			return R.failed(false,"请填写类型名称");
		}

		if (StringUtils.isBlank(wmsWarehouseType.getTypeCode())) {
			return R.failed(false,"请填写类型代码");
		} else {
			boolean ifTrue = WmsUtil.isContainChinese(wmsWarehouseType.getTypeCode());
			if (ifTrue) {
				return R.ok(false,"类型代码不能含有中文字符");
			}
		}

		if (StringUtils.isBlank(wmsWarehouseType.getEnabled())) {
			return R.failed(false,"请选择是否可用");
		}

		PopularUser user = SecurityUtils.getUser();
		// 校验类型代码是否唯一(租户ID，类型代码)
		boolean isOnly = wmsWarehouseTypeService.fixTypeCodeOnly(user.getTenantId().intValue(), wmsWarehouseType.getTypeCode());
		if (isOnly) {
			return R.failed(false,"类型代码已存在");
		}

		wmsWarehouseType.setTenantId(user.getTenantId());
		wmsWarehouseType.setCreateBy(user.getUsername());
		wmsWarehouseType.setDeptId(user.getDeptId());
		return R.ok(wmsWarehouseTypeService.saveInfo(wmsWarehouseType));
	}

	@Operation(summary = "分页查询" )
	@GetMapping("/page" )
	@PreAuthorize("@pms.hasPermission('wms_warehouse_type_view')" )
	public R getWmsWarehouseTypePage(Page page, WmsWarehouseType wmsWarehouseType) {
		WmsWarehouseType queryWms = new WmsWarehouseType();

		PopularUser user = SecurityUtils.getUser();
		queryWms.setTenantId(user.getTenantId());
		queryWms.setDeptId(null);
		QueryWrapper queryWrapper = Wrappers.query(queryWms);

		if (StringUtils.isNotBlank(wmsWarehouseType.getTypeName())) {
			queryWrapper.like("type_name", wmsWarehouseType.getTypeName());
		}
		if (StringUtils.isNotBlank(wmsWarehouseType.getTypeCode())) {
			queryWrapper.like("type_code", wmsWarehouseType.getTypeCode());
		}
		queryWrapper.orderByDesc("create_time");
		return R.ok(wmsWarehouseTypeService.page(page, queryWrapper));
	}

	@Operation(summary = "根据ID更新" )
	@PutMapping("/updateById")
	@PreAuthorize("@pms.hasPermission('wms_warehouse_type_edit')" )
	public R updateById(@RequestBody WmsWarehouseType wmsWarehouseType) {
		return R.ok(wmsWarehouseTypeService.updateWmsWarehouseType(wmsWarehouseType));
	}

	@Operation(summary = "根据ID删除" )
	@DeleteMapping("/delType/{typeId}" )
	@PreAuthorize("@pms.hasPermission('wms_warehouse_type_del')" )
	public R removeById(@PathVariable Integer typeId) {
		return R.ok(wmsWarehouseTypeService.removeWarehouseTypeById(typeId));
	}

}
