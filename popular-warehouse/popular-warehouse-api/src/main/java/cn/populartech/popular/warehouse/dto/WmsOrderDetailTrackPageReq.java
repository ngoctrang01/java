package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/7 9:19 PM
 * @Modified By
 */
@Data
public class WmsOrderDetailTrackPageReq {

	@NotBlank(message = "单据号不能为空")
	@Schema(description="单据号(在 wms_rtno中为RT_NO,在wms_order表中为ORDER_NO)")
	private String orderNo;

	/**
	 * 料号ID（sys_part）
	 */
	@NotNull(message = "料号ID不能为空")
	@Schema(description="料号ID（sys_part）")
	private Integer partId;

	@Schema(description="单据来源 0=来源wms_order(默认)，1=来源wms_rtno")
	private Integer orderSource;
}
