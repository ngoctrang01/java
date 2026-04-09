package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/5 6:11 PM
 * @Modified By
 */
@Data
@Schema(description = "出库分页查询请求参数")
public class WmsOrderOutPageReq {


	/**
	 * 是否可用*&
	 */
	@Schema(description="是否可用*&")
	private String enabled;

	@Schema(description="状态")
	private String status;

	@Schema(description="出库单据号")
	private String outOrderNo;
	private Integer  tenantId;
}
