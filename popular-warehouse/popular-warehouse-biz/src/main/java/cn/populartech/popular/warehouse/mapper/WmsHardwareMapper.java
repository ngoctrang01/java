package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.dto.WmsStockPageReq;
import cn.populartech.popular.warehouse.entity.WmsHardwareEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsHardwareMapper extends PopularBaseMapper<WmsHardwareEntity> {

	void insertWmsHardwareTable(@Param("array") Integer[] array);

	void insertHardwareRecordTable(@Param("array") Integer[] array, @Param("type") Integer type);

	List<Map> getOperateList();

	Page<Map> page(Page page, @Param("req") Map req);
}