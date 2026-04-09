package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsReturnGoodsMapper extends PopularBaseMapper<WmsReturnGoodsEntity> {

	List<Map> getAllReturnGoods(@Param("paramMap") Map paramMap);

	int getReturnGoodsCount(@Param("paramMap") Map paramMap);

}