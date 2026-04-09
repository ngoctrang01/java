package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * <p>
 *
 * </p>
 *
 * @author yzf
 * @since 2025-08-01
 */
@Getter
@Setter
@ToString
@TableName("g_sn_keyparts")
public class GSnKeyparts implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工單號碼
     */
    @Schema(description = "工單號碼")
    @TableField("WORK_ORDER")
    private String workOrder;

    /**
     * 內部序號
     */
    @Schema(description = "內部序號")
    @TableField("SERIAL_NUMBER")
    private String serialNumber;

    /**
     * 製程別
     */
    @Schema(description = "製程別")
    @TableField("PROCESS_ID")
    private Integer processId;

    /**
     * 料件料號
     */
    @Schema(description = "料件料號")
    @TableField("ITEM_PART_ID")
    private Integer itemPartId;

    /**
     * 料件序號
     */
    @Schema(description = "料件序號")
    @TableField("ITEM_PART_SN")
    private String itemPartSn;

    /**
     * 替代料關係
     */
    @TableField("ITEM_GROUP")
    @Schema(description = "替代料關係")
    private String itemGroup;

    /**
     * 料件版本
     */
    @TableField("VERSION")
    @Schema(description = "料件版本")
    private String version;

    /**
     * 組裝人員
     */
    @Schema(description = "組裝人員")
    @TableField("UPDATE_USERID")
    private Integer updateUserid;

    /**
     * 組裝時間
     */
    @Schema(description = "組裝時間")
    @TableField("UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 資料是否有效(Y:有效,N:無效)
     */
    @TableField("ENABLED")
    @Schema(description = "資料是否有效(Y:有效,N:無效)")
    private String enabled;

    /**
     * 線別(SYS_PDLINE.PDLINE_ID)
     */
    @TableField("PDLINE_ID")
    @Schema(description = "線別(SYS_PDLINE.PDLINE_ID)")
    private Integer pdlineId;

    /**
     * 區段(SYS_STAGE.STAGE_ID)
     */
    @TableField("STAGE_ID")
    @Schema(description = "區段(SYS_STAGE.STAGE_ID)")
    private Integer stageId;

    /**
     * 工作站(SYS_TERMINAL.TERMINAL_ID)
     */
    @TableField("TERMINAL_ID")
    @Schema(description = "工作站(SYS_TERMINAL.TERMINAL_ID)")
    private Integer terminalId;

    /**
     * 移除者
     */
    @Schema(description = "移除者")
    @TableField("RELEASE_USER")
    private String releaseUser;

    /**
     * 移除日期
     */
    @Schema(description = "移除日期")
    @TableField("RELEASE_TIME")
    private LocalDateTime releaseTime;

    @TableField("TENANT_ID")
    private Integer tenantId;
}
