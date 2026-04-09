package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/12 9:57 AM
 * @Modified By
 */
@Data
public class AppScanPartNoPageResp {
	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;
}
