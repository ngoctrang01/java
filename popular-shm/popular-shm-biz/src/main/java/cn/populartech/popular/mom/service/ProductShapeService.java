package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.ProductShapeEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface ProductShapeService extends IService<ProductShapeEntity> {

    IPage getProductShapePage(Page page,  ProductShapeEntity productShape);

}