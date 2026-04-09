package cn.populartech.popular.warehouse.api.feign;




import cn.hutool.json.JSONObject;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.constant.ServiceNameConstants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@FeignClient(contextId = "remoteService", value = ServiceNameConstants.MOM_BIZ)
public interface RemoteService {

	@PostMapping("/app/wmsRemote/saveMaterialInfo")
	public R saveMaterialInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/saveToStockInfo")
	public R saveToStockInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delStockTmpInfo")
	public R delStockTmpInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/selectStockTmpList")
	public R selectStockTmpList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/selectStockHisList")
	public R selectStockHisList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/saveAllocateInfo")
	public R saveAllocateInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getAllocateHisInfo")
	public R getAllocateHisInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/checkAllocateOrder")
	public R checkAllocateOrder(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getWmsOrderList")
	public R getWmsOrderList();

	@PostMapping("/app/wmsRemote/getLocation")
	public R getLocation(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/selectStockMap")
	public R selectStockMap(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getWmsOrderDetailList")
	public R getWmsOrderDetailList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOrderWarehouseList")
	public R getOrderWarehouseList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/saveWmsOrderDetail")
	public R saveWmsOrderDetail(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitWmsOrderDetail")
	public R submitWmsOrderDetail(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delWmsOrderDetail")
	public R delWmsOrderDetail(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOrderDetailHis")
	public R getOrderDetailHis(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getPdWmsOrderList")
	public R getPdWmsOrderList();

	@PostMapping("/app/wmsRemote/savePdInfo")
	public R savePdInfo();

	@PostMapping("/app/wmsRemote/saveOutOrderInfo")
	public R saveOutOrderInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/deleteOutOrderInfo")
	public R deleteOutOrderInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOutOrderList")
	public R getOutOrderList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitOutOrderInfo")
	public R submitOutOrderInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getCustomerList")
	public R getCustomerList();

	@PostMapping("/app/wmsRemote/getPartByCustId")
	public R getPartByCustId(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getHisOutOrderList")
	public R getHisOutOrderList(@RequestBody JSONObject jsonParam);



	@PostMapping("/app/wmsRemote/saveWmsHardwareInfo")
	public R saveWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delWmsHardwareInfo")
	public R delWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getWmsHardwareList")
	public R getWmsHardwareList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getWmsHardwareHisList")
	public R getWmsHardwareHisList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitWmsHardwareInfo")
	public R submitWmsHardwareInfo(@RequestBody JSONObject jsonParam);


	@PostMapping("/app/wmsRemote/getOperateList")
	public R getOperateList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/saveOutWmsHardwareInfo")
	public R saveOutWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delOutWmsHardwareInfo")
	public R delOutWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOutWmsHardwareList")
	public R getOutWmsHardwareList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOutWmsHardwareHisList")
	public R getOutWmsHardwareHisList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitOutWmsHardwareInfo")
	public R submitOutWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/saveReturnWmsHardwareInfo")
	public R saveReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delReturnWmsHardwareInfo")
	public R delReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getReturnWmsHardwareList")
	public R getReturnWmsHardwareList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getReturnWmsHardwareHisList")
	public R getReturnWmsHardwareHisList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitReturnWmsHardwareInfo")
	public R submitReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam) ;


	@PostMapping("/app/wmsRemote/saveExitWmsHardwareInfo")
	public R saveExitWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/delExitWmsHardwareInfo")
	public R delExitWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getExitWmsHardwareList")
	public R getExitWmsHardwareList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getExitWmsHardwareHisList")
	public R getExitWmsHardwareHisList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitExitWmsHardwareInfo")
	public R submitExitWmsHardwareInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getWareHouseList")
	public R getWareHouseList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getOldLocation")
	public R getOldLocation(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/getInputStockList")
	public R getInputStockList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/wmsRemote/submitStockInfo")
	public R submitStockInfo(@RequestBody JSONObject jsonParam);

}
