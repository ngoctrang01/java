package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface OrderBaseDetailMapper extends PopularBaseMapper<OrderBaseDetailEntity> {
    IPage<Map> getOrderBaseDetailPage(Page page, @Param("bean") OrderBaseDetailEntity sysMacInfo);
}