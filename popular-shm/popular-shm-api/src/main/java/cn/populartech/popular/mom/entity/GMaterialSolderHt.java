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

package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:37:42
 */
@Data
@TableName("g_material_solder_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class GMaterialSolderHt extends Model<GMaterialSolderHt> {

    private static final long serialVersionUID = 1L;

    /**
     * 料卷号
     */

	@TableId(type = IdType.INPUT)
    @Schema(description="料卷号")
    private String reelNo;

    /**
     * 料号(sys_part)
     */
    @Schema(description="料号(sys_part)")
    private Integer partId;

    /**
     * 线别ID（sys_pdline）
     */
    @Schema(description="线别ID（sys_pdline）")
    private Integer pdlineId;

    /**
     * 过期时间
     */
    @Schema(description="过期时间")
    private LocalDateTime dateCode;

    /**
     * 回冰次数
     */
    @Schema(description="回冰次数")
    private Integer returnCount;

    /**
     * 搅拌时间
     */
    @Schema(description="搅拌时间")
    private Integer mixMin;

    /**
     * 目前状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）
     */
    @Schema(description="目前状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）")
    private String currentStatus;

    /**
     * 当前操作时间
     */
    @Schema(description="当前操作时间")
    private LocalDateTime currentDataetime;

    /**
     * 当前操作员工ID
     */
    @Schema(description="当前操作员工ID")
    private Integer currentUserid;

    /**
     * 上次状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）
     */
    @Schema(description="上次状态（F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用）")
    private String lastStatus;

    /**
     * 上次操作时间
     */
    @Schema(description="上次操作时间")
    private LocalDateTime lastTime;

    /**
     * 上次操作员工ID
     */
    @Schema(description="上次操作员工ID")
    private Integer lastUserid;

    /**
     * 建立时间
     */
    @Schema(description="建立时间")
    private LocalDateTime createTime;

    /**
     * 建立员工ID
     */
    @Schema(description="建立员工ID")
    private Integer createUserid;

    /**
     * 备注
     */
    @Schema(description="备注")
    private String memo;

    /**
     * 取出时间（回温）
     */
    @Schema(description="取出时间（回温）")
    private LocalDateTime takeoutTime;

    /**
     * 取出员工ID（回温）
     */
    @Schema(description="取出员工ID（回温）")
    private Integer takeoutUserid;

    /**
     * 是否开封
     */
    @Schema(description="是否开封")
    private String opened;

    /**
     * 开封时间
     */
    @Schema(description="开封时间")
    private LocalDateTime openTime;

    /**
     * 开封员工ID
     */
    @Schema(description="开封员工ID")
    private Integer openUserid;

    /**
     * 租户ID
     */
    @Schema(description="租户ID")
    private Integer tenantId;

}
