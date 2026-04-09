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
 * @date 2023-05-18 14:30:02
 */
@Data
@TableName("sys_machine_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysMachineTypeEntity extends Model<SysMachineTypeEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* 类型ID
	*/
    @Schema(description="类型ID")
	@TableId
    private Integer machineTypeId;

	/**
	* 名称
	*/
    @Schema(description="名称")
    private String machineTypeName;

	/**
	* 描述
	*/
    @Schema(description="描述")
    private String machineTypeDesc;
 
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
	* 是否有效
	*/
    @Schema(description="是否有效")
    private String enabled;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}