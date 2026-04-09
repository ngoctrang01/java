package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 不良現象紀錄表
 * </p>
 *
 * @author yzf
 * @since 2025-07-29
 */
@Getter
@Setter
@ToString
@TableName("g_sn_defect")
public class GSnDefect implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 不良流水號(由系統產生的唯一值,YYYYMMDDSSSSS)
     */
    @TableField("RECID")
    @Schema(description="不良流水號(由系統產生的唯一值,YYYYMMDDSSSSS)")
    private BigDecimal recid;

    /**
     * 內部序號
     */
    @Schema(description="內部序號")
    @TableField("SERIAL_NUMBER")
    private String serialNumber;

    /**
     * 工單號碼
     */
    @Schema(description="工單號碼")
    @TableField("WORK_ORDER")
    private String workOrder;

    /**
     * 機種
     */
    @TableField("PART_ID")
    @Schema(description="機種")
    private Integer partId;

    /**
     * 不良時間
     */
    @TableField("REC_TIME")
    @Schema(description="不良時間")
    private LocalDateTime recTime;

    /**
     * 不良現象代碼
     */
    @TableField("DEFECT_ID")
    @Schema(description="不良現象代碼")
    private Integer defectId;

    /**
     * 站別
     */
    @Schema(description="站別")
    @TableField("TERMINAL_ID")
    private Integer terminalId;

    /**
     * 製程別
     */
    @Schema(description="製程別")
    @TableField("PROCESS_ID")
    private Integer processId;

    /**
     * 區段別
     */
    @TableField("STAGE_ID")
    @Schema(description="區段別")
    private Integer stageId;

    /**
     * 線別
     */
    @Schema(description="線別")
    @TableField("PDLINE_ID")
    private Integer pdlineId;

    /**
     * 測試人員
     */
    @Schema(description="測試人員")
    @TableField("TEST_EMP_ID")
    private Long testEmpId;

    /**
     * 維修狀態(0:OK, 1:NG)
     */
    @TableField("RP_STATUS")
    @Schema(description="維修狀態(0:OK, 1:NG)")
    private String rpStatus;

    /**
     * 收到待修品時間
     */
    @TableField("RECEIVE_TIME")
    @Schema(description="收到待修品時間")
    private LocalDateTime receiveTime;

    /**
     * 不良數量
     */
    @Schema(description="不良數量")
    @TableField("DEFECT_QTY")
    private Integer defectQty;

    @TableField("RECEIVE_PROCESS")
    private Integer receiveProcess;

    @TableField("RECEIVE_EMP_ID")
    private Long receiveEmpId;

    @TableField("LOCATION")
    private String location;

    @TableField("ERR_POINT")
    private Integer errPoint;

    @TableField("DEFECT_SN_ID")
    private String defectSnId;

    /**
     * 备注
     */
    @TableField("REMARK")
    @Schema(description="备注")
    private String remark;

    @TableField("TENANT_ID")
    private Integer tenantId;

    /**
     * 是否维修
     */
    @TableField("status")
    @Schema(description="是否维修")
    private String status;
}
