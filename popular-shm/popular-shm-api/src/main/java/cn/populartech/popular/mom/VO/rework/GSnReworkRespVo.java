package cn.populartech.popular.mom.VO.rework;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GSnReworkRespVo {

    @Schema(description = "产品序号（SN）")
    private String serialNumber;

    @Schema(description = "工单号")
    @TableField("WORK_ORDER")
    private String workOrder;

    @TableField("PART_ID")
    @Schema(description = "料号ID（sys_part，工单对应的料号）")
    private Integer partId;

    @Schema(description = "料号")
    private String partNo;

    @Schema(description = "机种id")
    private Integer modelId;

    @Schema(description = "机种名称")
    private String modelName;

    @Schema(description = "生产线id")
    private Integer pdlineId;

    @Schema(description = "生产线名称")
    private String pdlineName;

    @Schema(description = "wip制程id")
    private Integer wipProcess;

    @Schema(description = "wip制程名称")
    private String wipProcessName;

    @Schema(description = "制程id")
    private Integer processId;

    @Schema(description = "制程别")
    private Integer processName;

    @Schema(description = "站点ID（sys_terminal）")
    private Integer terminalId;

    @Schema(description="工作站名称")
    private String terminalName;

    @Schema(description = "栈板号")
    private String palletNo;

    @Schema(description = "箱号")
    private String cartonNo;

    @Schema(description = "彩盒号")
    private String boxNo;

    @Schema(description = "生产线产出时间")
    private LocalDateTime outPdlineTime;

}
