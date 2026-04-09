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
 * @date 2023-04-15 14:37:10
 */
@Data
@TableName("sys_test_item_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysTestItemType extends Model<SysTestItemType> {

    private static final long serialVersionUID = 1L;

    /**
     * 测试类型ID
     */
    @TableId
    @Schema(description="测试类型ID")
    private Integer itemTypeId;

    /**
     * 测试类型名称
     */
    @Schema(description="测试类型名称")
    private String itemTypeName;

    /**
     * 测试类型代码
     */
    @Schema(description="测试类型代码")
    private String itemTypeCode;

    /**
     * 测试类型描述1
     */
    @Schema(description="测试类型描述1")
    private String itemTypeDesc;

    /**
     * 是否有效
     */
    @Schema(description="是否有效")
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
