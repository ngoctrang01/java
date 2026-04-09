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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * IQC测试项目管理-大项表单
 *
 * @author pig
 * @date 2023-04-25 17:31:14
 */
@Data
@TableName("sys_part_iqc_testtype")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "IQC测试项目管理-大项表单")
public class SysPartIqcTesttypeEntity extends Model<SysPartIqcTesttypeEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 关联ID（sys_part_iqc_vendor_rule）
	*/
    @Schema(description="关联ID（sys_part_iqc_vendor_rule）")
    private Integer recid;

	/**
	* 测试类型ID（sys_test_item_type）
	*/
    @Schema(description="测试类型ID（sys_test_item_type）")
    private Integer itemTypeId;

	/**
	* 抽验计划ID（sys_qc_sampling_plan）
	*/
    @Schema(description="抽验计划ID（sys_qc_sampling_plan）")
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
	* 是否有效
	*/
    @Schema(description="是否有效（Y/N）")
	@NotNull(message = "是否有效（Y/N）不能为空")
	@NotBlank(message = "是否有效（Y/N）不能为空")
    private String enabled;

	/**
	* 租户ID
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="租户ID")
    private Integer tenantId;

}