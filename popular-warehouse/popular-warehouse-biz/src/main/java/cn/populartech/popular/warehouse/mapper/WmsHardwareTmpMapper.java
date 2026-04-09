package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsHardwareTmpEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsHardwareTmpMapper extends PopularBaseMapper<WmsHardwareTmpEntity> {

	List<Map> getHardwareList(@Param("warehouseId") String warehouseId, @Param("userId") Integer userId, @Param("status") Integer status);

}