package cn.populartech.popular.mom.VO;


import cn.populartech.popular.common.excel.annotation.ExcelLine;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ColumnWidth(30)
public class OrderEvaVo {
    @ExcelLine
    @ExcelIgnore
    private Long lineNum;


    @ExcelProperty("Cust.Code")
    private String custmoerCode;


    /**
     * po_no
     */
    @ExcelProperty("PO No.")
    private String poNo;

    /**
     * 日期
     */

    @ExcelProperty("CRD")
    private String crd;

    /**
     * matCode
     */

    @ExcelProperty("Mat.Code")
    private String matCode;

    /**
     * 颜色编码
     */

    @ExcelProperty("Mat.Color")
    private String colorCode;

    /**
     * matPantone
     */

    @ExcelProperty("Mat.Pantone")
    private String matPantone;

    /**
     * supperName
     */

    @ExcelProperty("Supper.Name")
    private String supperName;

    /**
     * shmNo
     */

    @ExcelProperty("SHM.NO")
    private String shmNo;

    /**
     * jhvNo
     */

    @ExcelProperty("JHV.NO")
    private String jhvNo;

    /**
     * shapeId
     */

    @ExcelProperty("JHV-Art")
    private String shapeCode;

    /**
     * artId
     */

    @ExcelProperty("PartName")
    private String artCode;

    /**
     * etd
     */

    @ExcelProperty("ETD")
    private LocalDateTime etd;

    /**
     * poNo2
     */

    @ExcelProperty("PO No.2")
    private String poNo2;

    /**
     * purchaseMonetaryUnit
     */

    @ExcelProperty("PurchaseMonetaryUnit")
    private String purchaseMonetaryUnit;

    @ExcelProperty("Qty")
    private Double qty;

    @ExcelProperty("Custom PO")
    private String customPo;
    @ExcelProperty("CreateDate")
    private String createDate;
    @ExcelProperty("Mat.Unit")
    private String unitCode;

    @ExcelProperty("Mat.SPEC")
    private String sizeCode;

}
