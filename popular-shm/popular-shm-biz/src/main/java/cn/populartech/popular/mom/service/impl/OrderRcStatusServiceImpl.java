package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderRcStatusEntity;
import cn.populartech.popular.mom.mapper.OrderRcStatusMapper;
import cn.populartech.popular.mom.service.OrderRcStatusService;
import org.springframework.stereotype.Service;
/**
 * 取号详情表
 *
 * @author popular
 * @date 2025-12-30 17:00:11
 */
@Service
public class OrderRcStatusServiceImpl extends ServiceImpl<OrderRcStatusMapper, OrderRcStatusEntity> implements OrderRcStatusService {
    @Override
    public IPage getOrderRcStatusPage(Page page, OrderRcStatusEntity orderRcStatus) {
        return baseMapper.getOrderRcStatusPage(page,orderRcStatus);
    }
}