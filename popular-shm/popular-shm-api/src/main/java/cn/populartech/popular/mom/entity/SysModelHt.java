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

import com.baomidou.mybatisplus.annotation.IdType;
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
 * @date 2022-12-29 16:42:47
 */
@Data
@TableName("sys_model_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysModelHt extends Model<SysModelHt> {

    private static final long serialVersionUID = 1L;

    /**
     * 机种ID
     */
	@TableId(type = IdType.INPUT)
    @Schema(description="机种ID")
    private Integer modelId;

    /**
     * 名称
     */
    @Schema(description="名称")
    private String modelName;

    /**
     * 类型
     */
    @Schema(description="类型")
    private String modelType;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String modelDesc;

    /**
     * 规格
     */
    @Schema(description="规格")
    private String modelPesc;

    /**
     * 客户ID（关联客户表ID）
     */
    @Schema(description="客户ID（关联客户表ID）")
    private Integer customerId;

	private Integer routeId;

	private Integer ruleId;

	private  Integer samplingId;

    /**
     * 是否有效（Y\N）
     */
    @Schema(description="是否有效")
    private String enabled;

    /**
     * 烧机时间
     */
    @Schema(description="烧机时间")
    private Double burninTime;

    /**
     * 建立时间
     */
    @Schema(description="建立时间")
    private LocalDateTime createTime;

    /**
     * 建立员工号
     */
    @Schema(description="建立员工号")
    private Integer createUserid;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 更新员工号
     */
    @Schema(description="更新员工号")
    private Integer updateUserid;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Integer tenantId;

    private Integer pksId;

}
