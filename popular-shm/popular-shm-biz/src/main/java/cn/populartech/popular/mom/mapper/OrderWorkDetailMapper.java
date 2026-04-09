package cn.populartech.popular.mom.mapper;


import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderWorkDetailMapper extends PopularBaseMapper<OrderWorkDetailEntity> {
    List<Map> getWorkInfoByWorkId(@Param("workId")long workId);

    List<Map> getProductRecipe(@Param("paramMap")Map paramMap);

    List<Map> getWorkBaseRelation(@Param("insideNo")long insideNo,@Param("workId")long workId);

    List<Map> getWorkDetail(@Param("workId")long workId);
}