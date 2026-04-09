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
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author pigx code generator
 * @date 2023-01-12 14:45:12
 */
@Data
@Schema(description = "钢网执行")
public class StencilProcessReq {

    /**
     * stencilCode
     */
    @Schema(description = "钢网ID")
    private List<Integer> stencilId;

    @Schema(description = "钢网编号")
    private List<String> stencilCode;


    @Schema(description = "执行状态(状态,I:在库,U:下线,C:清洗,P:领用,L:上线,R:归还,M:保养,D:维修,S:报废）")
    private String status;

    @Schema(description="备注描述")
    private String stencilDesc;


    /**
     * cCell
     */
    @Schema(description="张力点3（领用时必传）")
    private Integer cCell;

    /**
     * eCell
     */
    @Schema(description="张力点5（领用时必传）")
    private Integer eCell;

    /**
     * dCell
     */
    @Schema(description="张力点4（领用时必传）")
    private Integer dCell;

    /**
     * bCell
     */
    @Schema(description="张力点2（领用时必传）")
    private Integer bCell;

    /**
     * aCell
     */
    @Schema(description="张力点1（领用时必传）")
    private Integer aCell;
}
