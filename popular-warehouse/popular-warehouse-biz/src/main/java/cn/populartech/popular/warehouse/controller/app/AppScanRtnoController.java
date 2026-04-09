package cn.populartech.popular.warehouse.controller.app;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.dto.*;
import cn.populartech.popular.warehouse.dto.app.*;
import cn.populartech.popular.warehouse.service.impl.*;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/11 6:32 PM
 * @Modified By
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/app/scan/rtno" )
@Tag(description = "app扫描-原料收料" , name = "app扫描-原料收料" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class AppScanRtnoController {

	private final ScanService scanService;
	private final WmsRtnoServiceImpl wmsRtnoService;

	private final WmsOrderTrackServiceImpl wmsOrderTrackService;

	private final WmsRtItemServiceImpl wmsRtItemService;

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @param req 收料管理-收料单
	 * @return
	 */
	@Operation(summary = "收料单号分页查询" , description = "收料单号分页查询" )
	@GetMapping("/page" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Page<WmsRtnoEntityPageResp>> getwmsRtnoPage(Page page, AppWmsRtnoPageReq req) {
		WmsRtnoPageReq wmsRtnoPageReq = new WmsRtnoPageReq();
		wmsRtnoPageReq.setRtNo(req.getRtNo());
		Integer[] statusIn = {0,1};
		wmsRtnoPageReq.setStatusIn(Arrays.asList(statusIn));
		Page<WmsRtnoEntityPageResp> respPage = wmsRtnoService.getBaseMapper().getwmsRtnoPage(page, wmsRtnoPageReq);
		return R.ok(respPage);
	}

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @param req 收料管理-收料单
	 * @return
	 */
	@Operation(summary = "收料单项次分页查询" , description = "收料单项次分页查询" )
	@GetMapping("/item/page" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Page<WmsRtItemPageResp>> getwmsRtItemPage(Page page, @Valid AppWmsRtItemPageReq req) {
		WmsRtItemPageReq wmsRtItemPageReq = new WmsRtItemPageReq();
		wmsRtItemPageReq.setRtId(req.getRtId());
		Page<WmsRtItemPageResp> resp = wmsRtItemService.getPage(page, wmsRtItemPageReq);
		return R.ok(resp);
	}


	/**
	 * 分页查询
	 * @param page 分页对象
	 * @return
	 */
	@Operation(summary = "收料料号分页查询" , description = "收料料号分页查询" )
	@GetMapping("/ordertrack/partno/page" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Page<AppScanPartNoPageResp>> getOrderTrackRtnoPartNoPage(Page page) {
		Page<AppScanPartNoPageResp> respPage = wmsOrderTrackService.getBaseMapper().getRtnoPartNoPage(page);
		return R.ok(respPage);
	}

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @return
	 */
	@Operation(summary = "收料扫码历史分页查询" , description = "收料扫码历史分页查询" )
	@GetMapping("/ordertrack/page" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Page<AppOrderTrackPageResp>> getRtnoOrderTrackPage(Page page,AppGetRtnoOrderTrackPageReq req) {
		Page<AppOrderTrackPageResp> respPage = wmsOrderTrackService.getBaseMapper().getRtnoOrderTrackPage(page, req);
		return R.ok(respPage);
	}


	@DSTransactional
	@Operation(summary = "扫码" , description = "扫码" )
	@PostMapping("/doscan" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Boolean> doScan(@RequestBody @Valid AppDoScanReq req) {
		scanService.rtnoDoScan(req);
		return R.ok(true);
	}
	@DSTransactional
	@Operation(summary = "提交扫码历史" , description = "提交扫码历史" )
	@PostMapping("/submit" )
	@PreAuthorize("@pms.hasPermission('app_wmsRtno')" )
	public R<Boolean> submit(@RequestBody @Valid AppRtnoScanSubmit req) {
		scanService.rtnoSubmit(req.getId());
		return R.ok(true);
	}
}
