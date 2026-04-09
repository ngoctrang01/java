package cn.populartech.popular.mom.VO;


import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(30)
public class SysMacVo {

	@ExcelLine
	@ExcelIgnore
	private Long lineNum;

	@ExcelProperty("SN")
	private String sn;

	@ExcelProperty("CMEI")
	private String cmei;

	@ExcelProperty("MAC")
	private String mac;

	@ExcelProperty("MAC2")
	private String mac2;

	@ExcelProperty("STBID")
	private String stbid;
	@ExcelProperty("备注")
	private String descrition;
	@ExcelProperty("ZSN")
	private String zsn;
	@ExcelProperty("FSN")
	private String fsn;
	@ExcelProperty("PN")
	private String pn;
	@ExcelProperty("整机PN")
	private String machinePn;
	@ExcelProperty("一体机物料PN")
	private String partPn;

	//SN   CMEI  MAC  STBID  MAC2  PN
	//ZSN
	public String getDate(String format) {
		String date = "";
		switch (format) {
			case "SN":
				date =getSn();
				break;
				case "CMEI":
					date =getCmei();
					break;
					case "MAC":
						date =getMac();
						break;
						case "MAC2":
							date =getMac2();
							break;
							case "STBID":
								date =getStbid();
								break;
								case "PN":
									date =getPn();
									break;
									case "ZSN":
											date =getZsn();
											break;

			}
		return date;
	}



}
