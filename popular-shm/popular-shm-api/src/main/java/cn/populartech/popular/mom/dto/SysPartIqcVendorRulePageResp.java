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

package cn.populartech.popular.mom.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * IQC测试项目管理
 *
 * @author mojianyue
 * @date 2023-04-24 15:43:29
 */
@Data
@Schema(description = "IQC测试项目管理-分页查询结果")
public class SysPartIqcVendorRulePageResp {

    @Schema(description="关联ID")
    private Integer recid;


    @Schema(description="料号ID（sys_part）", required = true)
    private Integer partId;

	@Schema(description="料号")
	private String partNo;

	private String partDesc;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）", required = true)
    private Integer vendorId;

	@Schema(description="供应商代码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

	/**
	* 抽验规则ID（sys_qc_sampling_rule）
	*/
    @Schema(description="抽验规则ID（sys_qc_sampling_rule）", required = true)
    private Integer samplingRuleId;

	@Schema(description="抽样规则名称*&")
	private String samplingRuleName;

	/**
	* 是否默认（Y/N）
	*/
    @Schema(description="是否默认（Y/N）", required = true)
    private String defaultFlag;

	/**
	* 是否有效
	*/
    @Schema(description="是否有效", required = true)
    private String enabled;

	@Schema(description="制程ID")
	private Integer processId;

	@Schema(description = "制程名称")
	private String processName;

	@Schema(description="抽验计划ID")
	private Integer samplingId;

	@Schema(description = "计划类型（名称）")
	private String samplingType;



}