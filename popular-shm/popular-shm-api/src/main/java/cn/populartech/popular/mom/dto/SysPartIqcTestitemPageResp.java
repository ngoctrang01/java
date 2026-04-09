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

package cn.populartech.popular.mom.dto;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * IQC测试项目管理-小项表单
 *
 * @author pig
 * @date 2023-04-25 23:23:48
 */
@Data
@Schema(description = "IQC测试项目管理-小项表单分页查询结果")
public class SysPartIqcTestitemPageResp {


    @Schema(description="id")
    private Integer id;

    @Schema(description="关联ID（sys_part_iqc_vendor_rule）")
    private Integer recid;

    @Schema(description="测试项目ID（sys_test_item）")
    private Integer itemId;

	@Schema(description="项目名称")
	private String itemName;

	@Schema(description="项目代码")
	private String itemCode;

    @Schema(description="测试类型ID（sys_test_item_type）")
    private Integer itemTypeId;

	@Schema(description="检验项目-大项名称 sys_test_item_type")
	private String itemTypeName;

	@Schema(description="检验项目-大项代码 sys_test_item_type")
	private String itemTypeCode;

    @Schema(description="规格上限")
    private BigDecimal upperLimit;

    @Schema(description="规格下限")
    private BigDecimal lowerLimit;

    @Schema(description="中心线")
    private BigDecimal middleLimit;

    @Schema(description="管控上限")
    private BigDecimal upperControlLimit;

    @Schema(description="管控下限")
    private BigDecimal lowerControlLimit;

    @Schema(description="单位")
    private String unit;

	@Schema(description="单位")
	private String unitLabel;

	@Schema(description="单位")
	private String standard;

    private String sortIndex;
 
    @Schema(description="enabled")
    private String enabled;
 
    @Schema(description="createUserid")
    private Integer createUserid;
 
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

}