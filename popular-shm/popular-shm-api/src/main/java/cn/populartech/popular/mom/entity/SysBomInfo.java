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
 * @date 2023-03-07 17:51:33
 */
@Data
@TableName("sys_bom_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysBomInfo extends Model<SysBomInfo> {

    private static final long serialVersionUID = 1L;

    /**
     * ID 关联（sys_bom）
     */
	@TableId(type = IdType.INPUT)
    @Schema(description="ID 关联（sys_bom）")
    private Integer bomId;

    /**
     * 子料料号ID（Sys_Part")）
     */
    @Schema(description="子料料号ID")
    private Integer itemPartId;

	private Integer partId;

    /**
     * 料号群组（同群组料号互为替代料）
     */
    @Schema(description="料号群组（同群组料号互为替代料）")
    private String itemGroup;

    /**
     * 单位用量
     */
    @Schema(description="单位用量")
    private Integer itemCount;

    /**
     * 制程ID（sys_process）
     */
    @Schema(description="制程ID（sys_process）")
    private Integer processId;

    /**
     * 版本
     */
    @Schema(description="版本")
    private String version;

    /**
     * 位置
     */
    @Schema(description="位置")
    private String location;

    /**
     * 单位
     */
    @Schema(description="单位")
    private String unit;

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
     * tenantId
     */
    @Schema(description="tenantId")
    private Integer tenantId;

}
