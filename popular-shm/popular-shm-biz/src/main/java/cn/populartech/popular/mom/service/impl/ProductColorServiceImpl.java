package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProductColorEntity;
import cn.populartech.popular.mom.mapper.ProductColorMapper;
import cn.populartech.popular.mom.service.ProductColorService;
import org.springframework.stereotype.Service;
/**
 * 颜色信息表
 *
 * @author popular
 * @date 2025-12-15 15:41:25
 */
@Service
public class ProductColorServiceImpl extends ServiceImpl<ProductColorMapper, ProductColorEntity> implements ProductColorService {
}