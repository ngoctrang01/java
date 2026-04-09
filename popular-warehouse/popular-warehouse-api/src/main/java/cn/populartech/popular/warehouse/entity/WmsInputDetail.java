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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-15 21:53:21
 */
@Data
@TableName("wms_input_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class WmsInputDetail extends Model<WmsInputDetail> {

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
	 * 扫描数量
	 */
	@Schema(description="扫描数量")
	private Integer scanNum;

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
