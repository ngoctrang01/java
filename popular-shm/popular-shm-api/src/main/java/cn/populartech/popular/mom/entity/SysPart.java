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
 * Author:N popular
 */

package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 
 *
 * @author pigx code generator
 * @date 2022-12-28 15:53:01
 */
@Data
@TableName("sys_part")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "")
public class SysPart extends Model<SysPart> {

    private static final long serialVersionUID = 1L;

    /**
     * 料号ID
     */
    @TableId
    @Schema(description="料号ID")
    private Long partId;

    /**
     * 料号
     */
    @Schema(description="料号")
    private String partNo;

    /**
     * 类型
     */
    @Schema(description="类型")
    private Long partType;

    /**
     * 规格
     */
    @Schema(description="规格")
    private String partSpec;

    /**
     * 描述
     */
    @Schema(description="描述")
    private String partDesc;

    /**
     * 是否有效（Y/N）
     */
    @Schema(description="是否有效（Y/N）")
    private String enabled;

    /**
     * 版本
     */
    @Schema(description="版本")
    private String version;

    /**
     * 客户料号
     */
    @Schema(description="客户料号")
    private String custPartNo;

    /**
     * 供应商料号
     */
    @Schema(description="供应商料号")
    private String vendorPartNo;

    /**
     * 机种ID（关联机种表sys_model）
     */
    @Schema(description="机种ID（关联机种表sys_model）")
    private Integer modelId;

	private Integer routeId;

	private Integer groupId;

    @Schema(description = "检验规则id")
	private Integer samplingId;


	/**
     * 老化时间（时间间隔：小时/天/周等）
     */
    @Schema(description="老化时间（时间间隔：小时/天/周等）")
    private Double burninTime;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updataDate;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private String updateBy;

    /**
     * 组合ID
     */
    @Schema(description="组合ID",hidden=true)
    private Long tenantId;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 创建员工ID
     */
    @Schema(description="创建员工ID")
    private String createBy;

	private Long deptId;

	/**
	 * 有效期
	 */

	@Schema(description="最小库存")
	private Integer minNum;

	@Schema(description="最大库存")
	private Integer maxNum;

	@Schema(description="单位")
	private Long unitId;

	@Schema(description="规则组合id")
	private Long ruleId;

	@Schema(description="规则组合id")
	private Long templateId;

	@Schema(description="有效期")
	private int  effectiveDate;

	@Schema(description="预警日期")
	private int  warningDate;

    private Long shapeId;

    private Long colorId;

    private Long artId;

    private Long sizeId;




}
