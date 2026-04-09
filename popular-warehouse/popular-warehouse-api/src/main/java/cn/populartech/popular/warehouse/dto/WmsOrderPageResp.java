package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.WmsOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/5 6:11 PM
 * @Modified By
 */
@Data
@Schema(description = "单据分页查询结果")
public class WmsOrderPageResp extends WmsOrder {
	@Schema(description="orderType")
	private String orderType;

	@Schema(description="mvtDesc")
	private String mvtDesc;

	@Schema(description="供应商编码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

	@Schema(description="客户代码")
	private String customerCode;

	@Schema(description="客户名称")
	private String customerName;

}
