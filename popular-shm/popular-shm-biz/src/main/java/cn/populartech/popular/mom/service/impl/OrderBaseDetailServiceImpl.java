package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;
import cn.populartech.popular.mom.mapper.OrderBaseDetailMapper;
import cn.populartech.popular.mom.service.OrderBaseDetailService;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.stereotype.Service;
/**
 * 订单详情表
 *
 * @author popular
 * @date 2025-12-19 14:59:19
 */
@Service
public class OrderBaseDetailServiceImpl extends ServiceImpl<OrderBaseDetailMapper, OrderBaseDetailEntity> implements OrderBaseDetailService {

    @Override
    public R getOrderBaseDetailPage(Page page, OrderBaseDetailEntity orderBaseDetail) {
        PopularUser user = SecurityUtils.getUser();
        orderBaseDetail.setTenantId(user.getTenantId());
        return R.ok(baseMapper.getOrderBaseDetailPage(page,orderBaseDetail));
    }
}