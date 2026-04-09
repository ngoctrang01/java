package cn.populartech.popular.warehouse.controller.app;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.service.WmsHardwareService;
import cn.populartech.popular.warehouse.service.WmsOrderInputService;
import cn.populartech.popular.warehouse.service.WmsOrderInputTmpService;
import cn.populartech.popular.warehouse.service.impl.WmsStockServiceImpl;
import cn.populartech.popular.warehouse.service.impl.WmsWarehouseServiceImpl;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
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
@RequestMapping("/app/wmsRemote" )
@Tag(description = "app仓库管理" , name = "app仓库管理" )
public class AppWmsController {
	private static Logger logger = LoggerFactory.getLogger(AppWmsController.class);

	@Autowired
	WmsStockServiceImpl wmsStockService;
	@Autowired
	WmsOrderInputTmpService wmsOrderInputTmpService;
	@Autowired
	WmsHardwareService hardwareService;

	@Autowired
	WmsWarehouseServiceImpl warehouseService;

	//@Inner(value = false)
	@PostMapping("/saveMaterialInfo")
	public R saveMaterialInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveMaterialInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.saveMaterialInfo(jsonParam));
	}

	@PostMapping("/delStockTmpInfo")
	public R delStockTmpInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delStockTmpInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.delStockTmpInfo(jsonParam));
	}

	@PostMapping("/selectStockTmpList")
	public R selectStockTmpList(@RequestBody JSONObject jsonParam) {
		logger.info("selectStockTmpList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(wmsStockService.selectStockTmpList(jsonParam));
		} catch (Exception e) {
			logger.error("selectStockTmpList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/selectStockHisList")
	public R selectStockHisList(@RequestBody JSONObject jsonParam) {
		logger.info("selectStockHisList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(wmsStockService.selectStockHisList(jsonParam));
		} catch (Exception e) {
			logger.error("selectStockHisList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/saveToStockInfo")
	public R saveToStockInfo(@RequestBody JSONObject jsonParam) {
		logger.info("saveToStockInfo>>>>>>>"+jsonParam.toJSONString());
		try{
			wmsStockService.saveToStockInfo(jsonParam);
			return R.ok();
		} catch (Exception e) {
			logger.error("saveToStockInfo>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getInputStockList")
	public R getInputStockList(@RequestBody JSONObject jsonParam) {
		logger.info("getInputStockList>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getInputStockList(jsonParam));
	}

	@PostMapping("/submitStockInfo")
	public R submitStockInfo(@RequestBody JSONObject jsonParam) {
		logger.info("submitStockInfo>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.submitStockInfo(jsonParam);
		return R.ok();
	}

	@PostMapping("/checkAllocateOrder")
	public R checkAllocateOrder(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("checkAllocateOrder>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok( wmsStockService.checkAllocateOrder(jsonParam));
		} catch (Exception e) {
			logger.error("checkAllocateOrder>>>>>>>error:"+e.getMessage());
			return R.failed(e.getMessage());
		}
	}

	@PostMapping("/saveAllocateInfo")
	public R saveAllocateInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveAllocateInfo>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.saveAllocateInfo(jsonParam);
		return R.ok();
	}

	@PostMapping("/getOldLocation")
	public R getAllocateSaveInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getOldLocation>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getOldLocation(jsonParam));
	}

	@PostMapping("/getAllocateHisInfo")
	public R getAllocateHisInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getAllocateHisInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getAllocateHisInfo(jsonParam));
	}

	@PostMapping("/getWmsOrderList")
	public R getWmsOrderList() {
		return R.ok(wmsStockService.getWmsOrderList("0403"));
	}

	@PostMapping("/getLocation")
	public R getLocation(@RequestBody JSONObject jsonParam) throws Exception   {
		logger.info("getLocation>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.getLocation(jsonParam));
	}

	@PostMapping("/selectStockMap")
	public R selectStockMap(@RequestBody JSONObject jsonParam) {
		logger.info("selectStockMap>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.selectStockMap(jsonParam));
	}

	@PostMapping("/getWmsOrderDetailList")
	public R getWmsOrderDetailList(@RequestBody JSONObject jsonParam) {
		logger.info("getWmsOrderDetailList>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.getWmsOrderDetailList(jsonParam));
	}

	@PostMapping("/saveWmsOrderDetail")
	public R saveWmsOrderDetail(@RequestBody JSONObject jsonParam) {
		logger.info("saveWmsOrderDetail>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(wmsStockService.saveWmsOrderDetail(jsonParam));
		} catch (Exception e){
			return R.failed(e.getMessage());
		}

	}

	@PostMapping("/submitWmsOrderDetail")
	public R submitWmsOrderDetail(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("submitWmsOrderDetail>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.submitWmsOrderDetail(jsonParam);
		return R.ok();
	}

	@PostMapping("/delWmsOrderDetail")
	public R delWmsOrderDetail(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delWmsOrderDetail>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.delWmsOrderDetail(jsonParam);
		return R.ok();
	}

	@PostMapping("/getOrderDetailHis")
	public R getWmsOrderDetailHisList(@RequestBody JSONObject jsonParam) {
		logger.info("getSaveOrderDetailHis>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getOrderDetailHis(jsonParam, "0403"));
	}

	@PostMapping("/getPdWmsOrderList")
	public R getPdWmsOrderList() {
		return R.ok(wmsStockService.getWmsOrderList("0701"));
	}

	@PostMapping("/getOrderWarehouseList")
	public R getOrderWarehouseList(@RequestBody JSONObject jsonParam) {
		logger.info("getOrderWarehouseList>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.getOrderWarehouseList(jsonParam));
	}

	@PostMapping("/getPdDetailHis")
	public R getPdDetailHis(@RequestBody JSONObject jsonParam) {
		logger.info("getPdDetailHis>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getOrderDetailHis(jsonParam, "0701"));
	}

	@PostMapping("/savePdInfo")
	public R savePdInfo(@RequestBody JSONObject jsonParam) {
		logger.info("savePdInfo>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.savePdInfo(jsonParam);
		return R.ok();
	}

	@PostMapping("/saveOutOrderInfo")
	public R saveOutOrderInfo(@RequestBody JSONObject jsonParam) {
		logger.info("saveOutOrderInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( wmsStockService.saveOutOrderInfo(jsonParam));
	}

	@PostMapping("/deleteOutOrderInfo")
	public R deleteOutOrderInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("deleteOutOrderInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.deleteOutOrderInfo(jsonParam));
	}

	@PostMapping("/getOutOrderList")
	public R getOutOrderList(@RequestBody JSONObject jsonParam) {
		logger.info("getOutOrderList>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getOutOrderList(jsonParam));
	}

	@PostMapping("/submitOutOrderInfo")
	public R submitOutOrderInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("submitOutOrderInfo>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.submitOutOrderInfo(jsonParam);
		return R.ok();
	}

	@PostMapping("/getCustomerList")
	public R getCustomerList() {
		//logger.info("getCustomerList>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getCustomerList());
	}

	@PostMapping("/getPartByCustId")
	public R getPartByCustId(@RequestBody JSONObject jsonParam) {
		logger.info("getPartByCustId>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getPartByCustId(jsonParam));
	}

	@PostMapping("/getCheckProduct")
	public R getCheckProduct(@RequestBody JSONObject jsonParam) {
		logger.info("getCheckProduct>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getCheckProduct(jsonParam));
	}

	@PostMapping("/getHisOutOrderList")
	public R getHisOutOrderList(@RequestBody JSONObject jsonParam) {
		logger.info("getHisOutOrderList>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getHisOutOrderList(jsonParam));
	}



	@PostMapping("/saveWmsHardwareInfo")
	public R saveWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( hardwareService.saveWmsHardwareInfo(jsonParam, 1));
	}

	@PostMapping("/delWmsHardwareInfo")
	public R delWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		hardwareService.delWmsHardwareInfo(jsonParam, 1);
		return R.ok();
	}

	@PostMapping("/getWmsHardwareList")
	public R getWmsHardwareList(@RequestBody JSONObject jsonParam) {
		logger.info("getWmsHardwareList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareInfo(jsonParam, 1));
		} catch (Exception e) {
			logger.error("getWmsHardwareList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getWmsHardwareHisList")
	public R getWmsHardwareHisList(@RequestBody JSONObject jsonParam) {
		logger.info("getWmsHardwareHisList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareHisList(jsonParam, 2));
		} catch (Exception e) {
			logger.error("getWmsHardwareHisList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/submitWmsHardwareInfo")
	public R submitWmsHardwareInfo(@RequestBody JSONObject jsonParam) {
		logger.info("submitWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		try{
			hardwareService.submitWmsHardwareInfo(jsonParam, 2);
			return R.ok();
		} catch (Exception e) {
			logger.error("submitWmsHardwareInfo>>>>>>>error:"+e.getMessage());
			return R.failed(e.getMessage());
		}
	}


	@PostMapping("/getOperateList")
	public R getOperateList(@RequestBody JSONObject jsonParam) {
		logger.info("getOperateList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getOperateList(jsonParam));
		} catch (Exception e) {
			logger.error("getOutWmsHardwareList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/saveOutWmsHardwareInfo")
	public R saveOutWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveOutWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( hardwareService.saveWmsHardwareInfo(jsonParam, 3));
	}

	@PostMapping("/delOutWmsHardwareInfo")
	public R delOutWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delOutWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		hardwareService.delWmsHardwareInfo(jsonParam, 3);
		return R.ok();
	}

	@PostMapping("/getOutWmsHardwareList")
	public R getOutWmsHardwareList(@RequestBody JSONObject jsonParam) {
		logger.info("getOutWmsHardwareList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareInfo(jsonParam, 3));
		} catch (Exception e) {
			logger.error("getOutWmsHardwareList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getOutWmsHardwareHisList")
	public R getOutWmsHardwareHisList(@RequestBody JSONObject jsonParam) {
		logger.info("getOutWmsHardwareHisList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareHisList(jsonParam, 4));
		} catch (Exception e) {
			logger.error("getWmsHardwareHisList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/submitOutWmsHardwareInfo")
	public R submitOutWmsHardwareInfo(@RequestBody JSONObject jsonParam) {
		logger.info("submitOutWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		try{
			hardwareService.submitWmsHardwareInfo(jsonParam, 4);
			return R.ok();
		} catch (Exception e) {
			logger.error("submitOutWmsHardwareInfo>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}


	@PostMapping("/saveReturnWmsHardwareInfo")
	public R saveReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveReturnWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( hardwareService.saveWmsHardwareInfo(jsonParam, 5));
	}

	@PostMapping("/delReturnWmsHardwareInfo")
	public R delReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delReturnWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		hardwareService.delWmsHardwareInfo(jsonParam, 5);
		return R.ok();
	}

	@PostMapping("/getReturnWmsHardwareList")
	public R getReturnWmsHardwareList(@RequestBody JSONObject jsonParam) {
		logger.info("getReturnWmsHardwareList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareInfo(jsonParam, 5));
		} catch (Exception e) {
			logger.error("getReturnWmsHardwareList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getReturnWmsHardwareHisList")
	public R getReturnWmsHardwareHisList(@RequestBody JSONObject jsonParam) {
		logger.info("getReturnWmsHardwareHisList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareHisList(jsonParam, 4));
		} catch (Exception e) {
			logger.error("getReturnWmsHardwareHisList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/submitReturnWmsHardwareInfo")
	public R submitReturnWmsHardwareInfo(@RequestBody JSONObject jsonParam) {
		logger.info("submitOutWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		try{
			hardwareService.submitWmsHardwareInfo(jsonParam, 6);
			return R.ok();
		} catch (Exception e) {
			logger.error("submitReturnWmsHardwareInfo>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}


	@PostMapping("/saveExitWmsHardwareInfo")
	public R saveExitWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveExitWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok( hardwareService.saveWmsHardwareInfo(jsonParam, 7));
	}

	@PostMapping("/delExitWmsHardwareInfo")
	public R delExitWmsHardwareInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delExitWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		hardwareService.delWmsHardwareInfo(jsonParam, 7);
		return R.ok();
	}

	@PostMapping("/getExitWmsHardwareList")
	public R getExitWmsHardwareList(@RequestBody JSONObject jsonParam) {
		logger.info("getExitWmsHardwareList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareInfo(jsonParam, 7));
		} catch (Exception e) {
			logger.error("getExitWmsHardwareList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getExitWmsHardwareHisList")
	public R getExitWmsHardwareHisList(@RequestBody JSONObject jsonParam) {
		logger.info("getExitWmsHardwareHisList>>>>>>>"+jsonParam.toJSONString());
		try{
			return R.ok(hardwareService.getWmsHardwareHisList(jsonParam, 8));
		} catch (Exception e) {
			logger.error("getExitWmsHardwareHisList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/submitExitWmsHardwareInfo")
	public R submitExitWmsHardwareInfo(@RequestBody JSONObject jsonParam) {
		logger.info("submitExitWmsHardwareInfo>>>>>>>"+jsonParam.toJSONString());
		try{
			hardwareService.submitWmsHardwareInfo(jsonParam, 8);
			return R.ok();
		} catch (Exception e) {
			logger.error("submitExitWmsHardwareInfo>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getWareHouseList")
	public R getWareHouseList(@RequestBody JSONObject jsonParam) {
		logger.info("getWareHouseList>>>>>>>"+jsonParam.toJSONString());
		try{
			WmsWarehouse where = new WmsWarehouse();
			where.setEnabled("Y");
			if (null != jsonParam && null != jsonParam.get("type")){
				where.setTypeId(jsonParam.getLong("type"));
			}
			QueryWrapper<WmsWarehouse> wrapper = Wrappers.query(where);
			return R.ok(warehouseService.list(wrapper));
		} catch (Exception e) {
			logger.error("getWareHouseList>>>>>>>error:"+e.getMessage());
			return R.failed();
		}
	}

	@PostMapping("/getStockInfo")
	public R getStockInfo(@RequestBody JSONObject jsonParam) throws Exception {
		return R.ok(wmsStockService.getStockInfo(jsonParam));
	}

	@PostMapping("/getPartByDesc")
	public R getPartByDesc(@RequestBody JSONObject jsonParam) throws Exception {
		return R.ok(wmsStockService.getPartByDesc(jsonParam));
	}

	@PostMapping("/getStockListByPartId")
	public R getStockListByPartId(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getStockListByPartId>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getStockListByPartId(jsonParam));
	}

	@PostMapping("/updateStockInfo")
	public R updateStockInfo(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("updateStockInfo>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.updateStockInfo(jsonParam));
	}

	@PostMapping("/saveReCheck")
	public R saveReCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("saveReCheck>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.saveReCheck(jsonParam);
		return R.ok();
	}

	@PostMapping("/submitReCheck")
	public R submitReCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("submitReCheck>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.submitReCheck(jsonParam);
		return R.ok();
	}


	@PostMapping("/delReCheck")
	public R delReCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delReCheck>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.delReCheck(jsonParam);
		return R.ok();
	}

	@PostMapping("/getReCheck")
	public R getReCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getReCheck>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getReCheck(jsonParam));
	}

	@PostMapping("/getReCheckOrSpotCheck")
	public R getReCheckOrSpotCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("getReCheckOrSpotCheck>>>>>>>"+jsonParam.toJSONString());
		return R.ok(wmsStockService.getReCheckOrSpotCheck(jsonParam));
	}

	@PostMapping("/saveSpotCheck")
	public R saveSpotCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.error("saveSpotCheck>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.saveSpotCheck(jsonParam);
		return R.ok();
	}

	@PostMapping("/delSpotCheck")
	public R delSpotCheck(@RequestBody JSONObject jsonParam) throws Exception {
		logger.info("delSpotCheck>>>>>>>"+jsonParam.toJSONString());
		wmsStockService.delSpotCheck(jsonParam);
		return R.ok();
	}
}
