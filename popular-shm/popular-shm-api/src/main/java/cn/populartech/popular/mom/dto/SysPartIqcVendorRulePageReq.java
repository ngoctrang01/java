package cn.populartech.popular.mom.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/26 9:52 AM
 * @Modified By
 */
@Data
public class SysPartIqcVendorRulePageReq {

	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;

	@Schema(description="供应商代码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

	@Schema(description="是否有效（Y/N）")
	private String enabled;

	private long tenantId;


}
