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

package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@Data
@Schema(description = "收料管理-收料单-项次-分页查询")
public class AppWmsRtItemPageReq {

	/**
	* RT单ID
	*/
	@NotNull(message = "RT单ID不能为空")
    @Schema(description="RT单ID")
    private Integer rtId;


}