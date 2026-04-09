package cn.populartech.popular.mom.VO;


import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ColumnWidth(30)
public class OrderBaseInfoVo {
    @ExcelLine
    @ExcelIgnore
    private Long lineNum;



    @ExcelProperty("JHV.NO")
    private String jhvNo;

    @ExcelProperty("SHM.NO")
    private String shmNo;

    @ExcelProperty("JHV-Art")
    private String shapeCode;

    @ExcelProperty("Mat.Color")
    private String colorCode;

    @ExcelProperty("PartName")
    private String artCode;

    @ExcelProperty("PO No.2")
    private String poNo2;

    @ExcelProperty("Mat.Code")
    private String matCode;

    @ExcelProperty("PurchaseMonetaryUnit")
    private String purchaseMonetaryUnit;

    @ExcelProperty("Cust.Code")
    private String customerCode;

    @ExcelProperty("Cust.Art")
    private String custArt;

    @ExcelProperty("PO No.")
    private String poNo;

    @ExcelProperty("CRD")
    private String crd;

    @ExcelProperty("ETD")
    private String estimatedTime;

    @ExcelProperty("ETD Plan Week")
    private String planWeek;

    @ExcelProperty("Mat.SPEC")
    private String sizeCode;

    @ExcelProperty("Qty")
    private int qty;

    @ExcelProperty("Mat.Unit")
    private String unitCode;

    @ExcelProperty("Supper.Name")
    private String supperName;

    @ExcelProperty("Custom PO")
    private String custPo;

    @ExcelProperty("CreateDate")
    private String createDate;

}
