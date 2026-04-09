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
 * 收料送检批
 *
 * @author pig
 * @date 2023-05-08 15:56:02
 */
@Data
@TableName("qms_iqc_lot")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "收料送检批")
public class QmsIqcLotEntity extends Model<QmsIqcLotEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* 主键id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="主键id")
    private Integer id;

	/**
	* 检验批次号
	*/
	@NotBlank(message = "检验批次号不能为空")
    @Schema(description="检验批次号")
    private String lotNo;

	/**
	* 料号ID（sys_part）
	*/
	@NotNull(message = "料号ID（sys_part）不能为空")
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	* 版本
	*/
    @Schema(description="版本")
    private String version;

	/**
	* 供应商ID（sys_vendor）
	*/
	@NotNull(message = "供应商ID（sys_vendor）不能为空")
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* PO单号
	*/
    @Schema(description="PO单号")
    private String poNo;

	/**
	* 收料单ID（wms_rtno）
	*/
	@NotNull(message = "收料单ID（wms_rtno）不能为空")
    @Schema(description="收料单ID（wms_rtno）")
    private Integer rtId;

	/**
	* 收料单项次
	*/
    @Schema(description="收料单项次")
    private Integer rtSeq;

	/**
	* 抽检计划ID
	*/
    @Schema(description="抽检计划ID")
    private Integer samplingId;

	/**
	* 批次大小（数量）
	*/
	@NotNull(message = "批次大小（数量）不能为空")
    @Schema(description="批次大小（数量）")
    private Integer lotSize;

	/**
	* OK数量
	*/
    @Schema(description="OK数量")
    private Integer passQty;

	/**
	* NG数量
	*/
    @Schema(description="NG数量")
    private Integer failQty;

	/**
	* 检查结果
	*/
    @Schema(description="检查结果")
    private String qcResult;

	/**
	* 重缺批退数量
	*/
    @Schema(description="重缺批退数量")
    private Integer criticalQty;

	/**
	* 主缺批退数量
	*/
    @Schema(description="主缺批退数量")
    private Integer majorQty;

	/**
	* 次缺批退数量
	*/
    @Schema(description="次缺批退数量")
    private Integer minorQty;

	/**
	* 状态(0:创建,1:PartLinking,2:准备,3:检查重,5:Hold)
	*/
    @Schema(description="状态(0:创建,1:PartLinking,2:准备,3:检查重,5:Hold)")
    private Integer status;

	/**
	* 开始时间
	*/
    @Schema(description="开始时间")
    private LocalDateTime startTime;

	/**
	* 结束时间
	*/
    @Schema(description="结束时间")
    private LocalDateTime endTime;

	/**
	* 批次备注
	*/
    @Schema(description="批次备注")
    private String lotMemo;

	/**
	* 检验种类（(0:By Lot,1:By Piece)）
	*/
    @Schema(description="检验种类（(0:By Lot,1:By Piece)）")
    private Integer inspType;

	/**
	* Hold标记
	*/
    @Schema(description="Hold标记")
    private String holdFlag;

	/**
	* Hold时间
	*/
    @Schema(description="Hold时间")
    private LocalDateTime holdTime;

	/**
	* 进料数量
	*/
    @Schema(description="进料数量")
    private Integer stockinQty;

	/**
	* 进料时间
	*/
    @Schema(description="进料时间")
    private LocalDateTime stockinTime;

	/**
	* 允收数量
	*/
    @Schema(description="允收数量")
    private Integer receiveQty;

	/**
	* 周期
	*/
    @Schema(description="周期")
    private String datecode;

	/**
	* 批次
	*/
    @Schema(description="批次")
    private String lot;

	/**
	* 批次等级
	*/
    @Schema(description="批次等级")
    private String lotLevel;
 
	/**
	* exceptionMemo
	*/
    @Schema(description="exceptionMemo")
    private String exceptionMemo;
 
	/**
	* mrbMemo
	*/
    @Schema(description="mrbMemo")
    private String mrbMemo;
 
	/**
	* createuserId
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createuserId")
    private Integer createuserId;
 
	/**
	* createTime
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateuserId
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateuserId")
    private Integer updateuserId;
 
	/**
	* updateTime
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

	/**
	* 租户id
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="租户id")
    private Integer tenantId;

}