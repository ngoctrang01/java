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

import com.baomidou.mybatisplus.annotation.IdType;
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
 * @date 2023-04-13 22:45:31
 */
@Data
@TableName("sys_qc_sampling_plan_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysQcSamplingPlanDetail extends Model<SysQcSamplingPlanDetail> {

    private static final long serialVersionUID = 1L;

	@TableId(type = IdType.ASSIGN_ID)
	@Schema(description="SAMPLING_DETAIL_ID")
	private Integer samplingDetailId;
    /**
     * 计划ID
     */
    @Schema(description="计划ID")
    private Integer samplingId;

    /**
     * 批量范围下限*
     */
    @Schema(description="批量范围下限*")
    private Integer minLotSize;

    /**
     * 批量范围上限*
     */
    @Schema(description="批量范围上限*")
    private Integer maxLotSize;

    /**
     * 抽样数量*
     */
    @Schema(description="抽样数量*")
    private Integer sampleSize;

    /**
     * 重缺批退标准*
     */
    @Schema(description="重缺批退标准*")
    private Integer criticalRejectQty;

    /**
     * 主缺批退标准*
     */
    @Schema(description="主缺批退标准*")
    private Integer majorRejectQty;

    /**
     * 次缺批退标准*
     */
    @Schema(description="次缺批退标准*")
    private Integer minorRejectQty;

    /**
     * 抽验计划等级（0：正常、1：加严、2：减量、3：免检）*
     */
    @Schema(description="抽验计划等级（0：正常、1：加严、2：减量、3：免检）*")
    private String samplingLevel;

    /**
     * 单位（0：Qty,1:%,默认为0）*
     */
    @Schema(description="单位（0：Qty,1:%,默认为0）*")
    private String samplingUnit;

    /**
     * createUseerid
     */
    @Schema(description="createUseerid")
    private Integer createUseerid;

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

}
