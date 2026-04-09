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
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/app/scan/common" )
@Tag(description = "app扫描-通用" , name = "app扫描-通用" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class AppScanCommonBaseController {

	@Autowired
	private ScanService scanService;
	@Autowired
	private WmsRtnoServiceImpl wmsRtnoService;
	@Autowired
	private WmsOrderServiceImpl wmsOrderService;
	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;
	@Autowired
	private WmsRtItemServiceImpl wmsRtItemService;
	@Autowired
	private WmsOrderDetailServiceImpl wmsOrderDetailService;



	/**
	 * 分页查询
	 * @param page 分页对象
	 * @param req 收料管理-收料单
	 * @return
	 */
	@Operation(summary = "通用单据分页查询" , description = "通用单据分页查询" )
	@GetMapping("/order/page" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Page<WmsOrderPageResp>> getCommonOrderPage(Page page, @Valid AppWmsOrderPageReq req) {
		WmsOrderPageReq pageReq = new WmsOrderPageReq();
		pageReq.setOrderNo(req.getOrderNo());
		pageReq.setOrderType(req.getOrderType());
		String[] statusIn = {"0","1"};
		pageReq.setStatusIn(Arrays.asList(statusIn));
		Page<WmsOrderPageResp> respPage = wmsOrderService.getBaseMapper().getPage(page, pageReq);
		return R.ok(respPage);
	}

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @return
	 */
	@Operation(summary = "通用料号分页查询" , description = "通用料号分页查询" )
	@GetMapping("/ordertrack/partno/page" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Page<AppScanPartNoPageResp>> getCommonOrderPartNoPage(Page page, @Valid AppCommonPartNoPageReq req) {
		Page<AppScanPartNoPageResp> respPage = wmsOrderTrackService.getBaseMapper().getCommonOrderPartNoPage(page,req);
		return R.ok(respPage);
	}

	@Operation(summary = "通用料号项次分页查询" , description = "通用料号项次分页查询" )
	@GetMapping("/orderDetail/page" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Page<WmsOrderDetailPageResp>> getCommonOrderDetailPage(Page page, @Valid AppWmsOrderDetailPageReq req) {
		WmsOrderDetailPageReq pageReq = new WmsOrderDetailPageReq();
		pageReq.setOrderId(req.getOrderId());
		Page<WmsOrderDetailPageResp> pageResp = wmsOrderDetailService.getPage(page, pageReq);
		return R.ok(pageResp);
	}

	/**
	 * 分页查询
	 * @param page 分页对象
	 * @return
	 */
	@Operation(summary = "通用扫码历史分页查询" , description = "通用扫码历史分页查询" )
	@GetMapping("/ordertrack/page" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Page<AppOrderTrackPageResp>> getCommonOrderTrackPage(Page page, @Valid CommonOrderTrackPageReq req) {
		Page<AppOrderTrackPageResp> respPage = wmsOrderTrackService.getBaseMapper().getCommonOrderTrackPage(page, req);
		return R.ok(respPage);
	}


	@DSTransactional
	@Operation(summary = "扫码" , description = "扫码" )
	@PostMapping("/doscan" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Boolean> doScan(@Valid @RequestBody AppDoScanReq req) {
		scanService.commonDoScan(req);
		return R.ok(true);
	}
	@DSTransactional
	@Operation(summary = "提交扫码历史" , description = "提交扫码历史" )
	@PostMapping("/submit" )
	@PreAuthorize("@pms.hasPermission('app_common_scan_'+T(cn.populartech.popular.warehouse.enums.OrderTypeEnum).checkCodeAuth(#req.orderType))" )
	public R<Boolean> submit(@RequestBody @Valid AppCommonScanSubmitReq req) {
		scanService.commonSubmit(req);
		return R.ok(true);
	}

}
