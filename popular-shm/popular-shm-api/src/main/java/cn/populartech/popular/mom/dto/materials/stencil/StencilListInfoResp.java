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

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-01-12 14:45:12
 */
@Data
@Schema(description = "钢网信息")
public class StencilListInfoResp {

    /**
     * stencilId
     */
    @TableId
    @Schema(description="钢网ID")
    private Integer stencilId;

    /**
     * stencilCode
     */
    @Schema(description="钢网编号")
    private String stencilCode;

    /**
     * usedCount
     */
    @Schema(description="使用次数")
    private Integer usedCount;

    /**
     * usedCount
     */
    @Schema(description="最大使用次数")
    private Integer maxUsedCount;

    /**
     * status
     */
    @Schema(description="状态(状态,I:在库,U:下线,C:清洗,P:领用,L:上线,R:归还,M:保养,D:维修,S:报废）")
    private String status;


    @Schema(description="状态描述")
    private String statusDesc;
    /**
     * tenantId
     */
    @Schema(description="租户ID")
    private Integer tenantId;

}
