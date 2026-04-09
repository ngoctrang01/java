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

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.time.LocalDateTime;
import java.util.List;

/**
 * 
 *
 * @author pigx code generator
 * @date 2023-04-11 15:25:49
 */
@Data
@TableName("wms_location")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class WmsLocation extends Model<WmsLocation> {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库ID(wms_warehouse)
     */

    @Schema(description="仓库ID(wms_warehouse)")
    private Integer warehouseId;

    /**
     * 储位ID
     */
    @TableId(type = IdType.AUTO)
    @Schema(description="储位ID")
    private Integer locationId;

    /**
     * 储位编号*&
     */
    @Schema(description="储位编号*&")
    private String locationNo;

    /**
     * 储位名称*&
     */
    @Schema(description="储位名称*&")
    private String locationName;

    /**
     * 是否可用（可用/停用）*&
     */
    @Schema(description="是否可用（可用/停用）*&")
    private String enabled;

    /**
     * 储位描述*
     */
    @Schema(description="储位描述*")
    private String description;

    /**
     * createUserid
     */
    @Schema(description="createUserid")
    private String createBy;

    /**
     * createTime
     */
    @Schema(description="createTime")
    private LocalDateTime createTime;

    /**
     * updateUserid
     */
    @Schema(description="updateUserid")
    private String updateBy;

    /**
     * updateTime
     */
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID")
    private Long tenantId;

	@TableField(exist = false)
    private List list;

    private Long unitId;

    private Integer maxSize;

}
