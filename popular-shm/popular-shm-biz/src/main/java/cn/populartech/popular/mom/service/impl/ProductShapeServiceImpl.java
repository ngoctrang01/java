package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.ProductShapeEntity;
import cn.populartech.popular.mom.mapper.ProductShapeMapper;
import cn.populartech.popular.mom.service.ProductShapeService;
import org.springframework.stereotype.Service;
/**
 * 型体信息表
 *
 * @author popular
 * @date 2025-12-15 10:58:43
 */
@Service
public class ProductShapeServiceImpl extends ServiceImpl<ProductShapeMapper, ProductShapeEntity> implements ProductShapeService {
    @Override
    public IPage getProductShapePage(Page page, ProductShapeEntity productShape) {
        PopularUser user = SecurityUtils.getUser();
        productShape.setTenantId(user.getTenantId());
        return baseMapper.getProductShapePage(page,productShape);
    }
}