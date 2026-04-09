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

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;

/**
 * 单据类型
 *
 * @author pig
 * @date 2023-05-05 16:09:44
 */
@Data
@TableName("wms_order_type_link_mvt")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单据类型")
public class WmsOrderTypeLinkMvtEntity extends Model<WmsOrderTypeLinkMvtEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* orderTypeId
	*/
	@TableId
    @Schema(description="orderTypeId")
    private Integer orderTypeId;
 
	/**
	* orderType
	*/
    @Schema(description="orderType")
    private String orderType;
 
	/**
	* orderTypeGroup
	*/
    @Schema(description="orderTypeGroup")
    private String orderTypeGroup;
 
	/**
	* orderTypeGroupDesc
	*/
    @Schema(description="orderTypeGroupDesc")
    private String orderTypeGroupDesc;
 
	/**
	* orderTypeDesc
	*/
    @Schema(description="orderTypeDesc")
    private String orderTypeDesc;
 
	/**
	* mvt
	*/
    @Schema(description="mvt")
    private String mvt;
 
	/**
	* mvtDesc
	*/
    @Schema(description="mvtDesc")
    private String mvtDesc;
 
	/**
	* enabled
	*/
    @Schema(description="enabled")
    private String enabled;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}