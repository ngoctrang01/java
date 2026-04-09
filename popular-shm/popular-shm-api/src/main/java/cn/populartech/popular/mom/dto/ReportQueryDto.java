package cn.populartech.popular.mom.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReportQueryDto {
    private Long shapeId;

    private Long colorId;

    private long shiftId;

    private long machineId;

    private long stageId;

    private String effectiveDateStart;

    private String effectiveDateEnd;


    private String shmNo;

    private String jhvNo;

    private Long sizeId;

    private String sizeCode;

    private LocalDateTime etdStart;

    private LocalDateTime etdEnd;

    private LocalDateTime planStart;

    private LocalDateTime planEnd;

}
