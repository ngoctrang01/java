package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysAttributeInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysAttributeInfoMapper extends PopularBaseMapper<SysAttributeInfoEntity> {
	IPage<Map> getSysAttributeInfoPage(Page page, @Param("paramMap") Map paramMap);

	List<Map> getAttributeList(@Param("paramMap") Map paramMap);
}