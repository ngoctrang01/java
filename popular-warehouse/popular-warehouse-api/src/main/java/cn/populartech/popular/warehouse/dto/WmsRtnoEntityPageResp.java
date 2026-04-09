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

package cn.populartech.popular.warehouse.dto;


import cn.populartech.popular.warehouse.converters.RtnoEntityStatusConverter;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 收料管理-收料单
 *
 * @author pig
 * @date 2023-04-27 19:57:27
 */
@Data
@Schema(description = "收料管理-收料单-分页查询结果")
public class WmsRtnoEntityPageResp {

    private static final long serialVersionUID = 1L;


	/**
	* 收料单ID
	*/
	@ExcelIgnore
    @Schema(description="收料单ID")
    private Integer rtId;

	/**
	* 收料单编号
	*/
	@ExcelProperty("收料单")
	@NotNull(message = "收料单编号不能为空")
    @Schema(description="收料单编号")
    private String rtNo;
	/**
	 * 关联PO单号
	 */
	@ExcelProperty("关联单号")
	@Schema(description="关联PO单号")
	private String poNo;

	@ExcelProperty("供应商代码")
	@Schema(description="供应商代码")
	private String vendorCode;

	@ExcelProperty("供应商名称")
	@Schema(description="供应商名称")
	private String vendorName;

	/**
	 * 状态（0：初始，1：收料中，2：收料完成）
	 */
	@Schema(description="状态（0：初始，1：收料中，2：收料完成）")
	@ExcelProperty(value = "状态",converter = RtnoEntityStatusConverter.class)
	private Integer status;

	/**
	* 收料单描述
	*/
	@ExcelProperty("备注")
    @Schema(description="收料单描述")
    private String rtDesc;

	/**
	 * 是否可用
	 */
	@NotBlank(message = "是否可用不能为空")
	@NotNull(message = "是否可用不能为空")
	@Schema(description="是否可用Y/N")
	@ExcelProperty(value = "是否可用")
	private String enabled;

	/**
	 * 收料时间
	 */
	@NotNull(message = "收料时间不能为空")
	@Schema(description="收料时间")
	@ExcelProperty("收料时间")
	private LocalDateTime receiveTime;

	/**
	* 供应商ID（sys_vendor）
	*/
	@ExcelIgnore
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* createUserid
	*/
	@ExcelIgnore
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createUserid")
    private Integer createUserid;
 
	/**
	* createTime
	*/
	@ExcelIgnore
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
	@ExcelIgnore
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
	/**
	* updateTime
	*/
	@ExcelIgnore
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

	/**
	* 租户ID
	*/
	@ExcelIgnore
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="租户ID")
    private Integer tenantId;

}