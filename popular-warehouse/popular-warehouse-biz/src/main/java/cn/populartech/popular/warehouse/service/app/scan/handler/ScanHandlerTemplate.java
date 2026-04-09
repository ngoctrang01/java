package cn.populartech.popular.warehouse.service.app.scan.handler;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppCommonScanSubmitReq;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.service.app.scan.checker.ScanContext;
import cn.populartech.popular.warehouse.service.app.scan.checker.YuanliaoChengpinCommonScanChecker;
import cn.populartech.popular.warehouse.service.impl.*;
import cn.populartech.popular.warehouse.util.QrcodeUtils;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.util.CollectionUtils;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/21 10:36 PM
 * @Modified By
 */
public abstract class ScanHandlerTemplate {

	@Autowired
	private YuanliaoChengpinCommonScanChecker commonScanChecker;

	@Autowired
	@Lazy
	private ScanService scanService;

	@Autowired
	private SysPartServiceImpl sysPartService;

	@Autowired
	private GSnStatusServiceImpl gSnStatusService;

	@Autowired
	private WmsOrderServiceImpl wmsOrderService;

	@Autowired
	private WmsOrderDetailServiceImpl wmsOrderDetailService;

	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;
	@Autowired
	private WmsOrderTypeLinkMvtServiceImpl wmsOrderTypeLinkMvtService;

	@Autowired
	private WmsStockServiceImpl wmsStockService;


	public ReelQrcodeContent parseContent(String qrcodeMsg){
		ReelQrcodeContent reelQrcodeContent = QrcodeUtils.parseReelQrcode(qrcodeMsg);
		return reelQrcodeContent;
	}


	public ScanContext<WmsOrder, WmsOrderDetail> yuanliaoCheckAndBuildContext(AppDoScanReq req){
		ReelQrcodeContent reelQrcodeContent = parseContent(req.getQrcodeMsg());
		ScanContext<WmsOrder, WmsOrderDetail> scanContext = commonScanChecker.check(req, reelQrcodeContent);
		return scanContext;
	}

	public void yuanliaoCancleScan(ScanContext<WmsOrder, WmsOrderDetail> scanContext){
		Integer diaoboType = scanContext.getReq().getDiaoboType();
		boolean isDiaobochuku = diaoboType != null && diaoboType == 1;
		scanService.cancelScan(scanContext.getOrder().getOrderNo(),
				scanContext.getSysPart().getPartId(), isDiaobochuku, WmsOrderTrackServiceImpl.COMMON_ORDER_SOURCE, scanContext.getReelQrcodeContent().getReelNo());
	}

	private void yuanliaoSaveScan(ScanContext<WmsOrder, WmsOrderDetail> scanContext) {
		String orderNo = scanContext.getOrder().getOrderNo();
		SysPart sysPart = scanContext.getSysPart();
		SysVendor sysVendor = scanContext.getSysVendor();
		ReelQrcodeContent reelQrcodeContent = scanContext.getReelQrcodeContent();
		Integer itemSeq = scanContext.getItem().getItemSeq();
		AppDoScanReq req = scanContext.getReq();
		WmsWarehouse wmsWarehouse = scanContext.getWmsWarehouse();
		WmsLocation wmsLocation = scanContext.getWmsLocation();
		boolean isDiaobochuku = req.getDiaoboType() != null && req.getDiaoboType() == 1;
		scanService.saveScan(orderNo, itemSeq, reelQrcodeContent, sysPart, sysVendor, isDiaobochuku, wmsWarehouse, wmsLocation, 0);
	}


	public void yuanliaoScanSaveOrCancel(AppDoScanReq req){
		ScanContext<WmsOrder, WmsOrderDetail> scanContext = yuanliaoCheckAndBuildContext(req);
		if (req.getActionType() == 1){
			yuanliaoSaveScan(scanContext);
		} else if (req.getActionType() == 2){
			yuanliaoCancleScan(scanContext);
		}
	}

	public List<GSnStatusEntity> chengpinScanBox(String scanNo){
		return gSnStatusService.getByScanNo(scanNo);
	}


