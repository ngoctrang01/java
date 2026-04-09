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

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * @date 2023-01-11 16:05:42
 */
@Data
@TableName("sys_vendor")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysVendor extends Model<SysVendor> {

    private static final long serialVersionUID = 1L;

    /**
     * 供应商ID
     */
    @TableId
    @Schema(description="供应商ID")
    private Integer vendorId;

    /**
     * 供应商代码
     */
    @Schema(description="供应商代码")
    private String vendorCode;

    /**
     * 供应商名称
     */
    @Schema(description="供应商名称")
    private String vendorName;

    /**
     * 简称
     */
    @Schema(description="简称")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String vendorAbb;

    /**
     * 描述
     */
    @Schema(description="描述")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String vendorDesc;

    /**
     * 电话
     */
    @Schema(description="电话")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String vendorTel;

    /**
     * 地址
     */
    @Schema(description="地址")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String vendorAddr;

    /**
     * 邮件
     */
    @Schema(description="邮件")
	@TableField(updateStrategy = FieldStrategy.IGNORED)
    private String vendorEmail;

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
    private Integer createBy;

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

    private Long deptId;

}
