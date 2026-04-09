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
 * @date 2023-01-17 19:19:54
 */
@Data
@TableName("sys_scraper")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysScraper extends Model<SysScraper> {

    private static final long serialVersionUID = 1L;

    /**
     * 刮刀ID
     */
    @TableId
    @Schema(description="刮刀ID")
    private Integer scraperId;

    /**
     * 代码
     */
    @Schema(description="代码")
    private String scraperCode;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String scraperDesc;

    /**
     * 使用次数
     */
    @Schema(description="使用次数")
    private Integer usedCount;

    /**
     * 是都可用（可用/停用）
     */
    @Schema(description="是都可用（可用/停用）")
    private String enabled;

    /**
     * 状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更
     */
    @Schema(description="状态(I:入库,C:清洗,S:报废,L:上线,U:下线）不用维护，后续系统变更")
    private String status;

    /**
     * createUseerid
     */
    @Schema(description="createUseerid")
    private Integer createUseerid;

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

    /**
     * 最小平整度
     */
    @Schema(description="最小平整度")
    private Double maxFlatness;

    /**
     * 最小平整度
     */
    @Schema(description="最小平整度")
    private Double minFlatness;

    @Schema(description="平整度")
    private Double flatness;

    /**
     * 最大使用次数
     */
    @Schema(description="最大使用次数")
    private Integer maxUsedCount;
}
