package cn.populartech.popular.mom.controller;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.log.annotation.SysLog;
import cn.populartech.popular.common.security.annotation.Inner;
import cn.populartech.popular.mom.entity.OrderBaseDetailEntity;
import cn.populartech.popular.mom.entity.OrderInStockLog;
import cn.populartech.popular.mom.mapper.OrderInStockLogMapper;
import cn.populartech.popular.mom.service.OrderBaseDetailService;
import cn.populartech.popular.mom.service.OrderDetailHtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 订单详情表
 *
 * @author popular
 * @date 2025-12-19 14:59:19
 */
@RestController
@RequestMapping("/orderInStockLog" )
@Tag(description = "orderInStockLog" , name = "订单详情入库记录表" )
@SecurityRequirement(name = HttpHeaders.AUTHORIZATION)
public class OrderInStockLogController {

    @Resource
    private OrderInStockLogMapper orderInStockLogMapper;

    @PostMapping("save")
  //  @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_add')" )
    public R save(@RequestBody OrderInStockLog orderInStockLog) {
		orderInStockLogMapper.insert(orderInStockLog);
        return R.ok();
    }


}