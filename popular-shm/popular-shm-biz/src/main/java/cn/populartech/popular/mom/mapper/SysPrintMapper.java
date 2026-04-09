package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import cn.populartech.popular.mom.entity.SysPrintEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysPrintMapper extends PopularBaseMapper<SysPrintEntity> {

	List<Map> getSysBarcodeSql(@Param("paramMap") Map paramMap);

	int getSysBarcodeSqlCount(@Param("paramMap") Map paramMap);

	List<Map> doSql(@Param("sql") String sql);
}