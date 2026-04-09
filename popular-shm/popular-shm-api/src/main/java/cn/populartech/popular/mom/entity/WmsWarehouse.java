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
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-10 17:07:50
 */
@Data
@TableName("wms_warehouse")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class WmsWarehouse extends Model<WmsWarehouse> {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库ID
     */
    @TableId
    @Schema(description="仓库ID")
    private Integer warehouseId;

    /**
     * 仓库编码*&
     */
    @Schema(description="仓库编码*&")
    private String warehouseNo;

    /**
     * 仓库名称*&
     */
    @Schema(description="仓库名称*&")
    private String warehouseName;

    /**
     * 仓库类型(wms_warehouse_type)*
     */
    @Schema(description="仓库类型(wms_warehouse_type)*")
    private Integer typeId;

    /**
     * 描述*
     */
    @Schema(description="描述*")
    private String warehouseDesc;

    /**
     * 有效期（检查/比检查）*&
     */
    @Schema(description="有效期（检查/比检查）*&")
    private String chkValidity;

    /**
     * 先进先出（是/否）*&
     */
    @Schema(description="先进先出（是/否）*&")
    private String chkFifo;

    /**
     * 是否可用（可用/停用）*&
     */
    @Schema(description="是否可用（可用/停用）*&")
    private String enabled;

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
