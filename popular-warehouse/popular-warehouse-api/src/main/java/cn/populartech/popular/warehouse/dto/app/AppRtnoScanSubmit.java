package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/30 7:53 PM
 * @Modified By
 */
@Data
public class AppRtnoScanSubmit {
	@NotNull(message = "请先选择单据")
	@Schema(description="单据id")
	private Integer id;
}
