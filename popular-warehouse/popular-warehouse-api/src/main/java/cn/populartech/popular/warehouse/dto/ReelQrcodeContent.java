package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description 包含 料号，供应商代码，批次，datecode, 数量，料卷编号
 * @Date: 2023/5/15 4:40 PM
 * @Modified By
 */
@Data
public class ReelQrcodeContent {
	@NotBlank(message = "料号不能为空")
	@Schema(description="料号")
	private String partNo;
	@NotBlank(message = "供应商编码不能为空")
	@Schema(description="供应商编码")
	private String vendorCode;
	@NotBlank(message = "批次号不能为空")
	@Schema(description="批次号")
	private String lotNo;
	@NotBlank(message = "Date Code不能为空")
	@Schema(description="Date Code(周期)")
	private String datecode;
	@NotNull(message = "数量不能为空")
	@Min(value = 1, message = "数量必须大于0")
	@Schema(description="数量*")
	private Integer qty;
	@NotNull(message = "料卷编号不能为空")
	@Schema(description="料卷编号")
	private String reelNo;

	@Schema(description = "1=原料， 2 = 成品")
	private Integer reelType;

	/**
	 * 原料二维码，有多个值
	 * @param partNo
	 * @param vendorCode
	 * @param lotNo
	 * @param datecode
	 * @param qty
	 * @param reelNo
	 */
	public ReelQrcodeContent(String partNo, String vendorCode, String lotNo, String datecode, Integer qty, String reelNo) {
		this.partNo = partNo;
		this.vendorCode = vendorCode;
		this.lotNo = lotNo;
		this.datecode = datecode;
		this.qty = qty;
		this.reelNo = reelNo;
		this.reelType = 1;
	}

	/**
	 * 成品二维码，只有一个值
	 * @param reelNo
	 */
	public ReelQrcodeContent(String reelNo) {
		this.reelNo = reelNo;
		this.reelType = 2;
	}
}
