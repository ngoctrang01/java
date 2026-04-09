package cn.populartech.popular.warehouse.api.feign;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.constant.ServiceNameConstants;
import cn.populartech.popular.warehouse.entity.OrderBaseDetailEntity;
import cn.populartech.popular.warehouse.entity.OrderInStockLog;
import cn.populartech.popular.warehouse.entity.OrderRcStatusEntity;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(contextId = "momRemoteService", value = ServiceNameConstants.SHM_BIZ)
public interface ShmRemoteService {

	@GetMapping("/orderRcStatus/getInfoBySerialNumber/{serialNumber}")
	public OrderRcStatusEntity getInfoBySerialNumber(@PathVariable String serialNumber);

	@GetMapping("/orderBaseInfo/getOrderBaseNotYet")
	public R<List<OrderBaseDetailEntity>> getOrderBaseNotYet();

	@Operation(summary = "修改订单详情表" , description = "修改订单详情表" )
	@PutMapping("/orderBaseDetail")
	public R updateOrderBaseDetailById(@RequestBody OrderBaseDetailEntity orderBaseDetail);

	@PostMapping("orderInStockLog/save")
	//  @PreAuthorize("@pms.hasPermission('mom_orderBaseDetail_add')" )
	public R saveInStockLog(@RequestBody OrderInStockLog orderInStockLog);
}
