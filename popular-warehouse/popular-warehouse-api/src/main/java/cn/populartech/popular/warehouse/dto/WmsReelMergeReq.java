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
public class WmsReelMergeReq {
	@NotNull(message = "主键id")
	@Schema(description="主键id")
	private Integer fromId;

	@NotNull(message = "主料号 主键id")
	@Schema(description="主键id")
	private Integer toId;


}
