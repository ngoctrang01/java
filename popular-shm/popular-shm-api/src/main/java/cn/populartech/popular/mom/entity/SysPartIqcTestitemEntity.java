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

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * IQC测试项目管理-小项表单
 *
 * @author pig
 * @date 2023-04-25 23:23:48
 */
@Data
@TableName("sys_part_iqc_testitem")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "IQC测试项目管理-小项表单")
public class SysPartIqcTestitemEntity extends Model<SysPartIqcTestitemEntity> {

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
	@NotNull(message = "关联ID（sys_part_iqc_vendor_rule）不能为空")
    private Integer recid;

	/**
	* 测试项目ID（sys_test_item）
	*/
    @Schema(description="测试项目ID（sys_test_item）")
	@NotNull(message = "测试项目ID（sys_test_item）不能为空")
    private Integer itemId;


    @Schema(description="测试类型ID（sys_test_item_type） ")
	@NotNull(message = "测试类型ID（sys_test_item_type） 不能为空")
    private Integer itemTypeId;

	/**
	* 规格上限
	*/
    @Schema(description="规格上限")
//	@NotNull(message = "规格上限不能为空")
    private BigDecimal upperLimit;

	/**
	* 规格下限
	*/
    @Schema(description="规格下限")
//	@NotNull(message = "规格下限不能为空")
    private BigDecimal lowerLimit;

	/**
	* 中心线
	*/
    @Schema(description="中心线")
//	@NotNull(message = "中心线不能为空")
    private BigDecimal middleLimit;

	/**
	* 管控上限
	*/
    @Schema(description="管控上限")
//	@NotNull(message = "管控上限不能为空")
    private BigDecimal upperControlLimit;

	/**
	* 管控下限
	*/
    @Schema(description="管控下限")
//	@NotNull(message = "管控下限不能为空")
    private BigDecimal lowerControlLimit;

	/**
	* 单位
	*/
    @Schema(description="单位")
//	@NotNull(message = "单位不能为空")
    private String unit;

	/**
	* 排序索引
	*/
    @Schema(description="排序索引")
//	@NotNull(message = "排序索引不能为空")
    private String sortIndex;
 
	/**
	* enabled
	*/
    @Schema(description="enabled")
	@NotNull(message = "enabled不能为空")
    private String enabled;
 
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


	private String standard;

}