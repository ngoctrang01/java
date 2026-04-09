package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;
import cn.populartech.popular.mom.entity.OrderWorkInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderWorkInfoMapper extends PopularBaseMapper<OrderWorkInfoEntity> {
    IPage getOrderWorkInfoPage(Page page, @Param("bean") OrderWorkInfoEntity orderWorkInfo);

    List<Map> getMachineCodeById(@Param("machineId")long machineId);

    int getOrderNumber(@Param("paramMap")Map paramMap);

    List<OrderWorkInfoEntity> getLastOrderByMachineId(@Param("machineId")long machineId);

    List<OrderWorkDetailEntity> getorderDetailByWorkId(@Param("workId")long workId);

    List<Map> getShapeColeList(@Param("bean")OrderWorkDto orderWorkInfo);

    void deleteFromWorkDetail(@Param("workId")long workId);
}