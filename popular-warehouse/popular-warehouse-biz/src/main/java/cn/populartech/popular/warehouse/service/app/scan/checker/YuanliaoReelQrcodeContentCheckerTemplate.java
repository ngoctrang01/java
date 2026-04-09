package cn.populartech.popular.warehouse.service.app.scan.checker;

import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.service.impl.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/17 9:58 AM
 * @Modified By
 */
public abstract class YuanliaoReelQrcodeContentCheckerTemplate<T,ITEM> {

	@Autowired
	private SysPartServiceImpl sysPartService;

	@Autowired
	private SysVendorServiceImpl sysVendorService;

	@Autowired
	private WmsLocationServiceImpl wmsLocationService;

	@Autowired
	private WmsWarehouseServiceImpl wmsWarehouseService;

	public ScanContext<T, ITEM> check(AppDoScanReq req, ReelQrcodeContent reelQrcodeContent){
		Integer id = req.getId();
		Integer actionType = req.getActionType();

		if (reelQrcodeContent == null){
			throw new CheckedException("二维码格式异常");
		}

		// 2 校验收料单是否存在
		T t = this.getOrderById(id);
		if (t == null){
			new CheckedException("收料单不存在");
		}

		// 3 校验料号
		SysPart oneByPartNo = sysPartService.getOneByPartNo(reelQrcodeContent.getPartNo());
		if (oneByPartNo == null){
			throw new CheckedException("料号不存在");
		}
		// 4 校验收料项次中的数据是否一致
		ITEM item = this.getItemByOrderIdAndPartId(id, oneByPartNo.getPartId());
		if (item == null){
			throw new CheckedException("料号与收料单不一致");
		}

		// 5 校验仓库
		WmsWarehouse wmsWarehouse = null;
		WmsLocation wmsLocation = null;
		Integer warehouseId = req.getWarehouseId();
		if (warehouseId != null){
			wmsWarehouse = wmsWarehouseService.getById(warehouseId);
			if (wmsWarehouse==null){
				throw new CheckedException("仓库不存在");
			}
			String locationNo = req.getLocationNo();
			if (StringUtils.isNotBlank(locationNo)){
				wmsLocation = wmsLocationService.getLocationByNo(wmsWarehouse.getWarehouseId(), locationNo);
				if (wmsLocation==null){
					throw new CheckedException("储位不存在");
				}
			}
		}

		SysVendor oneByVendorCode = null;
		// 原料需要校验供应商,成品不需要，因为成品只有一个料号信息，没有供应商信息
		if (reelQrcodeContent.getReelType() == 1){
			Integer venderId =  this.getVenderId(t);
			if (venderId != null){
				// 6 校验供应商
				oneByVendorCode = sysVendorService.getOneByVendorCode(reelQrcodeContent.getVendorCode());
				if (oneByVendorCode == null){
					throw new CheckedException("供应商不存在");
				}
				if (!oneByVendorCode.getVendorId().equals(venderId)){
					throw new CheckedException("供应商与收料单设定的不一致");
				}
			}

			// 7 校验Datecode 不需要
//			this.checkItemDatecode(item, reelQrcodeContent.getDatecode());
		}


		if (actionType == 2){
			// 退回操作，不再做其他校验
			return new ScanContext<>(t, item, oneByVendorCode, oneByPartNo, reelQrcodeContent, wmsWarehouse, wmsLocation, req);
		}

		// 8 校验项次状态
		this.checkItemStatus(item);

		// 9 校验数量
		this.checkQyt(item, reelQrcodeContent.getQty());

		ScanContext<T, ITEM> titemScanContext = new ScanContext<>(t, item, oneByVendorCode, oneByPartNo, reelQrcodeContent, wmsWarehouse, wmsLocation, req);
		this.checkSpecial(req, titemScanContext);
		return titemScanContext;

	}

	protected abstract void checkSpecial(AppDoScanReq req, ScanContext<T, ITEM> titemScanContext);

	protected abstract void checkQyt(ITEM item, Integer qty);

	protected abstract void checkItemStatus(ITEM item);

	protected abstract void checkItemDatecode(ITEM item, String datecode);

	protected abstract ITEM getItemByOrderIdAndPartId(Integer id, Integer partId);

	protected abstract Integer getVenderId(T t);

	protected abstract T getOrderById(Integer id);
}
