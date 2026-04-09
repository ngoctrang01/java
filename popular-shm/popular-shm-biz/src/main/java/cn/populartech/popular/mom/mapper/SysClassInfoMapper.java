package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysClassInfoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SysClassInfoMapper extends PopularBaseMapper<SysClassInfoEntity> {

    void updateDefaultFlagByClassId(@Param("classId") long classId);

}