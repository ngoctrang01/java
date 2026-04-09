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
 * @since 2025-07-21
 */
@Getter
@Setter
@ToString
@TableName("g_qc_lot")
@Schema(description = "")
public class GQcLot implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 检验批次
     */
    @TableField("qc_lotno")
    @Schema(description = "检验批次")
    private String qcLotno;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    /**
     * 批次大小
     */
    @TableField("lot_size")
    @Schema(description = "批次大小")
    private Integer lotSize;

    /**
     * 样本数
     */
    @Schema(description = "样本数")
    @TableField("sampling_size")
    private Integer samplingSize;

    /**
     * Ok数量
     */
    @TableField("pass_qty")
    @Schema(description = "Ok数量")
    private Integer passQty;

    /**
     * NG数量
     */
    @TableField("fail_qty")
    @Schema(description = "NG数量")
    private Integer failQty;

    /**
     * 检验结果（0：允收（Pass） 1：批退(Reject)  2.特采(Wave)）
     */
    @TableField("qc_result")
    @Schema(description = "检验结果（0：允收（Pass） 1：批退(Reject)  2.特采(Wave)）")
    private String qcResult;

    @TableField("ng_cnt")
    private Integer ngCnt;

    /**
     * 途程ID（sys_route）
     */
    @TableField("route_id")
    @Schema(description = "途程ID（sys_route）")
    private Integer routeId;

    /**
     * 线别ID（sys_pdline）
     */
    @TableField("pdline_id")
    @Schema(description = "线别ID（sys_pdline）")
    private Integer pdlineId;

    /**
     * 区段ID(stage_id)
     */
    @TableField("stage_id")
    @Schema(description = "区段ID(stage_id)")
    private Integer stageId;

    /**
     * 制程ID(process_id)
     */
    @TableField("process_id")
    @Schema(description = "制程ID(process_id)")
    private Integer processId;

    /**
     * 站点ID(terminal_id)
     */
    @TableField("terminal_id")
    @Schema(description = "站点ID(terminal_id)")
    private Integer terminalId;

    /**
     * 客户ID（sys_customer）
     */
    @TableField("customer_id")
    @Schema(description = "客户ID（sys_customer）")
    private Integer customerId;

    /**
     * 料号ID（sys_part）
     */
    @TableField("part_id")
    @Schema(description = "料号ID（sys_part）")
    private Integer partId;

    /**
     * 工单（g_wo_base）
     */
    @TableField("work_order")
    @Schema(description = "工单（g_wo_base）")
    private String workOrder;

    /**
     * 拒收原因
     */
    @Schema(description = "拒收原因")
    @TableField("reject_reason")
    private String rejectReason;

    /**
     * 班别
     */
    @TableField("shift")
    @Schema(description = "班别")
    private String shift;

    @TableField("shift_date")
    private String shiftDate;

    @TableField("reject_process_id")
    private Integer rejectProcessId;

    /**
     * 抽验计划ID（sys_qc_sampling_plan）
     */
    @TableField("sampling_plan_id")
    @Schema(description = "抽验计划ID（sys_qc_sampling_plan）")
    private Integer samplingPlanId;

    /**
     * 检验员工ID(sys_user)
     */
    @TableField("insp_empid")
    @Schema(description = "检验员工ID(sys_user)")
    private Integer inspEmpid;

    @TableField("lot_memo")
    private String lotMemo;

    /**
     * 抽检类型（0:IQC 1：FAI 首件 2:IPQC 3：OQC 4:FQC ）
     */
    @TableField("qc_type")
    @Schema(description = "抽检类型（0:IQC 1：FAI 首件 2:IPQC 3：OQC 4:FQC ）")
    private String qcType;

    /**
     * 是否可用
     */
    @TableField("enabled")
    @Schema(description = "是否可用")
    private String enabled;

    /**
     * 抽验等级(sys_qc_sampling_rule)
     */
    @TableField("sampling_level")
    @Schema(description = "抽验等级(sys_qc_sampling_rule)")
    private String samplingLevel;

    @TableField("clear_sn_qty")
    private Integer clearSnQty;

    @TableField("waive_no")
    private String waiveNo;

    @TableField("pallet_receive_time")
    private LocalDateTime palletReceiveTime;
}
