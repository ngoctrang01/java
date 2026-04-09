package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsOutStockEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsOutStockMapper extends PopularBaseMapper<WmsOutStockEntity> {

	List<Map> selectByCustId(@Param("custId") String custId);

	List<Map> selectOutHisList();
}