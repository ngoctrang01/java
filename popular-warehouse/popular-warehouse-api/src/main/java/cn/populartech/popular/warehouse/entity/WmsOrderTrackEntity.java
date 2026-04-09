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

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 单据扫码记录
 *
 * @author pig
 * @date 2023-05-06 22:44:53
 */
@Data
@TableName("wms_order_track")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单据扫码记录")
public class WmsOrderTrackEntity extends Model<WmsOrderTrackEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer groupId;

	/**
	* 单据号(在 wms_rtno中为RT_NO,在wms_order表中为ORDER_NO)
	*/
    @Schema(description="单据号(在 wms_rtno中为RT_NO,在wms_order表中为ORDER_NO)")
    private String orderNo;

	/**
	* 项次
	*/
    @Schema(description="项次")
    private Integer itemSeq;

	/**
	* 料号ID（sys_part）
	*/
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	* 料卷号(wms_reel)
	*/
    @Schema(description="料卷号(wms_reel)")
    private String reelNo;

	/**
	* 大板号(g_w_panel)
	*/
    @Schema(description="大板号(g_w_panel)")
    private String panelNo;

	/**
	* 彩盒号(g_wo_box)
	*/
    @Schema(description="彩盒号(g_wo_box)")
    private String boxNo;

	/**
	* 外箱号(g_wo_carton)
	*/
    @Schema(description="外箱号(g_wo_carton)")
    private String cartonNo;

	/**
	* 栈板号(g_wo_pallet)
	*/
    @Schema(description="栈板号(g_wo_pallet)")
    private String palletNo;

	/**
	* 数量
	*/
    @Schema(description="数量")
    private Integer qty;

	/**
	* 原仓库ID(wms_warehouse)
	*/
    @Schema(description="原仓库ID(wms_warehouse)")
    private Integer sourceWhid;

	/**
	* 原储位ID(wms_location)
	*/
    @Schema(description="原储位ID(wms_location)")
    private Integer sourceLocid;

	/**
	* 目标仓ID(wms_warehouse)
	*/
    @Schema(description="目标仓ID(wms_warehouse)")
    private Long targetWhid;

	/**
	* 目标储位 ID(wms_location)
	*/
    @Schema(description="目标储位 ID(wms_location)")
    private Integer targetLocid;

	/**
	* 周期
	*/
    @Schema(description="周期")
    private String datecode;

	/**
	* 批次
	*/
    @Schema(description="批次")
    private String lotNo;

	/**
	* 状态（0：刷入，1：提交）
	*/
    @Schema(description="状态（0：刷入，1：提交）")
    private Integer status;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* 客户ID(sys_customer)
	*/
    @Schema(description="客户ID(sys_customer)")
    private Integer customerId;

	/**
	* 扫描员工ID
	*/
    @Schema(description="扫描员工ID")
    private Integer scanUserid;

	/**
	* 扫描时间
	*/
    @Schema(description="扫描时间")
    private LocalDateTime scanTime;

	/**
	* 提交员工ID
	*/
    @Schema(description="提交员工ID")
    private Integer commitUserid;

	/**
	* 提交时间
	*/
    @Schema(description="提交时间")
    private LocalDateTime commitTime;

	/**
	 * 原仓库调拨数量
	 */
	@Schema(description="原仓库调拨数量")
	private Integer sourceQty;

	/**
	 * 调拨原仓库扫描人
	 */
	@Schema(description="调拨原仓库扫描人")
	private Integer sourceScanUserid;

	/**
	 * 原仓库调拨扫描时间
	 */
	@Schema(description="原仓库调拨扫描时间")
	private LocalDateTime sourceScanTime;

	/**
	 * 原仓库提交人
	 */
	@Schema(description="原仓库提交人")
	private Integer sourceCommitUserid;

	/**
	 * 原仓库提交时间
	 */
	@Schema(description="原仓库提交时间")
	private LocalDateTime sourceCommitTime;


	@Schema(description="单据来源 0=来源wms_order(默认)，1=来源wms_rtno")
	private Integer orderSource;


	/**
	* 租户ID
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="租户ID")
    private Integer tenantId;

}