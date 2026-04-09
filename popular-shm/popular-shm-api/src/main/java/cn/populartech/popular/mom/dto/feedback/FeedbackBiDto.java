package cn.populartech.popular.mom.dto.feedback;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class FeedbackBiDto {

    @ExcelIgnore
    private String date;

    @ExcelIgnore
    private Integer season;

    @ExcelProperty("日期")
    private String dateDesc;

    @ExcelProperty("数量")
    private Integer num;
}
