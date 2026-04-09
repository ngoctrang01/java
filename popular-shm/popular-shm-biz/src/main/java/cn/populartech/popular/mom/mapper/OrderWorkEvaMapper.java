package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.OrderWorkEvaEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderWorkEvaMapper extends PopularBaseMapper<OrderWorkEvaEntity> {

    long getLastProcessByRouteId(@Param("routeId") long routeId);

    long getPreviousProcessByRouteId(@Param("routeId") long routeId, @Param("processId") long processId);

    List<Map> getBomByShapeId(@Param("shapgeId") long shapgeId);

    List<Map> getShapeIdByPartId(@Param("partId")long partId );

    IPage<Map> getOrderWorkEvaPage(Page page, @Param("bean")OrderWorkEvaEntity orderWorkEva);

    void updateOrderEvaStatus( @Param("noList") List<String> noList);

}