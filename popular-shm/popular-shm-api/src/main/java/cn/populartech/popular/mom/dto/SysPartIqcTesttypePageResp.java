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

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * IQC测试项目管理-大项表单
 *
 * @author pig
 * @date 2023-04-25 17:31:14
 */
@Data
@Schema(description = "IQC测试项目管理-大项表单分页查询返回")
public class SysPartIqcTesttypePageResp {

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
	 * 测试类型名称
	 */
	@Schema(description="检验项目-大项名称 sys_test_item_type")
	private String itemTypeName;

	/**
	 * 测试类型代码
	 */
	@Schema(description="检验项目-大项代码 sys_test_item_type")
	private String itemTypeCode;

	/**
	 * 抽验计划ID（sys_qc_sampling_plan）
	 */
	@Schema(description="抽验计划ID（sys_qc_sampling_plan）")
	private Integer samplingId;

	@Schema(description="计划类型（名称）sys_qc_sampling_plan ")
	private String samplingType;

	@Schema(description="是否有效（Y/N）")
	private String enabled;

}