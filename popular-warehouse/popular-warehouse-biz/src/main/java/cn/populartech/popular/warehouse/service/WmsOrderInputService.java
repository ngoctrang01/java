package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.dto.WmsInputDetailScanReq;
import cn.populartech.popular.warehouse.entity.OrderRcStatusEntity;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsOrderInputEntity;

import java.util.List;
import java.util.Map;

public interface WmsOrderInputService extends IService<WmsOrderInputEntity> {


    void saveHtById(Integer warehouseId);

	List<Map<String,Object>> pullDownInfo();

	void handleInput(OrderRcStatusEntity orderRcStatusEntity, WmsInputDetailScanReq wmsInputDetailScanReq);

	void submit(Long inputId);
}