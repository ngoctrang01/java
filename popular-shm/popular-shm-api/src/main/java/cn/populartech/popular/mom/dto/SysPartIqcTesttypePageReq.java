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

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * IQC测试项目管理-大项表单
 *
 * @author pig
 * @date 2023-04-25 17:31:14
 */
@Data
@Schema(description = "IQC测试项目管理-大项表单分页查询参数")
public class SysPartIqcTesttypePageReq{

	@Schema(description="关联ID（sys_part_iqc_vendor_rule）")
	@NotNull(message = "关联ID（sys_part_iqc_vendor_rule）不能为空")
	private Integer recid;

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

	@Schema(description="是否有效（Y/N）")
	private String enabled;


}