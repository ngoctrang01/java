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
@TableName("g_pack_pallet")
@Schema(description = "栈板对象")
public class GPackPallet implements Serializable {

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
     * 棧板號
     */
    @Schema(description = "棧板號")
    @TableField("PALLET_NO")
    private String palletNo;

    /**
     * 棧板狀況(N:未滿,Y:已滿)
     */
    @TableField("CLOSE_FLAG")
    @Schema(description = "棧板狀況(N:未滿,Y:已滿)")
    private String closeFlag;

    /**
     * 站別
     */
    @Schema(description = "站別")
    @TableField("TERMINAL_ID")
    private Integer terminalId;

    @TableField("CREATE_EMP_ID")
    private Integer createEmpId;

    @TableField("CREATE_TIME")
    private LocalDateTime createTime;

    @TableField("PKSPEC_ID")
    private Integer pkspecId;

    @TableField("CLOSE_TIME")
    private LocalDateTime closeTime;

    @TableField("CLOSE_EMP_ID")
    private Integer closeEmpId;

    @TableField("OPEN_TIME")
    private LocalDateTime openTime;

    @TableField("OPEN_EMP_ID")
    private Integer openEmpId;

    @TableField("OPEN_MEMO")
    private String openMemo;
}
