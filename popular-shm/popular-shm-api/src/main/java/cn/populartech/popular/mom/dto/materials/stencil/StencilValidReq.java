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

package cn.populartech.popular.mom.dto.materials.stencil;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-12 14:45:12
 */
@Data
@Schema(description = "钢网信息查询")
public class StencilValidReq {

    /**
     * stencilCode
     */
    @Schema(description="钢网编号")
    @NotBlank(message = "钢网编号不能为空")
    private String stencilCode;


    /**
     * cCell
     */
    @Schema(description="张力点3")
    @NotBlank(message = "张力点3不能为空")
    private Integer cCell;

    /**
     * eCell
     */
    @Schema(description="张力点5")
    @NotBlank(message = "张力点5不能为空")
    private Integer eCell;

    /**
     * dCell
     */
    @Schema(description="张力点4")
    @NotBlank(message = "张力点4不能为空")
    private Integer dCell;

    /**
     * bCell
     */
    @Schema(description="张力点2")
    @NotBlank(message = "张力点2不能为空")
    private Integer bCell;

    /**
     * aCell
     */
    @Schema(description="张力点1")
    @NotBlank(message = "张力点1不能为空")
    private Integer aCell;
}
