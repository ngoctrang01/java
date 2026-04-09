package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.SysPksSettingEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface SysPksSettingMapper extends PopularBaseMapper<SysPksSettingEntity> {
	IPage<Map> getSysPksSettingPage(Page page, @Param("paramMap") Map paramMap);

}