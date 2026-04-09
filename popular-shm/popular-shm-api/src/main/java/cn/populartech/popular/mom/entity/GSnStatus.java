package cn.populartech.popular.mom.entity;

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
 * 成品编号
 * </p>
 *
 * @author yzf
 * @since 2025-07-18
 */
@Getter
@Setter
@ToString
@TableName("g_sn_status")
@Schema(description = "成品编号")
public class GSnStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工单号
     */
    @Schema(description = "工单号")
    @TableField("WORK_ORDER")
    private String workOrder;

    /**
     * 产品序号（SN）
     */
    @TableField("SERIAL_NUMBER")
    @Schema(description = "产品序号（SN）")
    @TableId
    private String serialNumber;

    /**
     * 料号ID（sys_part，工单对应的料号）
     */
    @TableField("PART_ID")
    @Schema(description = "料号ID（sys_part，工单对应的料号）")
    private Integer partId;

    /**
     * 版本（SN版本，默认N/A）
     */
    @TableField("VERSION")
    @Schema(description = "版本（SN版本，默认N/A）")
    private String version;

    /**
     * 途程ID（sys_route）
     */
    @TableField("ROUTE_ID")
    @Schema(description = "途程ID（sys_route）")
    private Integer routeId;

    /**
     * 线别ID（sys_pdline）
     */
    @TableField("PDLINE_ID")
    @Schema(description = "线别ID（sys_pdline）")
    private Integer pdlineId;

    /**
     * 区段ID（sys_stage）
     */
    @TableField("STAGE_ID")
    @Schema(description = "区段ID（sys_stage）")
    private Integer stageId;

    /**
     * 制程ID（sys_process）
     */
    @TableField("PROCESS_ID")
    @Schema(description = "制程ID（sys_process）")
    private Integer processId;

    /**
     * 站点ID（sys_terminal）
     */
    @TableField("TERMINAL_ID")
    @Schema(description = "站点ID（sys_terminal）")
    private Integer terminalId;

    /**
     * 下一个制程（sys_process,对应途程中，下一个需要过站的制程ID）
     */
    @TableField("NEXT_PROCESS")
    @Schema(description = "下一个制程（sys_process,对应途程中，下一个需要过站的制程ID）")
    private Integer nextProcess;

    /**
     * 状态（默认0，0：良品、OK过站，1：待维修NG过站）
     */
    @TableField("CURRENT_STATUS")
    @Schema(description = "状态（默认0，0：良品、OK过站，1：待维修NG过站）")
    private String currentStatus;

    /**
     * 工作状态（0：正常，1：报废）
     */
    @TableField("WORK_FLAG")
    @Schema(description = "工作状态（0：正常，1：报废）")
    private String workFlag;

    /**
     * 进入制程时间
     */
    @Schema(description = "进入制程时间")
    @TableField("IN_PROCESS_TIME")
    private LocalDateTime inProcessTime;

    /**
     * 离开制程时间
     */
    @Schema(description = "离开制程时间")
    @TableField("OUT_PROCESS_TIME")
    private LocalDateTime outProcessTime;

    /**
     * 进入生产线时间
     */
    @Schema(description = "进入生产线时间")
    @TableField("IN_PDLINE_TIME")
    private LocalDateTime inPdlineTime;

    /**
     * 下线时间
     */
    @Schema(description = "下线时间")
    @TableField("OUT_PDLINE_TIME")
    private LocalDateTime outPdlineTime;

    /**
     * ECN次数
     */
    @TableField("ENC_CNT")
    @Schema(description = "ECN次数")
    private Integer encCnt;

    /**
     * 内盒号
     */
    @TableField("BOX_NO")
    @Schema(description = "内盒号")
    private String boxNo;

    /**
     * 外箱号
     */
    @Schema(description = "外箱号")
    @TableField("CARTON_NO")
    private String cartonNo;

    /**
     * 栈板号
     */
    @Schema(description = "栈板号")
    @TableField("PALLET_NO")
    private String palletNo;

    /**
     * 货柜号
     */
    @Schema(description = "货柜号")
    @TableField("CONTAINER")
    private String container;

    /**
     * 抽检批次
     */
    @TableField("QC_NO")
    @Schema(description = "抽检批次")
    private String qcNo;

    /**
     * 抽检结果
     */
    @TableField("QC_RESULT")
    @Schema(description = "抽检结果")
    private String qcResult;

    /**
     * 客户ID（sys_customer）
     */
    @TableField("CUSTOMER_ID")
    @Schema(description = "客户ID（sys_customer）")
    private Integer customerId;

    /**
     * 保固期限
     */
    @TableField("WARRANTY")
    @Schema(description = "保固期限")
    private LocalDateTime warranty;

    /**
     * 重工单号
     */
    @TableField("REWORK_NO")
    @Schema(description = "重工单号")
    private String reworkNo;

    /**
     * 员工ID（sys_user）
     */
    @TableField("EMP_ID")
    @Schema(description = "员工ID（sys_user）")
    private Long empId;

    /**
     * 出货单ID（sys_ship）
     */
    @TableField("SHIPPING_ID")
    @Schema(description = "出货单ID（sys_ship）")
    private Integer shippingId;

    /**
     * 客户序号（CSN）
     */
    @TableField("CUSTOMER_SN")
    @Schema(description = "客户序号（CSN）")
    private String customerSn;

    /**
     * WIP制程
     */
    @Schema(description = "WIP制程")
    @TableField("WIP_PROCESS")
    private Integer wipProcess;

    /**
     * WIP数量
     */
    @TableField("WIP_QTY")
    @Schema(description = "WIP数量")
    private Integer wipQty;

    /**
     * 板边号
     */
    @TableField("PANEL_NO")
    @Schema(description = "板边号")
    private String panelNo;

    /**
     * 维修途程
     */
    @TableField("RP_ROUTE")
    @Schema(description = "维修途程")
    private String rpRoute;

    /**
     * 批量序号
     */
    @TableField("RC_NO")
    @Schema(description = "批量序号")
    private String rcNo;

    /**
     * Hold(0;正常，1：Hold)
     */
    @TableField("HOLD_FLAG")
    @Schema(description = "Hold(0;正常，1：Hold)")
    private String holdFlag;

    @TableField("TENANT_ID")
    private Integer tenantId;

    /**
     * 是否进行拆板
     */
    @TableField("SEPARATE")
    @Schema(description = "是否进行拆板")
    private String separate;

    @TableField("print_num")
    private Integer printNum;

    @TableField("print_time")
    private LocalDateTime printTime;
}
