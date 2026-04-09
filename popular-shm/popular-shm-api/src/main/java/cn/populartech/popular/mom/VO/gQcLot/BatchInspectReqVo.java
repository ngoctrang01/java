package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class BatchInspectReqVo {

    @Schema(description = "检验批号")
    @NotEmpty(message = "检验批号不能为空")
    private String lotNo;

    @Schema(description = "站点id")
    private Integer tterminalid;

}
