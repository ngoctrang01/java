package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.WmsInputDetailDto;
import cn.populartech.popular.mom.dto.WmsOrderInputDto;
import cn.populartech.popular.mom.entity.OrderRcStatusEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderRcStatusMapper extends PopularBaseMapper<OrderRcStatusEntity> {
    IPage getOrderRcStatusPage(Page page, @Param("bean") OrderRcStatusEntity orderRcStatus);

    void updateRcStatus(@Param("list")List list,@Param("status") String status);

    List<Map>  getWmsInputOrderByWorkOrder(@Param("workOder") String workOder);

    List<Map> getWmsInputDetailById(@Param("inputId") long inputId);

    long insertInputOrder(@Param("bean")WmsOrderInputDto wmsOrderInputDto);

    void insertOrderDetail(@Param("bean") WmsInputDetailDto wmsInputDetailDto);

    void updateOrderWorkInfoStatus(@Param("status") String status,@Param("workId") long workId);
}