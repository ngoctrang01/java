package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.dto.SysMacInfoDto;
import cn.populartech.popular.mom.entity.SysMacInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysMacInfoMapper extends PopularBaseMapper<SysMacInfoEntity> {

	void insertMacInfos(@Param("insertList") List<SysMacInfoEntity> list );

	List<Map> getSysMacInfo(@Param("bean")  Map paramMap);


	IPage<Map> getSysMacInfoPage(Page page, @Param("bean") SysMacInfoDto sysMacInfo);
}