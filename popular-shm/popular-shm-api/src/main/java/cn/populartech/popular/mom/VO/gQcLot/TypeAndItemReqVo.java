package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class TypeAndItemReqVo {

    @Schema(description = "sn码")
    @NotEmpty(message = "sn码不能为空")
    private String serialNumber;

    @Schema(description = "检验批号")
    @NotEmpty(message = "检验批号不能为空")
    private String qcLotno;


}
