package cn.populartech.popular.mom.VO;


import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(30)
public class SysVendorVo {


	@ExcelLine
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("供应商代码")
	private String vendorCode;

	@ExcelProperty("供应商名称")
	private String vendorName;
}
