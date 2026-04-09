package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsWarehouseType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsWarehouseTypeMapper extends PopularBaseMapper<WmsWarehouseType> {

	List fixTypeCodeOnly(@Param("tenantId") Integer tenantId, @Param("typeCode") String typeCode);

	List<Map> getWmsType(@Param("tenantId") Integer tenantId);

	List<Map> getWarHouseNameByTypeId(@Param("tenantId") Integer tenantId, @Param("typeId") Integer typeId);
}
