package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsInspectResultEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsInspectResultMapper extends PopularBaseMapper<WmsInspectResultEntity> {

	List<Map> getInspectItem(@Param("paramMap") Map paramMap);

	Integer getItemNull(@Param("paramMap") Map paramMap);

	List<Map> getWmsStockWIP27(@Param("paramMap") Map paramMap);

	int getWmsStockWIP27Count(@Param("paramMap") Map paramMap);

	List<Map> getWmsStockLockStatus(@Param("paramMap") Map paramMap);

	int getWmsStockLockStatusCount(@Param("paramMap") Map paramMap);
}