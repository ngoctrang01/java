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
@TableName("g_pack_box")
@Schema(description = "内箱对象")
public class GPackBox implements Serializable {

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
     * 彩盒號碼
     */
    @TableField("BOX_NO")
    @Schema(description = "彩盒號碼")
    private String boxNo;

    /**
     * 彩盒狀況(N:未滿,Y:已滿)
     */
    @TableField("CLOSE_FLAG")
    @Schema(description = "彩盒狀況(N:未滿,Y:已滿)")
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

    @TableField("PKSPEC_ID")
    private Integer pkspecId;

    @TableField("CLOSE_EMP_ID")
    private Integer closeEmpId;

    @TableField("CLOSE_TIME")
    private LocalDateTime closeTime;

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
