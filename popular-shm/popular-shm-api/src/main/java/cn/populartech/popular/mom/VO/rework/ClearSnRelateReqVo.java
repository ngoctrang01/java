package cn.populartech.popular.mom.VO.rework;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class ClearSnRelateReqVo {

    @Schema(description = "是否新工单 0-否 1-是")
    private Integer isNewWorkOrder;

    @Schema(description = "新工单号")
    private String newWorkOrderCode;

    @Schema(description = "重工单号")
    @NotEmpty(message = "重工单号不能为空")
    private String reworkNo;

    @Schema(description = "是否清除批号 0-否 1-是")
    private Integer isClearLotNo;

    @Schema(description = "是否清除包装 0-否 1-清除栈板 外箱 彩盒 2-清除栈板 外箱 3-清除栈板")
    private Integer isClearPackage;

    @Schema(description = "是否清除组装 0-否 1-是")
    private Integer isClearKpSn;

    @Schema(description = "重工途程id")
    private Integer routeId;

    @Schema(description = "重工制程id")
    private Integer processId;

    @Schema(description = "需要清除的sn列表")
    @NotEmpty(message = "sn列表不能为空")
    private List<String> snList;

}
