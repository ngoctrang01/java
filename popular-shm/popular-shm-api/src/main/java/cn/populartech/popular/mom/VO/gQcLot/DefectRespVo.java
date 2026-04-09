package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DefectRespVo {

    @Schema(description="不良代码ID")
    private Integer defectId;

    @Schema(description="不良等级0-重缺 1-主缺 2-次缺")
    private Integer defectLevel;

    @Schema(description="不良名称")
    private String defectName;

    @Schema(description = "不良代码")
    private String defectCode;


}
