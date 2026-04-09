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
 * @date 2023-01-17 19:21:21
 */
@Data
@TableName("sys_scraper_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysScraperHt extends Model<SysScraperHt> {

    private static final long serialVersionUID = 1L;

    /**
     * scraperId
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="scraperId")
    private Integer scraperId;

    /**
     * scraperCode
     */
    @Schema(description="scraperCode")
    private String scraperCode;

    /**
     * scraperDesc
     */
    @Schema(description="scraperDesc")
    private String scraperDesc;

    /**
     * usedCount
     */
    @Schema(description="usedCount")
    private Integer usedCount;

    /**
     * enabled
     */
    @Schema(description="enabled")
    private String enabled;

    /**
     * status
     */
    @Schema(description="status")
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

}
