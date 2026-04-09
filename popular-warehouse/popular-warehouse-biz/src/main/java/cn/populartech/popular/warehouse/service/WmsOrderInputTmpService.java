package cn.populartech.popular.warehouse.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsOrderInputTmpEntity;

import java.util.List;
import java.util.Map;

public interface WmsOrderInputTmpService extends IService<WmsOrderInputTmpEntity> {

	List<Map> saveMaterialInfo(JSONObject jsonParam);

}