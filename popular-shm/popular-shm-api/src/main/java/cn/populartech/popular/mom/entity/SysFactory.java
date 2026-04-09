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
 * @date 2023-02-08 14:44:45
 */
@Data
@TableName("sys_factory")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysFactory extends Model<SysFactory> {

    private static final long serialVersionUID = 1L;

    /**
     * 工厂ID
     */
    @TableId(value = "factory_id", type = IdType.AUTO)
    @Schema(description="工厂ID")
    private Long factoryId;

    /**
     * 工厂Code
     */
    @Schema(description="工厂Code")
    private String factoryCode;

    /**
     * 工厂名称
     */
    @Schema(description="工厂名称")
    private String factoryName;

    /**
     * 工厂描述
     */
    @Schema(description="工厂描述")
    private String description;

    /**
     * 是否可用（可用/停用）
     */
    @Schema(description="是否可用（可用/停用）")
    private String enabled;

    /**
     * createUseerid
     */
    @Schema(description="createUseerid")
    private String createBy;

    /**
     * createTime
     */
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
    @Schema(description="updateUserid")
    private String updateBy;

    /**
     * updateTime
     */
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID")
    private Long tenantId;

    private Long deptId;

}
