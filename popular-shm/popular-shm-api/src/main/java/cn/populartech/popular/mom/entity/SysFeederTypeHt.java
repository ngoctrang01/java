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
 * 飞达类型表
 *
 * @author pigx code generator
 * @date 2023-01-12 15:03:18
 */
@Data
@TableName("sys_feeder_type_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "飞达类型表")
public class SysFeederTypeHt extends Model<SysFeederTypeHt> {

    private static final long serialVersionUID = 1L;

    /**
     * 飞达类型ID
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="飞达类型ID")
    private Integer feederTypeId;

    /**
     * 飞达类型
     */
    @Schema(description="飞达类型")
    private String feederType;

    /**
     * 类型描述
     */
    @Schema(description="类型描述")
    private String feederTypeDesc;

    /**
     * 告警次数
     */
    @Schema(description="告警次数")
    private Integer warningCount;

    /**
     * 最大使用次数
     */
    @Schema(description="最大使用次数")
    private Integer maxCount;

    /**
     * 告警天数
     */
    @Schema(description="告警天数")
    private Integer warningDays;

    /**
     * 最大使用天数
     */
    @Schema(description="最大使用天数")
    private Integer maxDays;

    /**
     * 最大保养次数
     */
    @Schema(description="最大保养次数")
    private String maxMaintainCount;

    /**
     * 是否有效（Y/N）
     */
    @Schema(description="是否有效（Y/N）")
    private String enabled;

    /**
     * 尺寸
     */
    @Schema(description="尺寸")
    private String feederSize;

    /**
     * 创建员工ID
     */
    @Schema(description="创建员工ID")
    private Integer createUserid;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private Integer updateUserid;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Integer tenantId;

}
