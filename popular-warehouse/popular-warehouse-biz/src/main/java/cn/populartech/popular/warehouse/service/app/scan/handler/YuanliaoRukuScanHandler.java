package cn.populartech.popular.warehouse.service.app.scan.handler;

import cn.populartech.popular.warehouse.dto.app.AppCommonScanSubmitReq;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.WmsOrder;
import cn.populartech.popular.warehouse.entity.WmsOrderDetail;
import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.service.app.scan.checker.ScanContext;
import org.springframework.stereotype.Component;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/21 10:39 PM
 * @Modified By
 */
@Component
public class YuanliaoRukuScanHandler extends ScanHandlerTemplate {



	public static OrderTypeEnum orderTypeEnum = OrderTypeEnum.YUAN_CAI_LIAO_SHOU_LIAO;

	@Override
	protected void changeStockAfterScanSubmit(WmsOrderTrackEntity track) {
		commonInsertStock(track);
	}



	@Override
	public void handlerScan(AppDoScanReq req) {
		yuanliaoScanSaveOrCancel(req);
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
