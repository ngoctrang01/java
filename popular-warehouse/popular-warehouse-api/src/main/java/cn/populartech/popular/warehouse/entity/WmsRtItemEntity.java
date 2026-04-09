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
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@Data
@TableName("wms_rt_item")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "收料管理-收料单-项次")
public class WmsRtItemEntity extends Model<WmsRtItemEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* RT单ID
	*/
	@NotNull(message = "RT单ID不能为空")
    @Schema(description="RT单ID")
    private Integer rtId;

	/**
	* 项次（序号）
	*/
	@NotNull(message = "项次（序号）不能为空")
    @Schema(description="项次（序号）")
    private Integer rtSeq;

	/**
	* 料号 ID（sys_part）
	*/
	@NotNull(message = "料号不能为空")
    @Schema(description="料号 ID（sys_part）")
    private Integer partId;

	/**
	* 料号版本
	*/
//	@NotBlank(message = "料号版本不能为空")
    @Schema(description="料号版本")
    private String partVersion;

	/**
	* DateCode
	*/
//	@NotBlank(message = "DateCode不能为空")
    @Schema(description="DateCode")
    private String datecode;

	/**
	* 应收数量
	*/
	@NotNull(message = "应收数量不能为空")
    @Schema(description="应收数量")
    private Integer incomingQty;

	/**
	* 状态（0：初始，1：收料中，2：收料完成）
	*/
	@NotNull(message = "状态（0：初始，1：收料中，2：收料完成）不能为空")
    @Schema(description="状态（0：初始，1：收料中，2：收料完成）")
    private Integer status;

	/**
	* IQC检验批次号
	*/
//	@NotBlank(message = "IQC检验批次号不能为空")
    @Schema(description="IQC检验批次号")
    private String lotNo;

	/**
	* 供应商批次
	*/
//	@NotBlank(message = "供应商批次不能为空")
    @Schema(description="供应商批次")
    private String vendorLotno;

	/**
	* 供应商料号
	*/
    @Schema(description="供应商料号")
    private String vendorPartno;

	/**
	* 是否有效
	*/
	@NotBlank(message = "是否有效不能为空")
    @Schema(description="是否有效Y/N ")
    private String enabled;

	/**
	* 已收数量
	*/
    @Schema(description="已收数量")
    private Integer receiveQty;

	/**
	* 拒收数量
	*/
    @Schema(description="拒收数量")
    private Integer rejectQty;
 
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

}