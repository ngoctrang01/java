package cn.populartech.popular.warehouse.controller.app;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.warehouse.dto.app.AppStockScanReq;
import cn.populartech.popular.warehouse.dto.app.AppStockScanResp;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/5 9:40 PM
 * @Modified By
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/app/stock" )
@Tag(description = "app扫描-库存管理" , name = "app扫描-库存管理" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class AppStockController {

	@Autowired
	private WmsStockServiceImpl wmsStockService;



	@Operation(summary = "转储位" , description = "转储位" )
	@SysLog("转储位" )
	@PutMapping("/changeLocation")
	@PreAuthorize("@pms.hasPermission('wms_app_stock_change_location')" )
	public R<AppStockScanResp> changeLocation(@RequestBody @Valid AppStockScanReq req) {
		return R.ok(wmsStockService.changeLocation(req));
	}



	@Operation(summary = "禁用" , description = "禁用 传入 reelNo 集合" )
	@SysLog("禁用" )
	@PutMapping("/disable")
	@PreAuthorize("@pms.hasPermission('wms_app_stock_disable')" )
	public R<Boolean> disable(@RequestBody @Valid AppStockScanReq req) {
		wmsStockService.appDisable(req);
		return R.ok();
	}


	@Operation(summary = "启用" , description = "启用 传入 reelNo 集合" )
	@SysLog("启用" )
	@PutMapping("/enable")
	@PreAuthorize("@pms.hasPermission('wms_app_stock_enable')" )
	public R<Boolean> enable(@RequestBody @Valid AppStockScanReq req) {
		wmsStockService.appEnable(req);
		return R.ok();
	}
}
