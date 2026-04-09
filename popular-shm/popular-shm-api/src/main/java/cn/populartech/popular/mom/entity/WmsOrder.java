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

package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@Data
@TableName("wms_order")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class WmsOrder extends Model<WmsOrder> {

    private static final long serialVersionUID = 1L;

    /**
     * 单据ID
     */
    @TableId
    @Schema(description="单据ID")
    private Integer orderId;

    /**
     * 单据编号*&
     */
    @Schema(description="单据编号*&")
    private String orderNo;

    /**
     * 单据类型（wms_order_type_link_mvt）（不同的单据类型不一样）
     */
    @Schema(description="单据类型id（wms_order_type_link_mvt）（不同的单据类型不一样）")
    private Integer orderTypeId;

    /**
     * 单据备注*
     */
    @Schema(description="单据备注(盘点为盘点方案)")
    private String orderDesc;


	/**
	 * 单据备注*
	 */
	@Schema(description="类型 类型字段 (盘点：0=初盘 1=复盘)")
	private Integer type;

    /**
     * 关联单号
     */
    @Schema(description="关联单号")
    private String relationOrder;

    /**
     * 移动类型
     */
    @Schema(description="移动类型")
    private String mvt;

    /**
     * 供应商ID（sys_vendor）*&
     */
    @Schema(description="供应商ID（sys_vendor）*&")
    private Integer vendorId;

    /**
     * 单据状态(0：初始；1：执行；2：WMS提交完成；3：作废)&
     */
    @Schema(description="单据状态(0：初始；1：执行；2：WMS提交完成；3：作废)&")
    private String status;

    /**
     * 客户ID（sys_customer）*&
     */
    @Schema(description="客户ID（sys_customer）*&")
    private Integer customsId;

    /**
     * 单据关闭时间
     */
    @Schema(description="单据关闭时间")
    private LocalDateTime closeTime;

    /**
     * 是否可用*&
     */
    @Schema(description="是否可用*&")
    private String enabled;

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
	@Schema(description="仓库ID")
	private String warehouseId;

	/**
	 * 储位ID
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="储位ID")
	private String locationId;

	/**
	 * 储位ID
	 */
	@TableField(fill = FieldFill.INSERT)
	@Schema(description="盘点类型")
	private String pdType;

}
