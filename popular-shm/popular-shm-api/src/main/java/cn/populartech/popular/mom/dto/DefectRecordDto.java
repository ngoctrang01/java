package cn.populartech.popular.mom.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DefectRecordDto {

    private Long  shiftId;

    private Long defectId;

    private Long stageId;

    private Long factoryId;

    private Long shapeId;

    private Long colorId;

    private String createBy;

    private LocalDateTime createTime;

    private String effectiveDate;

}
