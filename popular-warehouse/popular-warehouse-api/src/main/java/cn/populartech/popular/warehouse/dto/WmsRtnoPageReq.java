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
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 收料管理-收料单
 *
 * @author pig
 * @date 2023-04-27 19:57:27
 */
@Data
@Schema(description = "收料管理-收料单-分页查询请求")
public class WmsRtnoPageReq{

    @Schema(description="收料单编号")
    private String rtNo;

	@Schema(description="供应商代码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

    @Schema(description="是否可用Y/N")
    private String enabled;

    @Schema(description="状态（0：初始，1：收料中，2：收料完成）")
    private Integer status;

	@Schema(description="状态（0：初始，1：收料中，2：收料完成）")
	private List<Integer> statusIn;


}