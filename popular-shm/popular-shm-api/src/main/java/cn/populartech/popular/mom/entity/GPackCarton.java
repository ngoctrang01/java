package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
@Getter
@Setter
@ToString
@TableName("g_pack_carton")
@Schema(description = "外箱对象")
public class GPackCarton implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工單號碼
     */
    @Schema(description = "工單號碼")
    @TableField("WORK_ORDER")
    private String workOrder;

    /**
     * 機種名稱
     */
    @TableField("PART_ID")
    @Schema(description = "機種名稱")
    private Integer partId;

    /**
     * 箱號
     */
    @Schema(description = "箱號")
    @TableField("CARTON_NO")
    private String cartonNo;

    /**
     * 裝箱狀況(N:未滿,Y:已滿)
     */
    @TableField("CLOSE_FLAG")
    @Schema(description = "裝箱狀況(N:未滿,Y:已滿)")
    private String closeFlag;

    /**
     * 站別
     */
    @Schema(description = "站別")
    @TableField("TERMINAL_ID")
    private Integer terminalId;

    /**
     * 建立人員
     */
    @Schema(description = "建立人員")
    @TableField("CREATE_EMP_ID")
    private Integer createEmpId;

    /**
     * 建立時間
     */
    @Schema(description = "建立時間")
    @TableField("CREATE_TIME")
    private LocalDateTime createTime;

    /**
     * 包裝規格(SYS_PKSPEC.PKSPCE_ID)
     */
    @TableField("PKSPEC_ID")
    @Schema(description = "包裝規格(SYS_PKSPEC.PKSPCE_ID)")
    private Integer pkspecId;

    /**
     * 結箱時間
     */
    @Schema(description = "結箱時間")
    @TableField("CLOSE_TIME")
    private LocalDateTime closeTime;

    /**
     * 結箱人員
     */
    @Schema(description = "結箱人員")
    @TableField("CLOSE_EMP_ID")
    private Integer closeEmpId;

    /**
     * 箱號序號
     */
    @TableField("LOT_SEQ")
    @Schema(description = "箱號序號")
    private Integer lotSeq;

    /**
     * 批次號
     */
    @TableField("LOT_NO")
    @Schema(description = "批次號")
    private String lotNo;

    /**
     * 等級
     */
    @Schema(description = "等級")
    @TableField("LEVEL_CODE")
    private String levelCode;

    @TableField("OPEN_TIME")
    private LocalDateTime openTime;

    @TableField("OPEN_EMP_ID")
    private Integer openEmpId;

    @TableField("OPEN_MEMO")
    private String openMemo;

    /**
     * 租户ID
     */
    @TableField("TENANT_ID")
    @Schema(description = "租户ID")
    private Integer tenantId;
}
