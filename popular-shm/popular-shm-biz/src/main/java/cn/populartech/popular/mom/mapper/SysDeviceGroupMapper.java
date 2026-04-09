package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysDeviceGroupEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SysDeviceGroupMapper extends PopularBaseMapper<SysDeviceGroupEntity> {
	void updateQty(@Param("entity") SysDeviceGroupEntity entity);

}