package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProductSizeEntity;
import cn.populartech.popular.mom.mapper.ProductSizeMapper;
import cn.populartech.popular.mom.service.ProductSizeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 尺码信息表
 *
 * @author popular
 * @date 2025-12-15 14:57:58
 */
@Service
public class ProductSizeServiceImpl extends ServiceImpl<ProductSizeMapper, ProductSizeEntity> implements ProductSizeService {
    @Override
    public List<Map> getSizeListAndShape() {
        return baseMapper.getSizeListAndShape();
    }
}