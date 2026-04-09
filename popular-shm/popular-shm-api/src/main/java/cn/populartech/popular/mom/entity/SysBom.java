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
 * @date 2023-03-07 17:26:10
 */
@Data
@TableName("sys_bom")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysBom extends Model<SysBom> {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId
    @Schema(description="ID")
    private Integer bomId;

    /**
     * 编码
     */
    @Schema(description="编码")
    private String bomCode;

    /**
     * BOM名称
     */
    @Schema(description="BOM名称")
    private String bomName;

    /**
     * 料号ID（Sys_Part表的part_id）
     */
    @Schema(description="料号ID（Sys_Part表的part_id）")
    private Integer partId;

    /**
     * 版本（默认为N/A）
     */
    @Schema(description="版本（默认为N/A）")
    private String version;

    /**
     * BOM类型
     */
    @Schema(description="BOM类型")
    private String bomType;

    /**
     * 备注
     */
    @Schema(description="备注")
    private String remark;

    /**
     * 是否可用（可用/停用）
     */
    @Schema(description="是否可用（可用/停用）")
    private String enabled;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private Integer createUserid;

    /**
     * createTime
     */
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
    @Schema(description="updateUserid")
    private Integer updateUserid;

    /**
     * updateTime
     */
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

    /**
     * tenantId
     */
    @Schema(description="tenantId")
    private Integer tenantId;



}
