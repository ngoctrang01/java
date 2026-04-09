package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.OrderWorkDefferentEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderWorkDefferentMapper extends PopularBaseMapper<OrderWorkDefferentEntity> {
    List<Map> getOrderColorDerrerent(@Param("bean") OrderWorkDefferentEntity orderWorkDefferent);

    List<Map> getOrderModelDerrerent(@Param("bean") OrderWorkDefferentEntity orderWorkDefferent);
}