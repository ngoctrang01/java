package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsHardwareEntity;
import cn.populartech.popular.warehouse.entity.WmsStockHtEntity;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsHardwareTmpEntity;

import java.util.List;
import java.util.Map;

public interface WmsHardwareService extends IService<WmsHardwareEntity> {

	List<Map> saveWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception;

	void delWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception;

	List<Map> getWmsHardwareInfo(JSONObject jsonObject, Integer status);

	void submitWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception;

	List<Map> getWmsHardwareHisList(JSONObject jsonObject, Integer status);

	void submitOutWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception;

	List<Map> getOperateList(JSONObject jsonObject);

}