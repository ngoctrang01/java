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
@Schema(description = "入库详情分页查询请求参数")
public class WmsInputDetailPageReq {

	@Schema(description="是否可用*&")
	private String enabled;
	@Schema(description="状态")
	private String status;
	@Schema(description="型体")
	private String shape;
	@Schema(description="颜色")
	private String color;
	@Schema(description="尺码")
	private String sizeCode;
	@Schema(description="入库单id")
	private String inputId;
	private Integer  tenantId;
}