	public List<ScanContext<WmsOrder, WmsOrderDetail>> chengpinCheckAndBuildContext(AppDoScanReq req){
		ReelQrcodeContent reelQrcodeContent = parseContent(req.getQrcodeMsg());
		List<GSnStatusEntity> gSnStatusEntities = chengpinScanBox(reelQrcodeContent.getReelNo());
		if (CollectionUtils.isEmpty(gSnStatusEntities)){
			throw new RuntimeException("扫描的盒子不存在");
		}
		List<Integer> partIds = gSnStatusEntities.stream().map(GSnStatusEntity::getPartId).collect(Collectors.toList());
		Map<Integer, SysPart> sysPartMap = sysPartService.lambdaQuery().in(SysPart::getPartId, partIds).list().stream().collect(Collectors.toMap(SysPart::getPartId, Function.identity(), (a, b) -> a));
		List<ScanContext<WmsOrder, WmsOrderDetail>> scanContexts = gSnStatusEntities.stream().map(e -> {
			String reelNo = e.getBoxNo();
			Integer partId = e.getPartId();
			String partNo = sysPartMap.get(partId).getPartNo();
			ReelQrcodeContent content = new ReelQrcodeContent(reelNo);
			content.setPartNo(partNo);
			content.setQty(1);
			ScanContext<WmsOrder, WmsOrderDetail> scanContext = commonScanChecker.check(req, content);
			return scanContext;
		}).collect(Collectors.toList());
		return scanContexts;
	}

	public void chengpinScanSaveOrCancel(AppDoScanReq req){
		List<ScanContext<WmsOrder, WmsOrderDetail>> scanContexts = chengpinCheckAndBuildContext(req);
		boolean isDiaobochuku = req.getDiaoboType() != null && req.getDiaoboType() == 1;
		Integer orderSource = WmsOrderTrackServiceImpl.COMMON_ORDER_SOURCE;
		for (ScanContext<WmsOrder, WmsOrderDetail> scanContext : scanContexts) {
			if (req.getActionType() == 1){
				scanService.saveScan(scanContext.getOrder().getOrderNo(), scanContext.getItem().getItemSeq(), scanContext.getReelQrcodeContent(), scanContext.getSysPart(), scanContext.getSysVendor(), isDiaobochuku, scanContext.getWmsWarehouse(), scanContext.getWmsLocation(), orderSource);
			} else if (req.getActionType() == 2){
				scanService.cancelScan(scanContext.getOrder().getOrderNo(),
						scanContext.getSysPart().getPartId(), isDiaobochuku, orderSource, scanContext.getReelQrcodeContent().getReelNo());
			}
		}

	}


