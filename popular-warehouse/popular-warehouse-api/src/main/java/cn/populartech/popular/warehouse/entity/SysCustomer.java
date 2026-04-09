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

package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * @date 2023-01-11 15:18:29
 */
@Data
@TableName("sys_customer")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysCustomer extends Model<SysCustomer> {

    private static final long serialVersionUID = 1L;

    /**
     * 客户ID
     */
    @TableId
    @Schema(description="客户ID")
    private Integer customerId;

    /**
     * 代码
     */
    @Schema(description="代码")
    private String customerCode;

    /**
     * 名称
     */
    @Schema(description="名称")
    private String customerName;

    /**
     * 简称
     */
    @Schema(description="简称")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String customerAbb;

    /**
     * 地址
     */
    @Schema(description="地址")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String customerAddr;

    /**
     * 电话
     */
    @Schema(description="电话")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String customerTel;

    /**
     * 描述
     */
    @Schema(description="描述")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String customerDesc;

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
    private Integer createUserid;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private Integer updateUserid;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Integer tenantId;

}
