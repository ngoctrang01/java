package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/17 8:41 PM
 * @Modified By
 */
@Data
public class AppGetRtnoOrderTrackPageReq {
	@Schema(description="料号")
	private String partNo;

}
