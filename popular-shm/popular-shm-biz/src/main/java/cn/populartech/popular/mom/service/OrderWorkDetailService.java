package cn.populartech.popular.mom.service;

import cn.populartech.popular.mom.dto.OrderWorkDto;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;

import java.util.List;
import java.util.Map;

public interface OrderWorkDetailService extends IService<OrderWorkDetailEntity> {
    Map getOrderWorkDetailByWorkId(OrderWorkDetailEntity orderWorkDetail);

    List getMaterialList(OrderWorkDto workDto);
}