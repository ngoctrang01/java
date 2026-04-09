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
 * @date 2023-02-21 15:24:06
 */
@Data
@TableName("sys_operate_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysOperateType extends Model<SysOperateType> {

    private static final long serialVersionUID = 1L;

    /**
     * 类型ID
     */
    @TableId
    @Schema(description="类型ID")
    private Integer operateId;

    /**
     * 类型名称
     */
    @Schema(description="类型名称")
    private String typeName;

    /**
     * crateUserid
     */
    @Schema(description="crateUserid")
    private String createBy;

    /**
     * crateTime
     */
    @Schema(description="crateTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
    @Schema(description="updateUserid")
    private Integer updateBy;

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
