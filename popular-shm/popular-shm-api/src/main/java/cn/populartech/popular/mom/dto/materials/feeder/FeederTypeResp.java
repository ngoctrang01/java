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

package cn.populartech.popular.mom.dto.materials.feeder;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 飞达类型表
 *
 * @author pigx code generator
 * @date 2023-01-12 15:00:56
 */
@Data
@Schema(description = "飞达类型")
public class FeederTypeResp {

	/**
	 * 飞达类型ID
	 */
	@TableId
	@Schema(description="飞达类型ID")
	private Integer feederTypeId;

	/**
	 * 飞达类型
	 */
	@Schema(description="飞达类型")
	private String feederType;

	/**
	 * 类型描述
	 */
	@Schema(description="类型描述")
	private String feederTypeDesc;
}
