package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.SysDeviceInfoEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface SysDeviceInfoMapper extends PopularBaseMapper<SysDeviceInfoEntity> {

	Page<Map> getSysDeviceInfoPage(Page page, @Param("paramMap") Map paramMap);
}