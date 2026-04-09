package cn.populartech.popular.warehouse.service.app.scan.handler;

import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppCommonScanSubmitReq;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.WmsOrder;
import cn.populartech.popular.warehouse.entity.WmsOrderDetail;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.service.app.scan.checker.ScanContext;
import cn.populartech.popular.warehouse.util.QrcodeUtils;
import org.springframework.stereotype.Component;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/21 10:39 PM
 * @Modified By
 */
@Component
public class PandianScanHandler extends ScanHandlerTemplate {

	public static OrderTypeEnum orderTypeEnum = OrderTypeEnum.PAN_DIAN_DAN;

	@Override
	protected void changeStockAfterScanSubmit(WmsOrderTrackEntity track) {

	}

	@Override
	public void handlerScan(AppDoScanReq req) {
		ReelQrcodeContent reelQrcodeContent = QrcodeUtils.parseReelQrcode(req.getQrcodeMsg());
		if (reelQrcodeContent.getReelType() == 1){
			yuanliaoScanSaveOrCancel(req);
		} else if (reelQrcodeContent.getReelType() == 2){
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
