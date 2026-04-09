/*
 *    Copyright (c) 2018-2025, popular All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 * this list of conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright
 * notice, this list of conditions and the following disclaimer in the
 * documentation and/or other materials provided with the distribution.
 * Neither the name of the pig4cloud.com developer nor the names of its
 * contributors may be used to endorse or promote products derived from
 * this software without specific prior written permission.
 * Author: popular
 */

package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-17 16:45:46
 */
@Data
@TableName("wms_order_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单据子项(详情)")
public class WmsOrderDetail extends Model<WmsOrderDetail> {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId
    @Schema(description="主键ID")
    private Integer id;

    /**
     * 单据ID（wms_order）
     */
	//@NotNull(message = "单据ID不能为空")
    @Schema(description="单据ID（wms_order）")
    private Integer orderId;

    /**
     * 单据编号wms_order）
     */
    @Schema(description="单据编号wms_order）")
    private String orderNo;

    /**
     * 序号*
     */
	//@NotNull(message = "序号不能为空")
    @Schema(description="序号*")
    private Integer itemSeq;

    /**
     * 料号 ID（sys_part）*
     */
	@NotNull(message = "料号 ID（sys_part）不能为空")
    @Schema(description="料号 ID（sys_part）")
    private Integer partId;

    /**
     * 需求数量*
     */
	@NotNull(message = "需求数量不能为空")
    @Schema(description="需求数量")
    private BigDecimal issueQty;

    /**
     * 已操作数量
     */
    @Schema(description="已操作数量")
    private BigDecimal actualQty;

    /**
     * 工单号（g_wo_base）（按单需求决定是否编辑*）
     */
    @Schema(description="工单号（g_wo_base）（按单需求决定是否编辑*）")
    private String workOrder;

    /**
     * 线别ID（sys_pdline）（按单需求决定是否编辑*）
     */
    @Schema(description="线别ID（sys_pdline）（按单需求决定是否编辑*）")
    private String pdlineId;

    /**
     * 机台ID（sys_machine）（按单需求决定是否编辑*）
     */
    @Schema(description="机台ID（sys_machine）（按单需求决定是否编辑*）")
    private Integer machineId;

    /**
     * 站位（按单需求决定是否编辑*）
     */
    @Schema(description="站位（按单需求决定是否编辑*）")
    private String stationNo;

    /**
     * 制程ID（sys_process）（按单需求决定是否编辑*）
     */
    @Schema(description="制程ID（sys_process）（按单需求决定是否编辑*）")
    private Integer processId;

    /**
     * 源仓别ID（wms_warehouse））（按单需求决定是否编辑*）
     */
    @Schema(description="源仓别ID（wms_warehouse））（按单需求决定是否编辑*）")
    private Integer sourceWhid;

    /**
     * 源储位ID（wms_location）（按单需求决定是否编辑*）
     */
    @Schema(description="源储位ID（wms_location）（按单需求决定是否编辑*）")
    private Integer sourceLocid;

    /**
     * 目标仓别ID(wms_warehouse)（按单需求决定是否编辑*）
     */
    @Schema(description="目标仓别ID(wms_warehouse)（按单需求决定是否编辑*）")
    private Integer targetWhid;

    /**
     * 目标储位ID（wms_location）（按单需求决定是否编辑*）
     */
    @Schema(description="目标储位ID（wms_location）（按单需求决定是否编辑*）")
    private Integer targetLocid;

    /**
     * 备注*
     */
    @Schema(description="备注*")
    private String remark;

    /**
     * 是否有效*
     */
    @Schema(description="是否有效*")
	//@NotBlank(message = "是否有效不能为空")
    private String enabled;

    /**
     * 是否允许超发, Y:允许, N:不允许*
     */
    @Schema(description="是否允许超发, Y:允许, N:不允许*")
    private String overissueFlag;

    /**
     * 状态（0:准备 ;1：执行中；2：已完成）
     */
	@NotNull(message = "状态（0:准备 ;1：执行中；2：已完成）不能为空")
    @Schema(description="状态（0:准备 ;1：执行中；2：已完成）")
    private Integer status;

    /**
     * createUserid
     */
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createUserid")
    private Integer createUserid;

    /**
     * createTime
     */
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateUserid")
    private Integer updateUserid;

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
    private Integer tenantId;

	/**
	 * 仓库ID
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="仓库id")
	private Integer warehouseId;

	/**
	 * 仓库代码
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="仓库代码")
	private String warehouseNo;

	/**
	 * 仓库名称
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="仓库名称")
	private String warehouseName;

	/**
	 * 储位id
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="储位id")
	private Integer locationId;

}
