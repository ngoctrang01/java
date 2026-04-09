package cn.populartech.popular.mom.dto;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WmsInputDetailDto {
    private static final long serialVersionUID = 1L;

    /**
     * 入库单详情id
     */
    @TableId(type = IdType.AUTO)
    @Schema(description="入库单详情id")
    private Long inputDetailId;

    /**
     * 入库单编号
     */
    @Schema(description="入库单编号")
    private Long inputId;

    /**
     * 入库单据号
     */
    @Schema(description="入库单据号")
    private String inputOrderNo;


    /**
     * 型体编号
     */
    @Schema(description="型体编号")
    private Long shapeId;

    /**
     * 颜色编号
     */
    @Schema(description="颜色编号")
    private Long colorId;

    /**
     * 尺寸编号
     */
    @Schema(description="尺寸编号")
    private Long sizeId;

    /**
     * 部位编号
     */
    @Schema(description="部位编号")
    private Long artId;

    /**
     * 入库数量
     */
    @Schema(description="入库数量")
    private Integer inputQty;

    /**
     * 是否可用
     */
    @Schema(description="是否可用")
    private String enabled;

    /**
     * 状态
     */
    @Schema(description="状态")
    private String status;

    /**
     * createBy
     */
    @Schema(description="createBy")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;

    /**
     * createTime
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateBy
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateBy")
    private String updateBy;

    /**
     * updateTime
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description="租户ID")
    private Long tenantId;

    /**
     * 部门编号
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description="部门编号")
    private Long deptId;
}
