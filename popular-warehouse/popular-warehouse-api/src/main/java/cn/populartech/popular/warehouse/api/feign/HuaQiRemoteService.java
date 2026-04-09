package cn.populartech.popular.warehouse.api.feign;

import cn.hutool.json.JSONObject;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.constant.ServiceNameConstants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(contextId = "huaQiRemoteService", value = ServiceNameConstants.MOM_BIZ)
public interface HuaQiRemoteService {
	@PostMapping("/app/huaqiRemote/getPartInfoByCode")
	public R getPartInfoByCode(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitEntryWarehouser")
	public R submitEntryWarehouser(@RequestBody JSONObject jsonParam);


	@PostMapping("/app/huaqiRemote/getDocumentList")
	public R getDocumentList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getDocumentDetailList")
	public R getDocumentDetailList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getOutDetailList")
	public R getOutDetailList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitStockHtIn")
	public R submitStockHtIn(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitStockIn")
	public R submitStockIn(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/deleStockHtIn")
	public R deleStockHtIn(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/deleStockOut")
	public R deleStockOut(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitStockOut")
	public R submitStockOut(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitOutStockLast")
	public R submitOutStockLast(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/accessoryIn")
	public R accessoryIn(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getAccessoryDetail")
	public R getAccessoryDetail(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/deleteAccessoryHt")
	public R deleteAccessoryHt(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitAccessoryDetail")
	public R submitAccessoryDetail(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/afterSalesToStockHt")
	public R afterSalesToStockHt(@RequestBody JSONObject jsonParam);


	@PostMapping("/app/huaqiRemote/getSalesStockHtList")
	public R getSalesStockHtList(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/subminSalesStockHtTo")
	public R subminSalesStockHtTo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getAfterSalesStock")
	public R getAfterSalesStock(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitAfterSalesStock")
	public R submitAfterSalesStock(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/clonePallet")
	public R clonePallet(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getTransferInfo")
	public R getTransferInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/confirmTransfer")
	public R confirmTransfer(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/deleteTransfer")
	public R deleteTransfer(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitTransfer")
	public R submitTransfer(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/getOtherOutInfo")
	public R getOtherOutInfo(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/confirmOtherOut")
	public R confirmOtherOut(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/deleteOtherOut")
	public R deleteOtherOut(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitOtherOut")
	public R submitOtherOut(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/submitReplaceCode")
	public R submitReplaceCode(@RequestBody JSONObject jsonParam);

	@PostMapping("/app/huaqiRemote/queryPartNumber")
	public R queryPartNumber(@RequestBody JSONObject jsonParam);

}
