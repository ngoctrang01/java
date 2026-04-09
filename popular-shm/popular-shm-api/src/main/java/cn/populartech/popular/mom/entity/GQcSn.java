package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @since 2025-07-24
 */
@Getter
@Setter
@ToString
@TableName("g_qc_sn")
public class GQcSn implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.ASSIGN_ID)
    private Integer id;

    /**
     * 检验批次号（g_qc_lot）
     */
    @TableField("qc_lotno")
    @Schema(description="检验批次号（g_qc_lot）")
    private String qcLotno;

    /**
     * 料号（sys_part）
     */
    @TableField("part_id")
    @Schema(description="料号（sys_part）")
    private Integer partId;

    /**
     * 工单（g_wo_base）
     */
    @TableField("work_order")
    @Schema(description="工单（g_wo_base）")
    private String workOrder;

    /**
     * SN（g_sn_status）
     */
    @TableField("serial_number")
    @Schema(description="SN（g_sn_status）")
    private String serialNumber;

    /**
     * 检验结果（0:PASS,1:REJECT）
     */
    @TableField("qc_result")
    @Schema(description="检验结果（0:PASS,1:REJECT）")
    private String qcResult;

    /**
     * 检验时间
     */
    @TableField("insp_time")
    @Schema(description="检验时间")
    private LocalDateTime inspTime;

    /**
     * 检验员工ID(sys_user)
     */
    @TableField("insp_emp_id")
    @Schema(description="检验员工ID(sys_user)")
    private Integer inspEmpId;

    /**
     * 抽检数量
     */
    @TableField("qc_cnt")
    @Schema(description="抽检数量")
    private Integer qcCnt;

    @TableField("condition_flag")
    private String conditionFlag;

    /**
     * 不良代码ID
     */
    @TableField("defect_id")
    @Schema(description="不良代码ID")
    private Integer defectId;

    /**
     * 不良等级0:Critical,1:Major,2:Minor
     */
    @TableField("defect_level")
    @Schema(description="不良等级0:Critical,1:Major,2:Minor")
    private String defectLevel;

    @TableField("shift")
    private String shift;

    @TableField("shift_date")
    private String shiftDate;

    @TableField("insp_qty")
    private Integer inspQty;

    /**
     * 唯一码（lot_no+part+item_type批次  料号  抽验大项三个的唯一码，关联G_SN_TESTITEM_DETAIL 录入小项的值）
     */
    @TableField("recid")
    @Schema(description="唯一码（lot_no+part+item_type批次  料号  抽验大项三个的唯一码，关联G_SN_TESTITEM_DETAIL 录入小项的值）")
    private String recid;

    @TableField("item_type_id")
    private Integer itemTypeId;

    @TableField("memo")
    private String memo;

    @TableField("memo_time")
    private LocalDateTime memoTime;

    @TableField("memo_userid")
    private Integer memoUserid;
}
