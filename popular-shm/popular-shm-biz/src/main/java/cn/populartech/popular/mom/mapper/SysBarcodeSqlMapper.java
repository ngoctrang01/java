package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysBarcodeSqlEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysBarcodeSqlMapper extends PopularBaseMapper<SysBarcodeSqlEntity> {

	IPage<Map> getSysBarcodeSql(Page page,@Param("paramMap") Map paramMap);

	int getSysBarcodeSqlCount(@Param("paramMap") Map paramMap);

}