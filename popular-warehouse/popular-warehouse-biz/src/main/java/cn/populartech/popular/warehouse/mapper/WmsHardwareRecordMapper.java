package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsHardwareEntity;
import cn.populartech.popular.warehouse.entity.WmsHardwareRecordEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsHardwareRecordMapper extends PopularBaseMapper<WmsHardwareRecordEntity> {

}