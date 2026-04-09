package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/9 12:11 PM
 * @Modified By
 */
@Data
public class WmsReelSplitReq {
	@NotNull(message = "主键id")
	@Schema(description="主键id")
	private Integer id;

	@NotNull(message = "总拆出数量不能为空")
	@Min(value = 1, message = "总拆出数量不能小于1")
	@Schema(description="总拆出数量")
	private Integer qty;

	@NotNull(message = "拆成的卷数不能为空")
	@Min(value = 1, message = "拆成的卷数不能小于1")
	@Schema(description="拆成的卷数")
	private Integer reelAmount;
}
