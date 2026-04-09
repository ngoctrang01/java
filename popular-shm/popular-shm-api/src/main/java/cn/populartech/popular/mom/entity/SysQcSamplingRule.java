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
 * @date 2023-04-08 21:49:52
 */
@Data
@TableName("sys_qc_sampling_rule")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysQcSamplingRule extends Model<SysQcSamplingRule> {

    private static final long serialVersionUID = 1L;

    /**
     * 抽验规则ID
     */
    @TableId
    @Schema(description="抽验规则ID")
    private Integer samplingRuleId;

    /**
     * 抽样规则名称*&
     */
    @Schema(description="抽样规则名称*&")
    private String samplingRuleName;

    /**
     * 描述*
     */
    @Schema(description="描述*")
    private String samplingRuleDesc;

    /**
     * 是否可用（停用、可用）*&
     */
    @Schema(description="是否可用（停用、可用）*&")
    private String enabled;

    /**
     * 是否预设（Y/N）*
     */
    @Schema(description="是否预设（Y/N）*")
    private String defaultFlag;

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
