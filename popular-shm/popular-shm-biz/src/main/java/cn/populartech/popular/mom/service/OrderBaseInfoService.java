package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.dto.OrderBaseDto;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderBaseInfoEntity;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.BindingResult;

import java.util.List;

public interface OrderBaseInfoService extends IService<OrderBaseInfoEntity> {
    R importOrderBase(List<OrderBaseInfoVo> excelVOList, BindingResult bindingResult) throws Exception;

    IPage getOrderBaseListPage(Page page,  OrderBaseDto orderBaseInfo);

    List<OrderBaseDetailEntity> getOrderBaseNotYet();

    IPage getOrderBaseInfoPage(Page page, OrderBaseInfoEntity orderBaseInfo);
}