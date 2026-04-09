package cn.populartech.popular.mom.mapper;


import cn.populartech.popular.mom.dto.ReportQueryDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SHMReportMapper {
    IPage<Map> getOrderInfoList(Page page, @Param("bean") ReportQueryDto queryDto);

    List<Map> getOrderDetailByOrderId(@Param("orderId") long orderId);

    List<Map> getInsertTimeByOrderId(@Param("orderId") long orderId);

    int getinstockNumByDate(@Param("bean") Map paramMap);

    IPage<Map> getOrderWork(Page page, @Param("bean") ReportQueryDto queryDto);
}
