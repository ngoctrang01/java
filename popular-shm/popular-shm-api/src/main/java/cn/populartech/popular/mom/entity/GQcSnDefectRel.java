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

/**
 * <p>
 * 
 * </p>
 *
 * @author yzf
 * @since 2025-07-29
 */
@Getter
@Setter
@ToString
@TableName("g_qc_sn_defect_rel")
public class GQcSnDefectRel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @Schema(description="主键id")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 检验批次号（g_qc_lot）
     */
    @TableField("qc_lotno")
    @Schema(description="检验批次号（g_qc_lot）")
    private String qcLotno;

    /**
     * 內部序號
     */
    @Schema(description="內部序號")
    @TableField("SERIAL_NUMBER")
    private String serialNumber;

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
}
