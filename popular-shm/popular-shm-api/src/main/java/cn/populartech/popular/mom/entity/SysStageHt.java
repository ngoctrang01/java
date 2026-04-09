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
 * @date 2022-12-28 17:02:18
 */
@Data
@TableName("sys_stage_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysStageHt extends Model<SysStageHt> {

    private static final long serialVersionUID = 1L;

    /**
     * 区段ID
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="区段ID")
    private Long stageId;

    /**
     * 区段名称
     */
    @Schema(description="区段名称")
    private String stageName;

    /**
     * 区段代码
     */
    @Schema(description="区段代码")
    private String stageCode;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String stageDesc;

    /**
     * 是否有效（Y/N）
     */
    @Schema(description="是否有效（Y/N）")
    private String enabled;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 创建员工ID
     */
    @Schema(description="创建员工ID")
    private String createBy;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private String updateBy;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Long tenantId;

	private Long deptId;

    private String operation;

}
