package cn.populartech.popular.mom.VO;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class SysRepairInfoVo {

    @ExcelProperty("维修人")
    private String username;
    @ExcelProperty("维修时间")
    private LocalDateTime repairTime;
    @ExcelProperty("退回日期")
    private LocalDateTime returnTime; //退回日期
    @ExcelProperty("物流单号")
    private String trackingNumber; //物流单号
    @ExcelProperty("客户名称")
    private String customerName;//客户名称
    @ExcelProperty("fsn")
    private String fsn;//
    @ExcelProperty("sn")
    private String sn;//
    @ExcelProperty("客退原因")
    private String returnResson;//客退原因
    @ExcelProperty("品质复判")
    private String qualityResult;//品质复判
    @ExcelProperty("维修/金额")
    private String amount;//维修/金额
    @ExcelProperty("回寄时间")
    private LocalDateTime sendTime;//回寄时间
    @ExcelProperty("回寄物流单号")
    private String sendOrder; //回寄物流单号
    @ExcelProperty("备注2")
    private String remark;//备注
    @ExcelProperty("备注")
    private String desctription;

}
