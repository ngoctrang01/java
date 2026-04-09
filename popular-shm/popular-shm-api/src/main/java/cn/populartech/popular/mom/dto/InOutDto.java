package cn.populartech.popular.mom.dto;


import lombok.Data;

@Data
public class InOutDto {
    private  String workOrder;

   //shiftId + machineId+effectiveDate

    private String shiftId;

    private String shiftCode;

    private String machineId;

    private String machineCode;

    private String effectiveDate;
}
