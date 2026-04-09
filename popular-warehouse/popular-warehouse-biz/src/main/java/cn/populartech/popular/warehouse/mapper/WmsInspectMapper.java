package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsInspectMapper extends PopularBaseMapper<WmsInspectEntity> {

	int getUncheckedCount(@Param("tenantId") Integer tenantId);

	List<Map> getInspectItem(@Param("partId") String partId);

	List<Map> getAllWmsInspect(@Param("paramMap") Map paramMap);

	int getAllWmsInspectCount(@Param("paramMap") Map paramMap);

	int getInspectCount(@Param("tenantId") Integer tenantId);

	List<Map> getInputStockList(@Param("tenantId") Integer tenantId, @Param("type") String type);
}