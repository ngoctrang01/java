package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.WmsReelEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/9 11:48 AM
 * @Modified By
 */
@Data
public class WmsReelPageResp extends WmsReelEntity {


	@Schema(description="料号")
	private String partNo;

	@Schema(description="供应商编码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

}
