package cn.populartech.popular.mom.dto.materials.solder;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "辅料设置信息")
public class MaterialsSetupResp {

    /**
     * 锡膏料号关联ID（sys_solder_part）
     */
    @Schema(description="锡膏料号关联ID（sys_solder_part）")
    private Integer spId;

    /**
     * 主键ID
     */
    @TableId
    @Schema(description="主键ID")
    private Integer steupId;

    /**
     * 回温时间（单位为分钟）
     */
    @Schema(description="回温时间（单位为分钟）")
    private Integer waitTime;

    /**
     * 回温警示方式（W:告警，U强制执行）
     */
    @Schema(description="回温警示方式（W:告警，U强制执行）")
    private String waitOption;

    /**
     * DataCode警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="DataCode警示方式（W:告警，U强制停止执行，默认为告警）")
    private String datecodeOption;

    /**
     * 回冰次数（单位次）
     */
    @Schema(description="回冰次数（单位次）")
    private Integer returnCount;

    /**
     * 回冰次数方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="回冰次数方式（W:告警，U强制停止执行，默认为告警）")
    private String returnOption;

    /**
     * 已开封期限（单位为小时）
     */
    @Schema(description="已开封期限（单位为小时）")
    private Integer mountTime;

    /**
     * 已开封期限警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="已开封期限警示方式（W:告警，U强制停止执行，默认为告警）")
    private String mountOption;

    /**
     * 未开封期限（单位为小时）
     */
    @Schema(description="未开封期限（单位为小时）")
    private Integer unmountTime;

    /**
     * 未开封期限警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="未开封期限警示方式（W:告警，U强制停止执行，默认为告警）")
    private String unmountOption;

    /**
     * 搅拌时间（单位为分钟）
     */
    @Schema(description="搅拌时间（单位为分钟）")
    private Integer mixMin;

    /**
     * 搅拌警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="搅拌警示方式（W:告警，U强制停止执行，默认为告警）")
    private String mixOption;

    /**
     * 租户ID
     */
    @Schema(description="租户ID")
    private Integer tenantId;

    @Schema(description="料号")
    private String partNo;
}
