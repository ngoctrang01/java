package cn.populartech.popular.mom.VO;

import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(30)
public class SysPartVO {
	/**
	 * 导入时候回显行号
	 */
	@ExcelLine
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("料号编码")
	private String partNo;

	@ExcelProperty("料号名称")
	private String partDesc;

	@ExcelProperty("规格")
	private String partSpec;

}
