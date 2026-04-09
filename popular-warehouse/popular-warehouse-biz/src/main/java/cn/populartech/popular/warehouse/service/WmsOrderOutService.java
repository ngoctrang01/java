package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsOrderOut;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WmsOrderOutService extends IService<WmsOrderOut> {


    void saveHtById(Integer warehouseId);

	List<Map<String, Object>> pullDownInfo();

    void submit();
}