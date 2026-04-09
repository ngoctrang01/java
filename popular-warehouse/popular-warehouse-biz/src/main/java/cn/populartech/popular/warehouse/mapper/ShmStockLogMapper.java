package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsStock;
import cn.populartech.popular.warehouse.entity.WmsStockLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ShmStockLogMapper extends PopularBaseMapper<WmsStockLog> {

}