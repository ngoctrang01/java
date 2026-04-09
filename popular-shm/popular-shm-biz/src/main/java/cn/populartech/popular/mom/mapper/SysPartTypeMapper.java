package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysPartTypeEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SysPartTypeMapper extends PopularBaseMapper<SysPartTypeEntity> {

	List<SysPartTypeEntity> listPartTypeById(Long roleId);
}