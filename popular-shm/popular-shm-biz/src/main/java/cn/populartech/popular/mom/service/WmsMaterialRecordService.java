package cn.populartech.popular.mom.service;


import cn.populartech.popular.mom.entity.WmsMaterialRecordEntity;
import cn.populartech.popular.mom.entity.WmsStockEntity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WmsMaterialRecordService extends IService<WmsMaterialRecordEntity> {

	List<Map> getMaterialProcessList();

	List<Map> getMaterialByCode(JSONObject jsonObject) throws Exception;

	int saveMaterialInfo(JSONObject jsonObject) throws Exception;

	int delMaterialInfo(JSONObject jsonObject) throws Exception;

	void submitMaterialInfo(JSONObject jsonObject) throws Exception;

	List<Map> getMaterialRecordHis(JSONObject jsonObject);

	List<Map> getPackageProcessList();

	List<Map> savePackageInfo(JSONObject object) throws Exception;

	WmsStockEntity getWmsStockInfo(JSONObject object);

	JSONArray splitWmsStockInfo(JSONObject jsonObject) throws Exception;

	WmsStockEntity mergeWmsStockInfo(JSONObject jsonObject) throws Exception;

	JSONObject getRecordList(String lotNo);

	String getLotNo(JSONObject jsonObject) throws Exception;
}