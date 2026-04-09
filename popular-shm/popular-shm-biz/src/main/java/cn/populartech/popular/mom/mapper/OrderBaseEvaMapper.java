package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.OrderBaseEvaEntity;
import cn.populartech.popular.mom.entity.OrderDetailEvaEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderBaseEvaMapper extends PopularBaseMapper<OrderBaseEvaEntity> {
        void batchInsertOrderEvaInfo(@Param("orderEvaInfoList") List<OrderBaseEvaEntity> orderBaseInfoList);

        void batchInserOrderDetailEva(@Param("detailList") List<OrderDetailEvaEntity> orderBaseInfoList);

        void updateDetailEvaOrderId();

        IPage<Map> getOrderBaseEvaPage(Page page, @Param("bean")OrderBaseEvaEntity orderBaseEva);
}