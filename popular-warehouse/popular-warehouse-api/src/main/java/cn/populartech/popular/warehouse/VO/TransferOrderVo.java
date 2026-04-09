package cn.populartech.popular.warehouse.VO;


import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(30)
public class TransferOrderVo {
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("单据号")
	private String transferNo;

	@ExcelProperty("摘要")
	private String description;

	@ExcelProperty("调入扫码库位")
	private String inName;


	@ExcelProperty("调出扫码库位")
	private String outName;


	@ExcelProperty("商品代码")
	private String partCode;

	@ExcelProperty("数量")
	private int number;

	@ExcelProperty("单据日期")
	private String transferDate;

	@ExcelProperty("审核人姓名")
	private String examineUser;
}
