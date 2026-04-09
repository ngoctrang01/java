package cn.populartech.popular.warehouse.service.app.scan.handler;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppCommonScanSubmitReq;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.WmsOrder;
import cn.populartech.popular.warehouse.entity.WmsOrderDetail;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.service.app.scan.checker.ScanContext;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/21 10:39 PM
 * @Modified By
 */
@Component
public class DiaoboScanHandler extends ScanHandlerTemplate {

	public static OrderTypeEnum orderTypeEnum = OrderTypeEnum.DIAO_BO_DAN;

	@Autowired
	private WmsStockServiceImpl wmsStockService;

	@Override
	protected void changeStockAfterScanSubmit(WmsOrderTrackEntity track) {
		// 只有调拨入库才做这个处理
		WmsStockEntity byReelNo = wmsStockService.getByReelNo(track.getReelNo());
		if (byReelNo == null){
			throw new CheckedException("该料卷号不存在");
		}
		byReelNo.setWarehouseId(track.getTargetWhid());
		byReelNo.setLocationId(track.getTargetLocid());
		wmsStockService.updateById(byReelNo);
	}

	@Override
	public void handlerScan(AppDoScanReq req) {
		ReelQrcodeContent reelQrcodeContent = parseContent(req.getQrcodeMsg());
		Integer reelType = reelQrcodeContent.getReelType();
		if (reelType == 1){
			yuanliaoScanSaveOrCancel(req);
		} else if (reelType == 2){
			chengpinScanSaveOrCancel(req);
		}
	}

	@Override
	public void handlerSubmit(AppCommonScanSubmitReq req) {
		commonSubmit(req);
	}

	@Override
	public boolean accept(String orderType) {
		return orderTypeEnum.getOrderType().equals(orderType);
	}

	@Override
	public void afterSaveTrack(ScanContext<WmsOrder, WmsOrderDetail> scanContext) {

	}

}
