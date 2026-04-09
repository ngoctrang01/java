package cn.populartech.popular.warehouse.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/6/18 9:21 PM
 * @Modified By
 */
@Data
public class QmsIqcLotEntityExcelDto {

	@ExcelProperty("检验批号")
	private String lotNo;


	@Schema(description="料号")
	@ExcelProperty("料号")
	private String partNo;

	@ExcelProperty("供应商代码")
	@Schema(description="供应商编码")
	private String vendorCode;

	@ExcelProperty("供应商名称")
	@Schema(description="供应商名称")
	private String vendorName;

	@ExcelProperty("状态")
	@Schema(description="状态(0:创建,1:PartLinking,2:准备,3:检查中,5:Hold)")
	private String status;

	/**
	 * 批次大小（数量）
	 */
	@NotNull(message = "批次大小（数量）不能为空")
	@Schema(description="批次大小（数量）")
	@ExcelProperty("批数量")
	private Integer lotSize;

}
