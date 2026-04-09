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
 * @date 2023-05-18 17:28:38
 */
@Data
@TableName("sys_machine_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysMachineHtEntity extends Model<SysMachineHtEntity> {

    private static final long serialVersionUID = 1L;

 
	/**
	* machineId
	*/
    @Schema(description="machineId")
	@TableId(type = IdType.INPUT)
    private Integer machineId;
 
	/**
	* machineCode
	*/
    @Schema(description="machineCode")
    private String machineCode;
 
	/**
	* machineDesc
	*/
    @Schema(description="machineDesc")
    private String machineDesc;
 
	/**
	* machineLoc
	*/
    @Schema(description="machineLoc")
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
	* ENABLED
	*/
    @Schema(description="ENABLED")
    private String ENABLED;
 
	/**
	* maxUsedCount
	*/
    @Schema(description="maxUsedCount")
    private Integer maxUsedCount;
 
	/**
	* usedCount
	*/
    @Schema(description="usedCount")
    private Integer usedCount;
 
	/**
	* machineTypeId
	*/
    @Schema(description="machineTypeId")
    private Integer machineTypeId;
 
	/**
	* utilizationFlag
	*/
    @Schema(description="utilizationFlag")
    private String utilizationFlag;
 
	/**
	* machineSort
	*/
    @Schema(description="machineSort")
    private Integer machineSort;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}