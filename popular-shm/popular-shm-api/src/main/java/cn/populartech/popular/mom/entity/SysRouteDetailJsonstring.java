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
 * @date 2023-02-16 16:24:24
 */
@Data
@TableName("sys_route_detail_jsonstring")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysRouteDetailJsonstring extends Model<SysRouteDetailJsonstring> {

    private static final long serialVersionUID = 1L;

    /**
     * 途程ID
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="途程ID")
    private Integer routeId;

    /**
     * 前端json字符串
     */
    @Schema(description="前端json字符串")
    private String jsonstring;

    /**
     * 租户ID
     */
    @Schema(description="租户ID")
    private Integer tenantId;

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
     * updateUesrid
     */
    @Schema(description="updateUesrid")
    private Integer updateUesrid;

    /**
     * updateTime
     */
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

}
