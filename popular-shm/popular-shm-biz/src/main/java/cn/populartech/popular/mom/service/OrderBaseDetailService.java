package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;

public interface OrderBaseDetailService extends IService<OrderBaseDetailEntity> {
    R getOrderBaseDetailPage(Page page, OrderBaseDetailEntity orderBaseDetail);
}