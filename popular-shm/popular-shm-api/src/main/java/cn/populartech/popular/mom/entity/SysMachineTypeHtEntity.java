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
 * @date 2023-05-18 17:29:18
 */
@Data
@TableName("sys_machine_type_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysMachineTypeHtEntity extends Model<SysMachineTypeHtEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* machineTypeId
	*/
    @Schema(description="machineTypeId")
	@TableId(type = IdType.INPUT)
    private Integer machineTypeId;
 
	/**
	* machineTypeName
	*/
    @Schema(description="machineTypeName")
    private String machineTypeName;
 
	/**
	* machineTypeDesc
	*/
    @Schema(description="machineTypeDesc")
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
	* ENABLED
	*/
    @Schema(description="ENABLED")
    private String ENABLED;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}