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
 * @date 2023-03-21 15:48:04
 */
@Data
@TableName("sys_rule_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysRuleType extends Model<SysRuleType> {

    private static final long serialVersionUID = 1L;

    /**
     * 类型ID
     */
    @TableId(type = IdType.AUTO)
    @Schema(description="类型ID")
    private Long typeId;

    /**
     * 类型代码
     */
    @Schema(description="类型代码")
    private String typeCode;

    /**
     * 类型名称
     */
    @Schema(description="类型名称")
    private String typeName;

    /**
     * 类型描述
     */
    @Schema(description="类型描述")
    private String typeDesc;

    /**
     * 是否可用
     */
    @Schema(description="是否可用")
    private String enabled;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private String createBy;

    /**
     * cretaeTime
     */
    @Schema(description="cretaeTime")
    private LocalDateTime cretaeTime;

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

}
