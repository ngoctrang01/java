package cn.populartech.popular.warehouse.service.app.scan.checker;

import cn.populartech.popular.warehouse.dto.ReelQrcodeContent;
import cn.populartech.popular.warehouse.dto.app.AppDoScanReq;
import cn.populartech.popular.warehouse.entity.*;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/17 11:51 AM
 * @Modified By
 */
@Data
public class ScanContext<T,ITEM>{
	private T order;
	private ITEM item;

	private SysVendor sysVendor;

	private SysPart sysPart;

	private ReelQrcodeContent reelQrcodeContent;

	private WmsWarehouse wmsWarehouse;

	private WmsLocation wmsLocation;

	private AppDoScanReq req;

	public ScanContext(T order, ITEM item, SysVendor sysVendor, SysPart sysPart, ReelQrcodeContent reelQrcodeContent, WmsWarehouse wmsWarehouse, WmsLocation wmsLocation, AppDoScanReq req) {
		this.order = order;
		this.item = item;
		this.sysVendor = sysVendor;
		this.sysPart = sysPart;
		this.reelQrcodeContent = reelQrcodeContent;
		this.wmsWarehouse = wmsWarehouse;
		this.wmsLocation = wmsLocation;
		this.req = req;
	}
}
