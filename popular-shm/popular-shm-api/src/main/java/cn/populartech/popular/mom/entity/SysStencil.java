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
 * @date 2023-01-12 14:45:12
 */
@Data
@TableName("sys_stencil")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysStencil extends Model<SysStencil> {

    private static final long serialVersionUID = 1L;

    /**
     * stencilId
     */
    @TableId
    @Schema(description="stencilId")
    private Integer stencilId;

    /**
     * stencilCode
     */
    @Schema(description="stencilCode")
    private String stencilCode;

    /**
     * stencilDesc
     */
    @Schema(description="stencilDesc")
    private String stencilDesc;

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
     * status
     */
    @Schema(description="status")
    private String status;

    /**
     * think
     */
    @Schema(description="think")
    private String think;

    /**
     * vendor
     */
    @Schema(description="vendor")
    private String vendor;

    /**
     * makeDate
     */
    @Schema(description="makeDate")
    private LocalDateTime makeDate;

    /**
     * tension
     */
    @Schema(description="tension")
    private String tension;

    /**
     * sizes
     */
    @Schema(description="sizes")
    private String sizes;

    /**
     * stationNo
     */
    @Schema(description="stationNo")
    private String stationNo;

    /**
     * sideType
     */
    @Schema(description="sideType")
    private String sideType;

    /**
     * vension
     */
    @Schema(description="vension")
    private String vension;

    /**
     * warningCount
     */
    @Schema(description="warningCount")
    private String warningCount;

    /**
     * updateUserid1
     */
    @Schema(description="updateUserid1")
    private Integer updateUserid1;

    /**
     * onlineTime
     */
    @Schema(description="onlineTime")
    private String onlineTime;

    /**
     * viewCk
     */
    @Schema(description="viewCk")
    private String viewCk;

    /**
     * cCell
     */
    @Schema(description="cCell")
    private String cCell;

    /**
     * eCell
     */
    @Schema(description="eCell")
    private String eCell;

    /**
     * dCell
     */
    @Schema(description="dCell")
    private String dCell;

    /**
     * bCell
     */
    @Schema(description="bCell")
    private String bCell;

    /**
     * aCell
     */
    @Schema(description="aCell")
    private String aCell;

    /**
     * cellMin
     */
    @Schema(description="cellMin")
    private String cellMin;

    /**
     * cellMan
     */
    @Schema(description="cellMan")
    private String cellMan;

    /**
     * cellMax
     */
    @Schema(description="cellMax")
    private String cellMax;

    /**
     * jobCode
     */
    @Schema(description="jobCode")
    private String jobCode;

    /**
     * location
     */
    @Schema(description="location")
    private String location;

    /**
     * machine
     */
    @Schema(description="machine")
    private String machine;

    /**
     * iCell
     */
    @Schema(description="iCell")
    private String iCell;

    /**
     * hCell
     */
    @Schema(description="hCell")
    private String hCell;

    /**
     * gCell
     */
    @Schema(description="gCell")
    private String gCell;

    /**
     * fCell
     */
    @Schema(description="fCell")
    private String fCell;

    /**
     * openStyle
     */
    @Schema(description="openStyle")
    private String openStyle;

    /**
     * tenantId
     */
    @Schema(description="tenantId")
    private Integer tenantId;


    /**
     * usedCount
     */
    @Schema(description="最大使用次数")
    private Integer maxUsedCount;

}
