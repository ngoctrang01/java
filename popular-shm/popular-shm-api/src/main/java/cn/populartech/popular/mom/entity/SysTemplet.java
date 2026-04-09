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
 * @date 2023-03-16 11:03:15
 */
@Data
@TableName("sys_templet")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysTemplet extends Model<SysTemplet> {

    private static final long serialVersionUID = 1L;

    /**
     * 模板ID
     */
    @TableId
    @Schema(description="模板ID")
    private Integer templetId;

    /**
     * 类型（关联SYS_BARCODE_TYPE的type_id）
     */
    @Schema(description="类型（关联SYS_BARCODE_TYPE的type_id）")
    private long templetType;

    /**
     * 名称
     */
    @Schema(description="名称")
    private String templetName;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String templetDesc;

    /**
     * 是否有效
     */
    @Schema(description="是否有效")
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
    private long tenantId;

    private String  coverUrl;

    private String bartenderName;

}
