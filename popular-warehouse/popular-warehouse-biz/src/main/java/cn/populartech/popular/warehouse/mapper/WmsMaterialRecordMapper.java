package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsMaterialRecordEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsMaterialRecordMapper extends PopularBaseMapper<WmsMaterialRecordEntity> {
	List getMaterialList(@Param("paramMap") Map paramMap);

	int  getMaterialPageCount(@Param("paramMap") Map paramMap);




}