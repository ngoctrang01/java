package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.WorkEvaDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderWorkEvaEntity;
import org.springdoc.api.annotations.ParameterObject;

import java.util.List;

public interface OrderWorkEvaService extends IService<OrderWorkEvaEntity> {
        R dispatchWork(WorkEvaDto orderWorkEva);

        IPage getOrderWorkEvaPage(Page page,  OrderWorkEvaEntity orderWorkEva);
}