package cn.populartech.popular.warehouse.service.app.scan.checker;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.WmsRtItemEntity;
import cn.populartech.popular.warehouse.entity.WmsRtnoEntity;
import cn.populartech.popular.warehouse.service.impl.WmsRtItemServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsRtnoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/17 11:08 AM
 * @Modified By
 */
@Component
public class RtnoScanChecker extends YuanliaoReelQrcodeContentCheckerTemplate<WmsRtnoEntity, WmsRtItemEntity> {
	@Autowired
	private WmsRtItemServiceImpl wmsRtItemService;
	@Autowired
	private WmsRtnoServiceImpl wmsRtnoService;

	@Override
	protected void checkSpecial(AppDoScanReq req, ScanContext<WmsRtnoEntity, WmsRtItemEntity> wmsRtnoEntityWmsRtItemEntityScanContext) {

	}

	@Override
	protected void checkQyt(WmsRtItemEntity wmsRtItemEntity, Integer qty) {
		Integer incomingQty = wmsRtItemEntity.getIncomingQty();
		Integer receiveQty = wmsRtItemEntity.getReceiveQty();
		if (incomingQty - receiveQty < qty) {
			throw new CheckedException("收料数量大于待收数量");
		}
	}

	@Override
	protected void checkItemStatus(WmsRtItemEntity wmsRtItemEntity) {
		if (Integer.valueOf(3).equals(wmsRtItemEntity.getStatus())) {
			throw new CheckedException("该料号已经收料完成");
		}
	}

	@Override
	protected void checkItemDatecode(WmsRtItemEntity wmsRtItemEntity, String datecode) {
		if (wmsRtItemEntity.getDatecode() != datecode){
			throw new CheckedException("Datecode与收料单设置不一致");
		}
	}

	@Override
	protected WmsRtItemEntity getItemByOrderIdAndPartId(Integer id, Integer partId) {
		WmsRtItemEntity rtItemEntity = wmsRtItemService.lambdaQuery()
				.eq(WmsRtItemEntity::getPartId, partId)
				.eq(WmsRtItemEntity::getRtId, id)
				.oneOpt()
				.orElseThrow(() -> new CheckedException("料号与收料单不一致"));
		return rtItemEntity;
	}

	@Override
	protected Integer getVenderId(WmsRtnoEntity wmsRtnoEntity) {
		return wmsRtnoEntity.getVendorId();
	}

	@Override
	protected WmsRtnoEntity getOrderById(Integer id) {
		WmsRtnoEntity rtnoEntity = wmsRtnoService.lambdaQuery()
				.eq(WmsRtnoEntity::getRtId, id)
				.oneOpt()
				.orElseThrow(() -> new CheckedException("收料单不存在"));
		return rtnoEntity;
	}
}
