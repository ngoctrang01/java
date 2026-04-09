package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProductRecipeInfoEntity;
import cn.populartech.popular.mom.mapper.ProductRecipeInfoMapper;
import cn.populartech.popular.mom.service.ProductRecipeInfoService;
import org.springframework.stereotype.Service;
/**
 * 配方信息表
 *
 * @author popular
 * @date 2025-12-15 20:25:36
 */
@Service
public class ProductRecipeInfoServiceImpl extends ServiceImpl<ProductRecipeInfoMapper, ProductRecipeInfoEntity> implements ProductRecipeInfoService {
}