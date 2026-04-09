package cn.populartech.popular.warehouse.controller.huaqi;



import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.service.impl.HuaQiRemoteServiceImpl;
import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequiredArgsConstructor
@RequestMapping("/app/huaqiRemote" )
@Tag(description = "华旗仓库管理" , name = "华旗仓库管理" )
public class HuaQiRemoteController {
	private static Logger logger = LoggerFactory.getLogger(HuaQiRemoteController.class);

	@Autowired
	private HuaQiRemoteServiceImpl remoteService;

	@PostMapping("/getPartInfoByCode")
	public R getPartInfoByCode(@RequestBody JSONObject jsonParam){
		logger.info("getPartInfoByCode"+jsonParam.toString());
		return remoteService.getPartInfoByCode(jsonParam);
	}

	@PostMapping("/submitEntryWarehouser")
	public R submitEntryWarehouser(@RequestBody JSONObject jsonParam){
		logger.info("submitEntryWarehouser"+jsonParam.toString());
		return remoteService.submitEntryWarehouser(jsonParam);
	}
	
	@PostMapping("/getDocumentList")
	public R getDocumentList(@RequestBody JSONObject jsonParam){
		logger.info("getDocumentList"+jsonParam.toString());
		return remoteService.getDocumentList(jsonParam);
	}

	@PostMapping("/getDocumentDetailList")
	public R getDocumentDetailList(@RequestBody JSONObject jsonParam){
		logger.info("getDocumentDetailList"+jsonParam.toString());
		return remoteService.getDocumentDetailList(jsonParam);
	}

	@PostMapping("/getOutDetailList")
	public R getOutDetailList(@RequestBody JSONObject jsonParam){
		logger.info("getOutDetailList"+jsonParam.toString());
		return remoteService.getOutDetailList(jsonParam);
	}

	@PostMapping("/submitStockHtIn")
	public R submitStockHtIn(@RequestBody JSONObject jsonParam){
		logger.info("submitStockHtIn"+jsonParam.toString());
		return remoteService.submitStockHtIn(jsonParam);
	}

	@PostMapping("/submitStockIn")
	public R submitStockIn(@RequestBody JSONObject jsonParam){
		logger.info("submitStockIn"+jsonParam.toString());
		return remoteService.submitStockIn(jsonParam);
	}

	@PostMapping("/deleStockHtIn")
	public R deleStockHtIn(@RequestBody JSONObject jsonParam){
		logger.info("deleStockHtIn"+jsonParam.toString());
		return remoteService.deleStockHtIn(jsonParam);
	}

	@PostMapping("/deleStockOut")
	public R deleStockOut(@RequestBody JSONObject jsonParam){
		logger.info("deleStockOut"+jsonParam.toString());
		return remoteService.deleStockOut(jsonParam);
	}

	@PostMapping("/submitStockOut")
	public R submitStockOut(@RequestBody JSONObject jsonParam){
		logger.info("submitStockOut"+jsonParam.toString());
		return remoteService.submitStockOut(jsonParam);
	}

	@PostMapping("/submitOutStockLast")
	public R submitOutStockLast(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("submitOutStockLast"+jsonParam.toString());
		return remoteService.submitOutStockLast(jsonParam);
	}

	@PostMapping("/accessoryIn")
	public R accessoryIn(@RequestBody JSONObject jsonParam){
		logger.info("accessoryIn"+jsonParam.toString());
		return remoteService.accessoryIn(jsonParam);
	}

	@PostMapping("/getAccessoryDetail")
	public R getAccessoryDetail(@RequestBody JSONObject jsonParam){
		logger.info("getAccessoryDetail"+jsonParam.toString());
		return remoteService.getAccessoryDetail(jsonParam);
	}

	@PostMapping("/deleteAccessoryHt")
	public R deleteAccessoryHt(@RequestBody JSONObject jsonParam){
		logger.info("deleteAccessoryHt"+jsonParam.toString());
		return remoteService.deleteAccessoryHt(jsonParam);
	}

