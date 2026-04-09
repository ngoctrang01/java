package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DefectReqVo {

    @Schema(description="不良代码ID")
    private Integer defectId;

    @Schema(description="不良等级0:Critical,1:Major,2:Minor")
    private String defectLevel;

    @Schema(description = "绑定的sn")
    private String defectSn;

}
