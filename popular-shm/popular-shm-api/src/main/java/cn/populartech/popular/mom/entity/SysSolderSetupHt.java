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

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-10 16:46:43
 */
@Data
@TableName("sys_solder_setup_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysSolderSetupHt extends Model<SysSolderSetupHt> {

    private static final long serialVersionUID = 1L;

    /**
     * 锡膏料号关联ID（sys_solder_part）
     */
    @Schema(description="锡膏料号关联ID（sys_solder_part）")
    private Integer spId;

    /**
     * 主键ID
     */
    @TableId
    @Schema(description="主键ID")
    private Integer steupId;

    /**
     * 回温时间（单位为分钟）
     */
    @Schema(description="回温时间（单位为分钟）")
    private Integer waitTime;

    /**
     * 回温警示方式（W:告警，U强制执行）
     */
    @Schema(description="回温警示方式（W:告警，U强制执行）")
    private String waitOption;

    /**
     * DataCode警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="DataCode警示方式（W:告警，U强制停止执行，默认为告警）")
    private String datecodeOption;

    /**
     * 回冰次数（单位次）
     */
    @Schema(description="回冰次数（单位次）")
    private Integer returnCount;

    /**
     * 回冰次数方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="回冰次数方式（W:告警，U强制停止执行，默认为告警）")
    private String returnOption;

    /**
     * 已开封期限（单位为小时）
     */
    @Schema(description="已开封期限（单位为小时）")
    private Integer mountTime;

    /**
     * 已开封期限警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="已开封期限警示方式（W:告警，U强制停止执行，默认为告警）")
    private String mountOption;

    /**
     * 未开封期限（单位为小时）
     */
    @Schema(description="未开封期限（单位为小时）")
    private Integer unmountTime;

    /**
     * 未开封期限警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="未开封期限警示方式（W:告警，U强制停止执行，默认为告警）")
    private String unmountOption;

    /**
     * 搅拌时间（单位为分钟）
     */
    @Schema(description="搅拌时间（单位为分钟）")
    private Integer mixMin;

    /**
     * 搅拌警示方式（W:告警，U强制停止执行，默认为告警）
     */
    @Schema(description="搅拌警示方式（W:告警，U强制停止执行，默认为告警）")
    private String mixOption;

    /**
     * 是否可用
     */
    @Schema(description="是否可用")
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
     * 租户ID
     */
    @Schema(description="租户ID")
    private Integer tenantId;

}