	@PostMapping("/submitAccessoryDetail")
	public R submitAccessoryDetail(@RequestBody JSONObject jsonParam){
		logger.info("submitAccessoryDetail"+jsonParam.toString());
		return remoteService.submitAccessoryDetail(jsonParam);
	}

	@PostMapping("/afterSalesToStockHt")
	public R afterSalesToStockHt(@RequestBody JSONObject jsonParam){
		logger.info("afterSalesToStockHt"+jsonParam.toString());
		return remoteService.afterSalesToStockHt(jsonParam);
	}

	@PostMapping("/getSalesStockHtList")
	public R getSalesStockHtList(@RequestBody JSONObject jsonParam){
		logger.info("getSalesStockHtList"+jsonParam.toString());
		return remoteService.getSalesStockHtList(jsonParam);
	}

	@PostMapping("/subminSalesStockHtTo")
	public R subminSalesStockHtTo(@RequestBody JSONObject jsonParam){
		logger.info("subminSalesStockHtTo"+jsonParam.toString());
		return remoteService.subminSalesStockHtTo(jsonParam);
	}

	@PostMapping("/getAfterSalesStock")
	public R getAfterSalesStock(@RequestBody JSONObject jsonParam){
		logger.info("getAfterSalesStock"+jsonParam.toString());
		return remoteService.getAfterSalesStock(jsonParam);
	}

	@PostMapping("/submitAfterSalesStock")
	public R submitAfterSalesStock(@RequestBody JSONObject jsonParam){
		logger.info("submitAfterSalesStock"+jsonParam.toString());
		return remoteService.submitAfterSalesStock(jsonParam);
	}

	@PostMapping("/clonePallet")
	public R clonePallet(@RequestBody JSONObject jsonParam){
		logger.info("clonePallet"+jsonParam.toString());
		return remoteService.clonePallet(jsonParam);
	}

	@PostMapping("/getTransferInfo")
	public R getTransferInfo(@RequestBody JSONObject jsonParam){
		logger.info("getTransferInfo"+jsonParam.toString());
		return remoteService.getTransferInfo(jsonParam);
	}

	@PostMapping("/confirmTransfer")
	public R confirmTransfer(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("confirmTransfer"+jsonParam.toString());
		return remoteService.confirmTransfer(jsonParam);
	}

	@PostMapping("/deleteTransfer")
	public R deleteTransfer(@RequestBody JSONObject jsonParam){
		logger.info("deleteTransfer"+jsonParam.toString());
		return remoteService.deleteTransfer(jsonParam);
	}

	@PostMapping("/submitTransfer")
	public R submitTransfer(@RequestBody JSONObject jsonParam){
		logger.info("submitTransfer"+jsonParam.toString());
		return remoteService.submitTransfer(jsonParam);
	}

	@PostMapping("/getOtherOutInfo")
	public R getOtherOutInfo(@RequestBody JSONObject jsonParam){
		logger.info("getOtherOutInfo"+jsonParam.toString());
		return remoteService.getOtherOutInfo(jsonParam);
	}

	@PostMapping("/confirmOtherOut")
	public R confirmOtherOut(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("confirmOtherOut"+jsonParam.toString());
		return remoteService.confirmOtherOut(jsonParam);
	}

	@PostMapping("/deleteOtherOut")
	public R deleteOtherOut(@RequestBody JSONObject jsonParam){
		logger.info("deleteOtherOut"+jsonParam.toString());
		return remoteService.deleteOtherOut(jsonParam);
	}

	@PostMapping("/submitOtherOut")
	public R submitOtherOut(@RequestBody JSONObject jsonParam){
		logger.info("submitOtherOut"+jsonParam.toString());
		return remoteService.submitOtherOut(jsonParam);
	}

	@PostMapping("/submitReplaceCode")
	public R submitReplaceCode(@RequestBody JSONObject jsonParam){
		logger.info("submitReplaceCode"+jsonParam.toString());
		return remoteService.submitReplaceCode(jsonParam);
	}

	@PostMapping("/queryPartNumber")
	public R queryPartNumber(@RequestBody JSONObject jsonParam){
		logger.info("queryPartNumber"+jsonParam.toString());
		return remoteService.queryPartNumber(jsonParam);
	}

}
