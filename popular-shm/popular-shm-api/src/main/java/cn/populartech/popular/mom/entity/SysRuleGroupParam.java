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
 * @date 2023-03-22 14:49:05
 */
@Data
@TableName("sys_rule_group_param")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysRuleGroupParam extends Model<SysRuleGroupParam> {

    private static final long serialVersionUID = 1L;

    /**
     * 组合ID
     */
	@TableId(type = IdType.INPUT)
    @Schema(description="组合ID")
    private Long groupId;

    /**
     * 规则类型ID（sys_rule_type）
     */
    @Schema(description="规则类型ID（sys_rule_type）")
    private Long typeId;

    /**
     * 规则ID（sys_rule_name）
     */
    @Schema(description="规则ID（sys_rule_name）")
    private Integer ruleId;

    /**
     * 模板ID(sys_templet)
     */
    @Schema(description="模板ID(sys_templet)")
    private Integer templetId;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private Long createUserid;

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
     * enabled
     */
    @Schema(description="enabled")
    private String enabled;

    /**
     * tenantId
     */
    @Schema(description="tenantId")
    private Long tenantId;

}
