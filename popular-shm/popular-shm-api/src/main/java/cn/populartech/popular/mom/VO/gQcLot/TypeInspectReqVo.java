package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
public class TypeInspectReqVo {

    @Schema(description = "检验批号")
    @NotEmpty(message = "检验批号不能为空")
    private String lotNo;

    @Schema(description = "大项id")
    @NotNull(message = "大项id不能为空")
    private Integer typeId;

}
