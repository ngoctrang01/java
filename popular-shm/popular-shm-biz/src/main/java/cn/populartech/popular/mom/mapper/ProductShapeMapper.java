package cn.populartech.popular.mom.mapper;

import cn.populartech.popular.common.data.datascope.PopularBaseMapper;
import cn.populartech.popular.mom.entity.ProductShapeEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ProductShapeMapper extends PopularBaseMapper<ProductShapeEntity> {

    IPage getProductShapePage(Page page, @Param("bean") ProductShapeEntity productShape);

}