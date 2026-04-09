package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderBaseHtEntity;
import cn.populartech.popular.mom.mapper.OrderBaseHtMapper;
import cn.populartech.popular.mom.service.OrderBaseHtService;
import org.springframework.stereotype.Service;
/**
 * 订单信息主表历史记录
 *
 * @author popular
 * @date 2025-12-19 11:12:44
 */
@Service
public class OrderBaseHtServiceImpl extends ServiceImpl<OrderBaseHtMapper, OrderBaseHtEntity> implements OrderBaseHtService {
}