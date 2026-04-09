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
@Schema(description = "扫描入库请求参数")
public class WmsInputDetailScanReq {

	@Schema(description="入库单id")
	private Long inputId;
	@Schema(description="条码")
	private String cartonNo;
	@Schema(description="仓库id")
	private Long warehouseId;
	@Schema(description="储位id")
	private Long locationId;
}
