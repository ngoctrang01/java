package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysPartAttrEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysPartAttrMapper extends PopularBaseMapper<SysPartAttrEntity> {
			void  deletePartAttrByPartId(@Param("partId") long partId);

			List<Map> getPartAttrByPartId(@Param("partId") long partId);
}