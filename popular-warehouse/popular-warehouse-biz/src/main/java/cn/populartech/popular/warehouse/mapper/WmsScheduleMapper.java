package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsScheduleEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsScheduleMapper extends PopularBaseMapper<WmsScheduleEntity> {

	void updateScheduleProduce(@Param("paramMap") WmsScheduleEntity entity);

	void updateScheduleStopProduce(@Param("paramMap") WmsScheduleEntity entity);

	void insertScheduleHis(@Param("paramMap") WmsScheduleEntity entity);

	List<Map> getAllWmsSchedule(@Param("paramMap") Map paramMap);

	int getWmsScheduleCount(@Param("paramMap") Map paramMap);
}