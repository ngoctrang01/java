package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/8 4:31 PM
 * @Modified By
 */
@Data
public class QmsIqcLotPageReq {

	@Schema(description="供应商名称")
	private String vendorName;

	@Schema(description="料号")
	private String partNo;
}
