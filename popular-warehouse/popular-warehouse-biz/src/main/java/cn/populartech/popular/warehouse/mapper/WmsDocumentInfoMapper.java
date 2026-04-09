package cn.populartech.popular.warehouse.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;

import cn.populartech.popular.warehouse.entity.WmsDocumentInfoEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WmsDocumentInfoMapper extends PopularBaseMapper<WmsDocumentInfoEntity> {
	Page getWmsDocumentInfoPage(Page page, @Param("req") Map req);

	List<Map> getVendorByCode(@Param("paramMap") Map paramMap);

	List<Map> getCustomerByCode(@Param("paramMap") Map paramMap);

	List<Map> getPartByCode(@Param("paramMap") Map paramMap);

	List<Map> getPartNumberByCode(@Param("paramMap") Map paramMap);

}