	/**
	 * 原料成品本质是一样的
	 * @param req
	 */
	@DSTransactional
	public void commonSubmit(AppCommonScanSubmitReq req) {
		boolean isDiaobochuku = req.getDiaoboType() != null && req.getDiaoboType() == 1;
		Integer orderId = req.getId();
		WmsOrder wmsOrder = wmsOrderService.getById(orderId);
		if(wmsOrder == null){
			throw new RuntimeException("单据不存在");
		}
		WmsOrderTypeLinkMvtEntity wmsOrderTypeLinkMvt = wmsOrderTypeLinkMvtService.getById(wmsOrder.getOrderTypeId());
		if (!wmsOrderTypeLinkMvt.getOrderType().equals(req.getOrderType())){
			throw new RuntimeException("单据类型不匹配");
		}
		String orderNo = wmsOrder.getOrderNo();
		int id = SecurityUtils.getUser().getId().intValue();
		List<WmsOrderTrackEntity> list = wmsOrderTrackService
				.lambdaQuery()
				.eq(WmsOrderTrackEntity::getOrderNo, orderNo)
				.eq(WmsOrderTrackEntity::getOrderSource, WmsOrderTrackServiceImpl.COMMON_ORDER_SOURCE)
				.eq(isDiaobochuku, WmsOrderTrackEntity::getSourceScanUserid, id)
				.eq(!isDiaobochuku, WmsOrderTrackEntity::getScanUserid, id)
				.eq(WmsOrderTrackEntity::getStatus, 0).list();
		if (CollectionUtils.isEmpty(list)){
			throw new RuntimeException("没有未提交的扫描记录");
		}
		for (WmsOrderTrackEntity track : list) {
			Integer itemSeq = track.getItemSeq();
			WmsOrderDetail one = wmsOrderDetailService.lambdaQuery()
					.eq(WmsOrderDetail::getOrderId, orderId)
					.eq(WmsOrderDetail::getItemSeq, itemSeq).one();
			if (one == null){
				throw new CheckedException("orderSn="+orderNo+",项次="+itemSeq+"的项次不存在。");
			}
			if (one.getStatus() == 2){
				throw new CheckedException("orderSn="+orderNo+",项次="+itemSeq+"已经完成扫描操作。");
			}
			BigDecimal issueQty = one.getIssueQty();
			BigDecimal actualQty = one.getActualQty();
			if (issueQty.equals(actualQty)){
				throw new CheckedException("orderSn="+orderNo+",项次="+itemSeq+"需求数量已经完成。");
			}
			Integer qty = track.getQty();
			if (isDiaobochuku){
				// 调拨出库有点特殊，需要校验源库存
				qty = track.getSourceQty();
			}
			boolean b = actualQty.add(new BigDecimal(qty)).compareTo(issueQty) > 1;
			if (b){
				throw new CheckedException("orderSn="+orderNo+",项次="+itemSeq+"扫描数量超出需求数量。");
			}
			if (isDiaobochuku){
				// 调拨出库，不做其他处理。
				track.setSourceScanUserid(SecurityUtils.getUser().getId().intValue());
				track.setSourceCommitTime(LocalDateTime.now());
			} else {
				one.setActualQty(actualQty.add(new BigDecimal(qty)));
				if (one.getActualQty().equals(one.getIssueQty())){
					one.setStatus(2);
				}else {
					one.setStatus(1);
				}
				wmsOrderDetailService.updateById(one);
				track.setStatus(1);
				track.setCommitUserid(SecurityUtils.getUser().getId().intValue());
				track.setCommitTime(LocalDateTime.now());
				wmsOrderTrackService.updateById(track);
				changeStockAfterScanSubmit(track);
			}

		}

	}

	/**
	 * 入库，扫码就入库
	 * @param track
	 */
	public void commonInsertStock(WmsOrderTrackEntity track) {
		String reelNo = track.getReelNo();
		WmsStockEntity byReelNo = wmsStockService.getByReelNo(reelNo);
		if (byReelNo != null && byReelNo.getStatus() == 0) {
			throw new CheckedException("该料卷已经入库,请检查！");
		}
		WmsStockEntity wmsStockEntity = new WmsStockEntity();
		wmsStockEntity.setGroupId(track.getGroupId());
		wmsStockEntity.setReelNo(track.getReelNo());
		wmsStockEntity.setStatus(0);
		wmsStockEntity.setLocationId(track.getTargetLocid());
		wmsStockEntity.setWarehouseId(track.getTargetWhid());
		wmsStockEntity.setInstockTime(LocalDateTime.now());
		wmsStockEntity.setQty(new BigDecimal(track.getQty()));
		wmsStockEntity.setPartId(track.getPartId());
		wmsStockService.save(wmsStockEntity);
	}

	/**
	 * 通用出库
	 * @param track
	 */
	public void commonChuku(WmsOrderTrackEntity track) {
		String reelNo = track.getReelNo();
		WmsStockEntity byReelNo = wmsStockService.getByReelNo(reelNo);
		if (byReelNo == null) {
			throw new CheckedException("该料卷不在库中");
		}
		WmsStockEntity wmsStockEntity = new WmsStockEntity();
		wmsStockEntity.setStatus(1);
//		wmsStockEntity.setLocationId(null);
//		wmsStockEntity.setWarehouseId(null);
		wmsStockService.updateById(wmsStockEntity);

	}

	/**
	 * 扫描提交后，改变入库或者改变库存
	 * @param track
	 */
	protected abstract void changeStockAfterScanSubmit(WmsOrderTrackEntity track);


	public abstract void handlerScan(AppDoScanReq req);

	public abstract void handlerSubmit(@Valid AppCommonScanSubmitReq req);

	public abstract boolean accept(String orderType);

	public abstract void afterSaveTrack(ScanContext<WmsOrder, WmsOrderDetail> scanContext);
}
