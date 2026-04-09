package cn.populartech.popular.mom.VO.gSnStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
public class GSnStatusCodeInfoVo {

    @Schema(description = "棧板號")
    @NotEmpty(message = "栈板号不能为空")
    private String palletNo;

    @Schema(description = "工單號碼")
    @NotEmpty(message = "工單號碼不能为空")
    private String workOrder;

    @Schema(description = "外箱数")
    @NotNull(message = "外箱数不能为空")
    private Integer cartonNum;

    @Schema(description = "内箱数")
    @NotNull(message = "内箱数不能为空")
    private Integer boxNum;

}
