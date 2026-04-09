package cn.populartech.popular.warehouse.VO;

import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@ColumnWidth(30)
public class WmsDocumentInfoVo {

	@ExcelLine
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("单据号")
	private String documentNo;

	@ExcelProperty("料号编码")
	private String documentType;

	@ExcelProperty("年份")
	private String year;

	@ExcelProperty("期间")
	private String month;

	@ExcelProperty("摘要")
	private String description;

	@ExcelProperty("供货商代码")
	private String vendorCode;

	@ExcelProperty("供货商名称")
	private String vendorName;



	@ExcelProperty("部门")
	private String deptName;

	@ExcelProperty("业务员名称")
	private String salespersonName;
	@ExcelProperty("客户代码")
	private String customerCode;

	@ExcelProperty("制单人姓名")
	private String creator;

	@ExcelProperty("地址")
	private String deliveryPlace;
	@ExcelProperty("交货日期")
	private String deliveryDate;

	@ExcelProperty("扫码库位")
	private String daptCode;

	@ExcelProperty("商品代码")
	private String partCode;

	@ExcelProperty("商品名称")
	private String partName;
	@ExcelProperty("数量")
	private int number;

	@ExcelProperty("备注")
	private String notes;
	@ExcelProperty("计量单位名称")
	private String unit;

	@ExcelProperty("物流方式")
	private String logisticsMethod;
	@ExcelProperty("入库类型")
	private String  stockType;
	@ExcelProperty("送货单号")
	private String deliveryNumber;

	@ExcelProperty("自由项5")
	private String freeItem5;

	@ExcelProperty("自由项6")
	private String freeItem6;
	@ExcelProperty("单据日期")
	private String documentData;



}
