package cn.populartech.popular.mom.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderRcStatusEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface OrderRcStatusService extends IService<OrderRcStatusEntity> {
        IPage getOrderRcStatusPage(Page page, @ParameterObject OrderRcStatusEntity orderRcStatus);
}