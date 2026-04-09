package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsOrderInputEntity;
import cn.populartech.popular.warehouse.entity.WmsOrderOut;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsOrderOutMapper extends PopularBaseMapper<WmsOrderOut> {

	List<Map<String, Object>> selectAll();

	long getOnthatDayCount();
}