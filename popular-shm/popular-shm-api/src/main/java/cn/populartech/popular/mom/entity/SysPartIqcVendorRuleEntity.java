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

import java.time.LocalDateTime;

/**
 * IQC测试项目管理
 *
 * @author mojianyue
 * @date 2023-04-24 15:43:29
 */
@Data
@TableName("sys_part_iqc_vendor_rule")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "IQC测试项目管理")
public class SysPartIqcVendorRuleEntity extends Model<SysPartIqcVendorRuleEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* 关联ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="关联ID")
    private Integer recid;

	/**
	* 料号ID（sys_part）
	*/

    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* 抽验规则ID（sys_qc_sampling_rule）
	*/
    @Schema(description="抽验规则ID（sys_qc_sampling_rule）")
    private Integer samplingRuleId;

	/**
	* 是否默认（Y/N）
	*/
    @Schema(description="是否默认（Y/N）")
    private String defaultFlag;

	/**
	* 是否有效
	*/
    @Schema(description="是否有效（Y/N）")
    private String enabled;

	@Schema(description="制程ID")
	private Integer processId;

	@Schema(description="抽验计划ID")
	private Integer samplingId;
 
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