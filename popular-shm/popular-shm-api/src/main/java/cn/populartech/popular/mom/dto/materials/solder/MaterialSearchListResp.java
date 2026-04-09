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

package cn.populartech.popular.mom.dto.materials.solder;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author pigx code generator
 * @date 2023-04-11 15:37:08
 */
@Data
@TableName("g_material_solder")
@Schema(description = "辅料状态信息")
public class MaterialSearchListResp {

    /**
     * 料卷号
     */
    @Schema(description = "编号")
    private String reelNo;

    /**
     * 料号(sys_part)
     */
    @Schema(description = "料号")
    private Integer partNo;

    /**
     * 目前状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）
     */
    @Schema(description = "目前状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）")
    private String currentStatus;

    @Schema(description = "目前状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）")
    private String currentStatusDesc;

    @Schema(description = "辅料ID")
    private String partId;

    @Schema(description = "辅料类型")
    private String partType;

}
