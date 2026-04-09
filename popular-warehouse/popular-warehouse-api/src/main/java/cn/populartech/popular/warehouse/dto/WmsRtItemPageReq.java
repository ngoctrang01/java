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

package cn.populartech.popular.warehouse.dto;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

import java.time.LocalDateTime;

/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@Data
@Schema(description = "收料管理-收料单-项次-分页查询")
public class WmsRtItemPageReq {

    private static final long serialVersionUID = 1L;

	/**
	* RT单ID
	*/
    @Schema(description="RT单ID")
    private Integer rtId;

	/**
	* 项次（序号）
	*/
    @Schema(description="项次（序号）")
    private Integer rtSeq;

	/**
	* 料号 ID（sys_part）
	*/
//
//    @Schema(description="料号 ID（sys_part）")
//    private Integer partId;

	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;

	/**
	* 状态（0：初始，1：收料中，2：收料完成）
	*/
    @Schema(description="状态（0：初始，1：收料中，2：收料完成）")
    private Integer status;



}