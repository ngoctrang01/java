package cn.populartech.popular.mom.service;


import cn.populartech.popular.mom.entity.WmsWarehouseType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WmsWarehouseTypeService extends IService<WmsWarehouseType> {

	Map saveInfo(WmsWarehouseType wmsWarehouseType);

	Map removeWarehouseTypeById(Integer typeId);

	List<Map> getWmsType();

	List<Map> getWarHouseNameByTypeId(Integer typeId);

	boolean fixTypeCodeOnly(Integer tenantId, String typeCode);

	boolean updateWmsWarehouseType(WmsWarehouseType wmsWarehouseType);
}
