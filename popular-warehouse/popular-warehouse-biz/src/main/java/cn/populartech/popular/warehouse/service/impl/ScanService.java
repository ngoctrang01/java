package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.util.CheckRecordExist;
import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppCommonScanSubmitReq;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.service.app.scan.checker.ScanContext;
import cn.populartech.popular.warehouse.service.app.scan.checker.YuanliaoChengpinCommonScanChecker;
import cn.populartech.popular.warehouse.service.app.scan.checker.RtnoScanChecker;
import cn.populartech.popular.warehouse.service.app.scan.handler.ScanHandlerTemplate;
import cn.populartech.popular.warehouse.util.QrcodeUtils;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/11 7:11 PM
 * @Modified By
 */
@Service
public class ScanService {
	@Autowired
	private RtnoScanChecker rtnoScanChecker;
	@Autowired
	private WmsRtItemServiceImpl wmsRtItemService;
	@Autowired
	private SysVendorServiceImpl sysVendorService;
	@Autowired
	private WmsRtnoServiceImpl wmsRtnoService;
	@Autowired
	private SysPartServiceImpl sysPartService;
	@Autowired
	private SysVendorServiceImpl wmsVendorService;
	@Autowired
	private WmsOrderTrackServiceImpl wmsOrderTrackService;
	@Autowired
	private YuanliaoChengpinCommonScanChecker commonScanChecker;

	@Autowired
	private List<ScanHandlerTemplate> scanHandlers;

	public void checkReelQrcodeContent(@Valid ReelQrcodeContent reelQrcodeContent) {
		String reelNo = reelQrcodeContent.getReelNo();
		String partNo = reelQrcodeContent.getPartNo();
		String vendorCode = reelQrcodeContent.getVendorCode();
		String lotNo = reelQrcodeContent.getLotNo();
		String datecode = reelQrcodeContent.getDatecode();
		Integer qty = reelQrcodeContent.getQty();

		CheckRecordExist.check(reelQrcodeContent,
				ReelQrcodeContent::getPartNo,
				sysPartService::getOneByPartNo);

		CheckRecordExist.check(reelQrcodeContent,
				ReelQrcodeContent::getVendorCode,
				wmsVendorService::getOneByVendorCode);

	}

	/**
	 * 要校验 料号，数量，供应商
	 * @param req
	 */
	public void rtnoDoScan(AppDoScanReq req) {
		ReelQrcodeContent reelQrcodeContent = QrcodeUtils.parseReelQrcode(req.getQrcodeMsg());
		ScanContext<WmsRtnoEntity, WmsRtItemEntity> scanContext = rtnoScanChecker.check(req, reelQrcodeContent);
		if (req.getActionType() == 1){
			this.saveScan(scanContext.getOrder().getRtNo(),
					scanContext.getItem().getRtSeq(),
					scanContext.getReelQrcodeContent(),
					scanContext.getSysPart(),
					scanContext.getSysVendor(),
					false,
					scanContext.getWmsWarehouse(),
					scanContext.getWmsLocation(),
					WmsOrderTrackServiceImpl.RT_NO_SOURCE);
		} else if (req.getActionType() == 2){
			this.cancelScan(scanContext.getOrder().getRtNo(),
					scanContext.getSysPart().getPartId(),
					false, WmsOrderTrackServiceImpl.RT_NO_SOURCE,scanContext.getReelQrcodeContent().getReelNo());
		}
	}

	public void saveScan(String orderNo, Integer itemSeq, ReelQrcodeContent reelQrcodeContent, SysPart sysPart, SysVendor sysVendor, Boolean isDiaobochuku, WmsWarehouse wmsWarehouse, WmsLocation wmsLocation, Integer orderSource) {
		WmsOrderTrackEntity byOrderNoAndReelNo = wmsOrderTrackService.getByOrderNoAndReelNo(orderNo, reelQrcodeContent.getReelNo());
		if (byOrderNoAndReelNo != null ) {
			throw new CheckedException("该料卷已经扫描过了");
		}
		WmsOrderTrackEntity wmsOrderTrackEntity = new WmsOrderTrackEntity();
		wmsOrderTrackEntity.setOrderNo(orderNo);
		wmsOrderTrackEntity.setItemSeq(itemSeq);
		wmsOrderTrackEntity.setPartId(sysPart.getPartId());
		wmsOrderTrackEntity.setReelNo(reelQrcodeContent.getReelNo());
		wmsOrderTrackEntity.setDatecode(reelQrcodeContent.getDatecode());
		wmsOrderTrackEntity.setStatus(0);
		wmsOrderTrackEntity.setLotNo(reelQrcodeContent.getLotNo());
		wmsOrderTrackEntity.setOrderSource(orderSource);

		wmsOrderTrackEntity.setTargetWhid(Optional.ofNullable(wmsWarehouse).map(WmsWarehouse::getWarehouseId).orElse(null));

		wmsOrderTrackEntity.setTargetLocid(Optional.ofNullable(wmsLocation).map(WmsLocation::getLocationId).orElse(null));

		// 成品 不存在供应商
		wmsOrderTrackEntity.setVendorId(sysVendor==null ? null : sysVendor.getVendorId());
		if (isDiaobochuku != null && isDiaobochuku){
			// 调拨出库要单独处理
			wmsOrderTrackEntity.setSourceQty(reelQrcodeContent.getQty());
			wmsOrderTrackEntity.setSourceScanUserid(SecurityUtils.getUser().getId().intValue());
			wmsOrderTrackEntity.setSourceScanTime(LocalDateTime.now());
		} else {
			wmsOrderTrackEntity.setQty(reelQrcodeContent.getQty());
			wmsOrderTrackEntity.setScanUserid(SecurityUtils.getUser().getId().intValue());
			wmsOrderTrackEntity.setScanTime(LocalDateTime.now());
		}

		wmsOrderTrackService.save(wmsOrderTrackEntity);
	}



