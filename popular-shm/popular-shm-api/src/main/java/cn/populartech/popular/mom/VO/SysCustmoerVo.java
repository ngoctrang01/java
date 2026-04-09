package cn.populartech.popular.mom.VO;


import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(30)
public class SysCustmoerVo {
	@ExcelLine
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("客户编码")
	private String customerCode;

	@ExcelProperty("客户名称")
	private String customerName;

//	@ExcelProperty("规格")
//	private String partSpec;

}
