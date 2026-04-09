package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysShapeConfigdetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysShapeConfigdetailMapper extends PopularBaseMapper<SysShapeConfigdetailEntity> {

    void removeDetailByConfigId(@Param("ids")Long[] ids);

    List<Map> getShapedetailByConfigId(@Param("bean")SysShapeConfigdetailEntity sysShapeConfigdetail);
}