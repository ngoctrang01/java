package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProductBrandEntity;
import cn.populartech.popular.mom.mapper.ProductBrandMapper;
import cn.populartech.popular.mom.service.ProductBrandService;
import org.springframework.stereotype.Service;
/**
 * 品牌信息表
 *
 * @author popular
 * @date 2025-12-11 15:48:27
 */
@Service
public class ProductBrandServiceImpl extends ServiceImpl<ProductBrandMapper, ProductBrandEntity> implements ProductBrandService {
}