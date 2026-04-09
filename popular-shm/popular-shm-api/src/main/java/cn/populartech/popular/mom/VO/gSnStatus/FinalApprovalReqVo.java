package cn.populartech.popular.mom.VO.gSnStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class FinalApprovalReqVo {

    @Schema(description = "栈板集合")
    @NotEmpty(message = "栈板号集合不能为空")
    @Valid
    List<GSnStatusCodeInfoVo> palletInfoS;

}
