package cn.populartech.popular.warehouse.service.app.scan.checker;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.enums.OrderTypeEnum;
import cn.populartech.popular.warehouse.service.impl.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/17 11:08 AM
 * @Modified By
 */
@Component
public class YuanliaoChengpinCommonScanChecker extends YuanliaoReelQrcodeContentCheckerTemplate<WmsOrder, WmsOrderDetail> {
	@Autowired
	private WmsOrderServiceImpl wmsOrderService;
	@Autowired
	private WmsOrderDetailServiceImpl wmsOrderDetailService;

	@Autowired
	private WmsOrderTypeLinkMvtServiceImpl wmsOrderTypeLinkMvtService;



	@Override
	protected void checkQyt(WmsOrderDetail detail, Integer qty) {
		BigDecimal issueQty = detail.getIssueQty();
		BigDecimal actualQty = detail.getActualQty();
		if ((issueQty.subtract(actualQty)).compareTo(new BigDecimal(qty)) < 1) {
			throw new CheckedException("收料数量大于待收数量");
		}
	}

	@Override
	protected void checkItemStatus(WmsOrderDetail detail) {
		if (Integer.valueOf(2).equals(detail.getStatus())) {
			throw new CheckedException("该料号已经收料完成");
		}
	}

	@Override
	protected void checkItemDatecode(WmsOrderDetail detail, String datecode) {
//		if (detail.getda() != datecode){
//			throw new CheckedException("Datecode与收料单设置不一致");
//		}
	}

	@Override
	protected WmsOrderDetail getItemByOrderIdAndPartId(Integer id, Integer partId) {
		WmsOrderDetail detail = wmsOrderDetailService.lambdaQuery()
				.eq(WmsOrderDetail::getPartId, partId)
				.eq(WmsOrderDetail::getOrderId, id)
				.oneOpt()
				.orElseThrow(() -> new CheckedException("料号与单据不一致"));
		return detail;
	}

	@Override
	protected Integer getVenderId(WmsOrder detail) {
		return detail.getVendorId();
	}

	@Override
	protected WmsOrder getOrderById(Integer id) {
		WmsOrder order = wmsOrderService.lambdaQuery()
				.eq(WmsOrder::getOrderId, id)
				.oneOpt()
				.orElseThrow(() -> new CheckedException("当前单据不存在"));
		return order;
	}

	@Override
	protected void checkSpecial(AppDoScanReq req, ScanContext<WmsOrder, WmsOrderDetail> wmsOrderWmsOrderDetailScanContext) {
		String orderType = req.getOrderType();

		boolean appNeedLocation = OrderTypeEnum.isAppNeedLocation(orderType);
		boolean appDiaobodanNeedLocation = false;
		OrderTypeEnum orderTypeEnum = OrderTypeEnum.getByCode(orderType);
		if (orderTypeEnum == null){
			throw new CheckedException("单据类型不存在");
		}
		if (orderTypeEnum != null && orderTypeEnum.equals(OrderTypeEnum.DIAO_BO_DAN)){
			if (req.getDiaoboType() == null){
				throw new CheckedException("请传入调拨单类型");
			}
			if (req.getDiaoboType() == 2){
				appDiaobodanNeedLocation = true;
			}
		}
		if ((appDiaobodanNeedLocation || appNeedLocation) && (req.getWarehouseId() == null ||StringUtils.isBlank(req.getLocationNo()))){
			throw new CheckedException("需要储位信息和仓库信息");
		}
		WmsOrder order = wmsOrderWmsOrderDetailScanContext.getOrder();
		Boolean  notExits =  wmsOrderTypeLinkMvtService.lambdaQuery()
				.eq(WmsOrderTypeLinkMvtEntity::getOrderType, orderType)
				.eq(WmsOrderTypeLinkMvtEntity::getOrderTypeId, order.getOrderTypeId())
				.count() == 0;

		if (notExits){
			// 强校验，一方面是为了权限，另一方面也是为了防止前端传入错误的收料单类型
			throw new CheckedException("收料单类型与收料单不一致");
		}

	}
}
