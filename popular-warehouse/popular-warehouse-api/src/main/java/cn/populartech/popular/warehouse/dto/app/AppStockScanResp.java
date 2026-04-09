package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/12 8:26 PM
 * @Modified By
 */
@Data
public class AppStockScanResp {

	@NotNull(message = "二维码信息不能为空")
	@Schema(description="二维码信息")
	private String qrcodeMsg;

	@Schema(description="仓库id-按要求传入")
	private String warehouseName;

	@Schema(description="旧储位名称")
	private String sourceLocationName;

	@Schema(description="新储位名称")
	private String targetLocationName;


}
