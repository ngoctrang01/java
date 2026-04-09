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
 * @date 2023-04-08 21:50:36
 */
@Data
@TableName("sys_qc_sampling_rule_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysQcSamplingRuleDetail extends Model<SysQcSamplingRuleDetail> {

    private static final long serialVersionUID = 1L;

	@TableId
    private Integer id;
    /**
     * 抽验规则ID
     */
    @Schema(description="抽验规则ID")
    private Integer samplingRuleId;

    /**
     * 抽样计划（暂时不使用）
     */
    @Schema(description="抽样计划（暂时不使用）")
    private Integer samplingId;

    /**
     * 批退批数*
     */
    @Schema(description="批退批数*")
    private Integer rejectCnt;

    /**
     * 允收批数*
     */
    @Schema(description="允收批数*")
    private Integer passCnt;

    /**
     * 连续批数*
     */
    @Schema(description="连续批数*")
    private Integer continueCnt;

    /**
     * 下一个抽样计划（暂时不使用）*
     */
    @Schema(description="下一个抽样计划（暂时不使用）*")
    private Integer nextSamplingId;

    /**
     * 抽验等级（0：正常、1：加严、2：减量、3：免检）*
     */
    @Schema(description="抽验等级（0：正常、1：加严、2：减量、3：免检）*")
    private String samplingLevel;

    /**
     * 下一个抽验等级（0：正常、1：加严、2：减量、3：免检）*
     */
    @Schema(description="下一个抽验等级（0：正常、1：加严、2：减量、3：免检）*")
    private String nextSamplingLevel;

    /**
     * 是否可用*
     */
    @Schema(description="是否可用*")
    private String enabled;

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
     * tenantId
     */
    @Schema(description="tenantId")
    private Integer tenantId;

}
