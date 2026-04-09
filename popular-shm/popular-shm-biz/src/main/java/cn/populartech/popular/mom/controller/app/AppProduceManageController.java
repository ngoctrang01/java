package cn.populartech.popular.mom.controller.app;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.service.WmsMaterialRecordService;
import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/app/produceManage" )
@Tag(description = "app生产管理" , name = "app生产管理" )
public class AppProduceManageController {

	private static Logger logger = LoggerFactory.getLogger(AppProduceManageController.class);

	@Autowired
	WmsMaterialRecordService recordService;

	/**
	 *获取生产投料流程列表
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getProcessList")
	public R getProcessList() throws Exception {
		//logger.info("getProcessList>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.getMaterialProcessList());
	}

	/**
	 *根据设备编码获取原材料列表
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getMaterialByCode")
	public R getMaterialByCode(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getMaterialByCode>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.getMaterialByCode(jsonParam));
	}

	/**
	 *生产投料保存
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/saveMaterialInfo")
	public R saveMaterialInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveMaterialInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(recordService.saveMaterialInfo(jsonParam));
	}

	/**
	 *生产投料提交
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/submitMaterialInfo")
	public R submitMaterialInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("submitMaterialInfo>>>>>>>"+jsonParam.toJSONString());
		recordService.submitMaterialInfo(jsonParam);
		return R.ok();
	}

	/**
	 *删除投料保存记录
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/delMaterialInfo")
	public R delMaterialInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delMaterialInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(recordService.delMaterialInfo(jsonParam));
	}

	/**
	 *生产投料历史
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getMaterialInfoHis")
	public R getMaterialInfoHis(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getMaterialInfoHis>>>>>>>"+jsonParam.toJSONString());
		return R.ok(recordService.getMaterialRecordHis(jsonParam));
	}

	/**
	 *获取包装入库流程列表
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getPackageProcessList")
	public R getPackageProcessList() throws Exception {
		//logger.info("getProcessList>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.getPackageProcessList());
	}

	/**
	 *根据二维码获取数量
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getWmsStockInfo")
	public R getWmsStockInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getWmsStockInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.getWmsStockInfo(jsonParam));
	}

	/**
	 *标签拆分
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/splitWmsStockInfo")
	public R splitWmsStockInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("splitWmsStockInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.splitWmsStockInfo(jsonParam));
	}

	/**
	 *标签合并
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/mergeWmsStockInfo")
	public R mergeWmsStockInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("mergeWmsStockInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.mergeWmsStockInfo(jsonParam));
	}

	/**
	 *生成批次
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getLotNo")
	public R getLotNo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getLotNo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( recordService.getLotNo(jsonParam));
	}
}
