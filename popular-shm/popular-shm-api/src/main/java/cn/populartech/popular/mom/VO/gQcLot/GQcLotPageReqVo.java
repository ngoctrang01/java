package cn.populartech.popular.mom.VO.gQcLot;

import cn.populartech.popular.mom.VO.base.BasePageReq;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class GQcLotPageReqVo extends BasePageReq {

    @Schema(description = "料号")
    private String partId;

    @Schema(description = "制程名称")
    private String processId;

}
