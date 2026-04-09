package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.mapper.WmsOrderInputMapper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsOrderInputTmpEntity;
import cn.populartech.popular.warehouse.mapper.WmsOrderInputTmpMapper;
import cn.populartech.popular.warehouse.service.WmsOrderInputTmpService;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 原材料入库表
 *
 * @author pig
 * @date 2023-10-05 17:24:31
 */
@Service
public class WmsOrderInputTmpServiceImpl extends ServiceImpl<WmsOrderInputTmpMapper, WmsOrderInputTmpEntity> implements WmsOrderInputTmpService {


	@Resource
	WmsOrderInputMapper inputMapper;

	/**
	 *
	 * @param jsonParam
	 * {
	 * 	"userName": "用户id",
	 * 	"data": [{
	 * 		"warehouseId": "仓库id",
	 * 		"locationId": "库位id",
	 * 		"partId": "料号Id",
	 * 		"batchNum": "批次",
	 * 		"inputNum": "入库数量",
	 * 		"notes": "备注"
	 *        }]
	 * }
	 * @return list<batchNum, inputId>
	 */
	@Override
	public List<Map> saveMaterialInfo(JSONObject jsonParam) {
		List<Map> list = new ArrayList<>();
		if (null != jsonParam && null != jsonParam.getJSONArray("data")
				&& jsonParam.getJSONArray("data").size() > 0){
			JSONArray array = jsonParam.getJSONArray("data");
			String userName = jsonParam.getString("userName");
			Map map = inputMapper.getUserByUserName(userName);

			for (int i = 0; i < array.size(); i++) {
				WmsOrderInputTmpEntity entity = new WmsOrderInputTmpEntity();
				entity.setCreateBy(map.get("user_id")+"");
				entity.setUpdateBy(map.get("user_id")+"");
				entity.setCreateTime(LocalDateTime.now());
				entity.setUpdateTime(LocalDateTime.now());
				entity.setWarehouseId(array.getJSONObject(i).getString("warehouseId"));
				entity.setLocationId(array.getJSONObject(i).getString("locationId"));
				entity.setPartId(array.getJSONObject(i).getString("partId"));
				entity.setBatchNum(array.getJSONObject(i).getString("batchNum"));
				entity.setInputNum(array.getJSONObject(i).getString("inputNum"));
				entity.setNotes(array.getJSONObject(i).getString("notes"));
				entity.setTenantId((Long) map.get("tenant_id"));
				entity.setEnabled(1);
				Map result = new HashMap();
				result.put(entity.getBatchNum(), baseMapper.insert(entity));
				list.add(result);
			}
		}
		return list;
	}
}