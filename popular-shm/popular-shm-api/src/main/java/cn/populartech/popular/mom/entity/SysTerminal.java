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
 * @date 2023-03-06 01:00:25
 */
@Data
@TableName("sys_terminal")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysTerminal extends Model<SysTerminal> {

    private static final long serialVersionUID = 1L;

    /**
     * 默认0
     */

    @Schema(description="默认0")
    private Integer controlId;

    /**
     * 工作站ID
     */
    @TableId(type = IdType.AUTO)
    @Schema(description="工作站ID")
    private Integer terminalId;

    /**
     * 工作站名称
     */
    @Schema(description="工作站名称")
    private String terminalName;

    /**
     * 线别ID（sys_pdline）
     */
    @Schema(description="线别ID（sys_pdline）")
    private Integer pdlineId;

    /**
     * 制程ID（sys_process）
     */
    @Schema(description="制程ID（sys_process）")
    private Integer processId;

    /**
     * 区段ID（sys_stage）
     */
    @Schema(description="区段ID（sys_stage）")
    private Integer stageId;

    /**
     * 是否有效
     */
    @Schema(description="是否有效")
    private String enabled;

    /**
     * tgsControl
     */
    @Schema(description="tgsControl")
    private String tgsControl;

    /**
     * machineLink
     */
    @Schema(description="machineLink")
    private String machineLink;

    /**
     * 机台ID（machine_info）
     */
    @Schema(description="机台ID（machine_info）")
    private String machineId;

    /**
     * 机台面别（只有SMT机台才有）
     */
    @Schema(description="机台面别（只有SMT机台才有）")
    private String smtSideType;

    /**
     * createTime
     */
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private Integer createUserid;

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
    private Long tenantId;

    private Integer terminalTime;

}
