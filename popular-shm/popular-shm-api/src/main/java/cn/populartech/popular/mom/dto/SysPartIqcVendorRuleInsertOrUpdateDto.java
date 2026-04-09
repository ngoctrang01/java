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
import org.springframework.util.StringUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * IQC测试项目管理
 *
 * @author mojianyue
 * @date 2023-04-24 15:43:29
 */
@Data
@Schema(description = "IQC测试项目管理-新增/修改")
public class SysPartIqcVendorRuleInsertOrUpdateDto {

    @Schema(description="关联ID")
    private Integer recid;


    @Schema(description="料号ID（sys_part） 搜 syspart 接口", required = true)
    private Integer partId;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）搜 sysvendor 接口 ", required = true)
    private Integer vendorId;

	/**
	* 抽验规则ID（sys_qc_sampling_rule）
	*/
    @Schema(description="抽验规则ID（sys_qc_sampling_rule） 搜 sysqcsamplingrule 接口", required = true)
    private Integer samplingRuleId;

	/**
	* 是否默认（Y/N）
	*/
    @Schema(description="是否默认（Y/N）", required = true)
    private String defaultFlag;

	/**
	* 是否有效
	*/
    @Schema(description="是否有效 （Y/N）", required = true)
    private String enabled;

    @Schema(description="制程ID")
    private Integer processId;

    @Schema(description="抽验计划ID")
    private Integer samplingId;

}