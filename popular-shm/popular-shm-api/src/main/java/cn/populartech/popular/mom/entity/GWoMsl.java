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
 * 料站表表头
 *
 * @author pigx code generator
 * @date 2023-02-03 15:45:26
 */
@Data
@TableName("g_wo_msl")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "料站表表头")
public class GWoMsl extends Model<GWoMsl> {

    private static final long serialVersionUID = 1L;

    /**
     * 料站表编号
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="料站表编号")
    private String woSequence;

    /**
     * 工单
     */
    @Schema(description="工单")
    private String workOrder;

    /**
     * 序号
     */
    @Schema(description="序号")
    private String mslNo;

    /**
     * 机台 ID
     */
    @Schema(description="机台 ID")
    private Integer machineId;

    /**
     * 线别ID
     */
    @Schema(description="线别ID")
    private Integer pdlineId;

    /**
     * 制程ID
     */
    @Schema(description="制程ID")
    private Integer processId;

    /**
     * 状态：SMTCREATE;SMTLOADING;SMTLOADOK;SMTCLEAR
     */
    @Schema(description="状态：SMTCREATE;SMTLOADING;SMTLOADOK;SMTCLEAR")
    private String status;

    /**
     * 开始时间（上料开始时间）
     */
    @Schema(description="开始时间（上料开始时间）")
    private LocalDateTime startTime;

    /**
     * 结束时间（上料完成时间）
     */
    @Schema(description="结束时间（上料完成时间）")
    private LocalDateTime endTime;

    /**
     * 料号ID
     */
    @Schema(description="料号ID")
    private Integer partId;

    /**
     * 面别（0：bottom;1:Top）
     */
    @Schema(description="面别（0：bottom;1:Top）")
    private Integer side;

    /**
     * 机台名称
     */
    @Schema(description="机台名称")
    private String machineName;

    /**
     * 工程名称
     */
    @Schema(description="工程名称")
    private String projectName;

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
