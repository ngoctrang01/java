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

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2023-06-14 15:12:37
 */
@Data
@TableName("sys_stencil_partno_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysStencilPartnoHtEntity extends Model<SysStencilPartnoHtEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* stencilPartId
	*/
	@TableId(type = IdType.INPUT)
    @Schema(description="stencilPartId")
    private Integer stencilPartId;

	/**
	* 钢网ID
	*/
    @Schema(description="钢网ID")
    private Integer stencilId;

	/**
	* 料号ID（sys_part 表的Part_id）
	*/
    @Schema(description="料号ID（sys_part 表的Part_id）")
    private Integer partId;

	/**
	* 是否可用
	*/
    @Schema(description="是否可用")
    private String ENABLED;
 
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
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}