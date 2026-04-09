package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.VO.OrderEvaVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.OrderBaseEvaEntity;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.validation.BindingResult;

import java.util.List;

public interface OrderBaseEvaService extends IService<OrderBaseEvaEntity> {

    R importOrderBase(List<OrderEvaVo> excelVOList, BindingResult bindingResult) throws Exception;

    IPage getOrderBaseEvaPage(Page page,  OrderBaseEvaEntity orderBaseEva);

}