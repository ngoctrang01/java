package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderWorkInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

import java.util.List;
import java.util.Map;

public interface OrderWorkInfoService extends IService<OrderWorkInfoEntity> {

    R saveInfo(OrderWorkDto orderWorkInfo);

    Map getOrderWorkDetailByMachine(OrderWorkDto orderWorkDetail);

    R updateInfo(OrderWorkDto orderWorkInfo);

    R copy(OrderWorkDto orderWorkInfo);

    IPage getOrderWorkInfoPage(Page page,  OrderWorkInfoEntity orderWorkInfo);

     void analyzeDifferent(OrderWorkDto orderWorkInfo);

     List<Map> getShapeColeList(OrderWorkDto orderWorkInfo);

     R analysisWorkDetail(OrderWorkDto orderWorkDetail);

     R removeWorkInfo(Long[] ids);



}