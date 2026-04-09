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

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * @date 2023-04-08 21:51:42
 */
@Data
@TableName("sys_qc_sampling_plan")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysQcSamplingPlan extends Model<SysQcSamplingPlan> {

    private static final long serialVersionUID = 1L;

    /**
     * 计划ID
     */
    @TableId
    @Schema(description="计划ID")
    private Integer samplingId;

    /**
     * 计划类型（名称）
     */
	@ExcelProperty("抽验计划")
	@Schema(description="计划类型（名称）")
    private String samplingType;

    /**
     * 计划描述
     */
	@ExcelProperty("计划描述")
    @Schema(description="计划描述")
    private String samplingDesc;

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
     * 是否可用（可用、停用）
     */
	@ExcelProperty(value = "是否可用")
    @Schema(description="是否可用（可用、停用）")
    private String enabled;

    /**
     * tenantId
     */
    @Schema(description="tenantId")
    private Integer tenantId;

}
