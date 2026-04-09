package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysSopFileEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springdoc.api.annotations.ParameterObject;

import java.util.Map;

@Mapper
public interface SysSopFileMapper extends PopularBaseMapper<SysSopFileEntity> {
	IPage<Map> getSysSopFilePage(Page page,  @Param("sysSopFile")SysSopFileEntity sysSopFile);
}