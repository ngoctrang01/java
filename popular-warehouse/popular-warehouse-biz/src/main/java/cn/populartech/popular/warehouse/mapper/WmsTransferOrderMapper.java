package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderEntity;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface WmsTransferOrderMapper extends PopularBaseMapper<WmsTransferOrderEntity> {
	Page getWmsTransferOrderPage(Page page, @Param("req") Map req);
}