package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderWorkDefferentEntity;

import java.util.List;

public interface OrderWorkDefferentService extends IService<OrderWorkDefferentEntity> {
    List getOrderColorDerrerent(OrderWorkDefferentEntity orderWorkDefferent);

    List getOrderModelDerrerent(OrderWorkDefferentEntity orderWorkDefferent);

}