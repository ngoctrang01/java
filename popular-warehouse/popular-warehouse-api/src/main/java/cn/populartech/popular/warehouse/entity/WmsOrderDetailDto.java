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
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class WmsOrderDetailDto extends Model<WmsOrderDetailDto> {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
    private Integer id;

    /**
     * 单据ID（wms_order）
     */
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
    @Schema(description="序号*")
    private Integer itemSeq;

    /**
     * 料号 ID（sys_part）*
     */
    @Schema(description="料号 ID（sys_part）*")
    private Integer partId;

	/**
	 * 料号
	 */
	private String partNo;

	/**
	 * 料号名称
	 */
	private String partType;


	private List list;

	/**
	 * 源储位名称
	 */
	private String sourceLocationName;
	/**
	 * 源储位代码
	 */
	private String sourceLocationNo;
	/**
	 * 目标储位名称
	 */
	private String targetLocationName;
	/**
	 * 目标储位代码
	 */
	private String targetLocationNo;

    /**
     * 需求数量*
     */
    @Schema(description="需求数量*")
    private Integer issueQty;

    /**
     * 已操作数量
     */
    @Schema(description="已操作数量")
    private Integer actualQty;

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
    private String sourceWhid;

    /**
     * 源储位ID（wms_location）（按单需求决定是否编辑*）
     */
    @Schema(description="源储位ID（wms_location）（按单需求决定是否编辑*）")
    private String sourceLocid;

    /**
     * 目标仓别ID(wms_warehouse)（按单需求决定是否编辑*）
     */
    @Schema(description="目标仓别ID(wms_warehouse)（按单需求决定是否编辑*）")
    private String targetWhid;

    /**
     * 目标储位ID（wms_location）（按单需求决定是否编辑*）
     */
    @Schema(description="目标储位ID（wms_location）（按单需求决定是否编辑*）")
    private String targetLocid;

    /**
     * 备注*
     */
    @Schema(description="备注*")
    private String remark;

    /**
     * 是否有效*
     */
    @Schema(description="是否有效*")
    private String enabled;

    /**
     * 是否允许超发, Y:允许, N:不允许*
     */
    @Schema(description="是否允许超发, Y:允许, N:不允许*")
    private String overissueFlag;

    /**
     * 状态（0:准备 ;1：执行中；2：已完成）
     */
    @Schema(description="状态（0:准备 ;1：执行中；2：已完成）")
    private Integer status;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private Integer createUserid;

    /**
     * createTime
     */
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
    @Schema(description="updateUserid")
    private Integer updateUserid;

    /**
     * updateTime
     */
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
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
