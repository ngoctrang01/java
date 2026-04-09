package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.ProductSizeEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ProductSizeMapper extends PopularBaseMapper<ProductSizeEntity> {
    List<Map> getSizeListAndShape();
}