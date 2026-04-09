package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.ProductSizeEntity;

import java.util.List;
import java.util.Map;

public interface ProductSizeService extends IService<ProductSizeEntity> {
        List<Map> getSizeListAndShape();
}