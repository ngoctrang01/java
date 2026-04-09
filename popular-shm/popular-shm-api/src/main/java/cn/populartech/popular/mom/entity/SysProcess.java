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
 * @date 2022-12-27 14:34:52
 */
@Data
@TableName("sys_process")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysProcess extends Model<SysProcess> {

    private static final long serialVersionUID = 1L;

    /**
     * 制程ID
     */

    @Schema(description="制程ID")
    @TableId(type = IdType.AUTO)
    private Integer processId;

    /**
     * 制程名称
     */
    @Schema(description="制程名称")
    private String processName;

    /**
     * 代码
     */
    @Schema(description="代码")
    private String processCode;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String processDesc;

    /**
     * 区段ID（关联区段表sys_stage:stage_id）
     */
    @Schema(description="区段ID（关联区段表sys_stage:stage_id）")
    private Integer stageId;

    private Integer operateId;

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

//	@Schema(description="仓库id")
//	private Integer warehouseId;
//
//	@Schema(description="半成品仓库id")
//	private Integer prodWarehouseId;

}
