package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.DeviceGroupRelEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DeviceGroupRelMapper extends PopularBaseMapper<DeviceGroupRelEntity> {

	List selectRelByDeviceId(int  devcieId);

	int selectCountByGroupId(@Param("entity") DeviceGroupRelEntity groupRelEntity);


}