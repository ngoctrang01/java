package cn.populartech.popular.warehouse.service;


import cn.populartech.popular.warehouse.entity.WmsWarehouseType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WmsWarehouseTypeService extends IService<WmsWarehouseType> {

	boolean saveInfo(WmsWarehouseType wmsWarehouseType);

	boolean removeWarehouseTypeById(Integer typeId);

	List<Map> getWmsType();

	List<Map> getWarHouseNameByTypeId(Integer typeId);

	boolean fixTypeCodeOnly(Integer tenantId, String typeCode);

	boolean updateWmsWarehouseType(WmsWarehouseType wmsWarehouseType);
}