	public void cancelScan(String orderNo, Integer partId, Boolean isDiaobochuku, Integer orderSource, @NotNull String reelNo) {
		int userId = SecurityUtils.getUser().getId().intValue();
		Optional<WmsOrderTrackEntity> wmsOrderTrackEntity = wmsOrderTrackService.lambdaQuery()
				.eq(WmsOrderTrackEntity::getOrderNo, orderNo)
				.eq(WmsOrderTrackEntity::getPartId, partId)
				.eq(isDiaobochuku, WmsOrderTrackEntity::getSourceScanUserid, userId)
				.eq(!isDiaobochuku, WmsOrderTrackEntity::getScanUserid, userId)
				.eq(WmsOrderTrackEntity::getOrderSource, orderSource)
				.eq(WmsOrderTrackEntity::getReelNo, reelNo)
				.oneOpt();
		WmsOrderTrackEntity trackEntity = wmsOrderTrackEntity
				.orElseThrow(() -> new CheckedException("该料卷没有扫描过"));
		if (Integer.valueOf(1).equals(trackEntity.getStatus())){
			throw new CheckedException("该料卷已经提交，不能取消扫描");
		}
		wmsOrderTrackService.removeById(trackEntity.getGroupId());
	}



	public void commonDoScan(AppDoScanReq req) {
		String orderType = req.getOrderType();
		for (ScanHandlerTemplate scanHandler : scanHandlers) {
			if (scanHandler.accept(orderType)){
				scanHandler.handlerScan(req);
				return;
			}
		}
	}

	@DSTransactional
	public void rtnoSubmit(@NotNull(message = "请先选择单据") Integer id) {
		PopularUser user = SecurityUtils.getUser();
		WmsRtnoEntity byId = wmsRtnoService.getById(id);
		if (byId == null){
			throw new CheckedException("该单据不存在");
		}
		List<WmsOrderTrackEntity> list = wmsOrderTrackService.lambdaQuery().eq(WmsOrderTrackEntity::getOrderNo, byId.getRtNo())
				.eq(WmsOrderTrackEntity::getScanUserid, user.getId().intValue())
				.eq(WmsOrderTrackEntity::getOrderSource, WmsOrderTrackServiceImpl.RT_NO_SOURCE)
				.eq(WmsOrderTrackEntity::getStatus, 0)
				.list();

		if (CollectionUtils.isEmpty(list)){
			return;
		}
		for (WmsOrderTrackEntity wmsOrderTrackEntity : list) {
			String reelNo = wmsOrderTrackEntity.getReelNo();
			Integer partId = wmsOrderTrackEntity.getPartId();
			WmsRtItemEntity rtItemEntity = wmsRtItemService.lambdaQuery()
					.eq(WmsRtItemEntity::getRtId, byId.getRtId())
					.eq(WmsRtItemEntity::getPartId, partId)
					.oneOpt().orElse(null);
			if (rtItemEntity == null){
				throw new CheckedException("料卷编号："+reelNo +"，料号id:"+partId+"对应的收料单不存在！");
			}

			if (rtItemEntity.getStatus() == 2 || rtItemEntity.getIncomingQty() <= rtItemEntity.getReceiveQty()){
				throw new CheckedException("料卷编号："+reelNo +"，料号id:"+partId+"对应的收料单已经完成！");
			}

			int receiveQty = rtItemEntity.getReceiveQty() + wmsOrderTrackEntity.getQty();

			if (receiveQty > rtItemEntity.getIncomingQty()){
				throw new CheckedException("料卷编号："+reelNo +"，料号id:"+partId+"对应的收料单收料数量超过了收料数量！");
			}

			if (rtItemEntity.getStatus() == 0){
				rtItemEntity.setStatus(1);
			}
			// 收料完成
			if (rtItemEntity.getIncomingQty().equals(receiveQty)){
				rtItemEntity.setStatus(2);
			}
			// 修改已经收到的数量
			rtItemEntity.setReceiveQty(receiveQty);
			wmsRtItemService.updateById(rtItemEntity);
			// 提交
			wmsOrderTrackEntity.setStatus(1);
			wmsOrderTrackService.updateByIdAndSaveHt(wmsOrderTrackEntity);
		}

	}

	public void commonSubmit(@Valid AppCommonScanSubmitReq req) {
		String orderType = req.getOrderType();
		for (ScanHandlerTemplate scanHandler : scanHandlers) {
			if (scanHandler.accept(orderType)){
				scanHandler.handlerSubmit(req);
				return;
			}
		}
	}
}
