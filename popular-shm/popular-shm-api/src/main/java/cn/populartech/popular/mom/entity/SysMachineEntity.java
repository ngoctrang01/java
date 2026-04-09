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
 * @author jiangchao
 * @date 2023-05-18 15:49:29
 */
@Data
@TableName("sys_machine")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysMachineEntity extends Model<SysMachineEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* 机台ID
	*/
    @TableId
    @Schema(description="机台ID")
    private Integer machineId;

	/**
	* 机台代码
	*/
    @Schema(description="机台代码")
    private String machineCode;

	/**
	* 机台描述
	*/
    @Schema(description="机台描述")
    private String machineDesc;

	/**
	* 位置
	*/
    @Schema(description="位置")
    private String machineLoc;
 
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
	* 是否有效（Y/N）
	*/
    @Schema(description="是否有效（Y/N）")
    private String enabled;

	/**
	* 最大使用次数
	*/
    @Schema(description="最大使用次数")
    private Integer maxUsedCount;

	/**
	* 已使用次数
	*/
    @Schema(description="已使用次数")
    private Integer usedCount;

	/**
	* 机台类型 ID（sys_machine_type）
	*/
    @Schema(description="机台类型 ID（sys_machine_type）")
    private Integer machineTypeId;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

	/**
	 * 报工机台
	 */
	@Schema(description="报工机台")
	private String mainCode;

	private String abbreCode;
}