package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.OrderBaseDto;

import cn.populartech.popular.mom.dto.OrderWorkDto;

import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;

import cn.populartech.popular.mom.entity.OrderBaseHtEntity;
import cn.populartech.popular.mom.entity.OrderBaseInfoEntity;
import cn.populartech.popular.mom.entity.OrderDetailHtEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderBaseInfoMapper extends PopularBaseMapper<OrderBaseInfoEntity> {
    IPage<Map> getOrderBaseListPage(Page page, @Param("bean") OrderBaseDto orderBaseInfo);


    void updateOrderDetailWorkQty(@Param("detailId") long detailId,@Param("updateQty") int updateQty);

    void  deleteWorkLog(@Param("bean") OrderWorkDto orderWorkDetail );

    void insertWorkLog(@Param("insertList") List<Map> paramMap);

    int getWorkNumByDetailId(@Param("detailId") long detailId,@Param("status") String status);

    List<Map> getOrderWorkLog(@Param("workId")long workId);

    void updateOrderRelation(@Param("workId")long workId);

    List<OrderBaseDetailEntity> getOrderBaseNotYet();

    void batchInsertOrderBaseInfo(@Param("orderBaseInfoList") List<OrderBaseInfoEntity> orderBaseInfoList);

    void batchInsertOrderBaseHt(@Param("orderBaseInfoList") List<OrderBaseHtEntity> orderBaseInfoList);

    void batchInserOrderBaseDetail(@Param("detailList" )List<OrderBaseDetailEntity> orderDetailList);

    void batchInsertOrderDetailHt(@Param("detailList" )List<OrderDetailHtEntity> orderDetailList);

    void updateDetailOrderId();

    int getWorkNumByDetailIdAndWorkId(@Param("bean") Map map);

    IPage<Map> getOrderBaseInfoPage(Page page,@Param("bean") OrderBaseInfoEntity orderBaseInfo);

}