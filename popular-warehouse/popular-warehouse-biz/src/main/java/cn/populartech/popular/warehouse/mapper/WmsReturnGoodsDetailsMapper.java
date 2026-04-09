package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsReturnGoodsDetailsMapper extends PopularBaseMapper<WmsReturnGoodsDetailsEntity> {

	List<Map> getAllReturnGoodsDetails(@Param("paramMap") Map paramMap);

	int getReturnGoodsDetailsCount(@Param("paramMap") Map paramMap);

}