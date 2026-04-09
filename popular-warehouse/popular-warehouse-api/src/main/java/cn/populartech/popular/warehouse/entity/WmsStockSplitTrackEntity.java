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
import java.time.LocalDateTime;

/**
 * 库存拆分记录表
 *
 * @author pig
 * @date 2023-05-09 18:30:37
 */
@Data
@TableName("wms_stock_split_track")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "库存拆分记录表")
public class WmsStockSplitTrackEntity extends Model<WmsStockSplitTrackEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 被拆分的料卷
	*/
    @Schema(description="被拆分的料卷")
    private String parentReelNo;

	/**
	* 拆分出来的料卷
	*/
    @Schema(description="拆分出来的料卷")
    private String reelNo;

	/**
	* 拆分索引
	*/
    @Schema(description="拆分索引")
    private Integer splitIndex;
 
	/**
	* createUserid
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createUserid")
    private Integer createUserid;
 
	/**
	* createTime
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* tenantId
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="tenantId")
    private Integer tenantId;

}