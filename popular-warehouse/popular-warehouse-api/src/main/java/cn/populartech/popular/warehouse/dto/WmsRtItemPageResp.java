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

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 收料管理-收料单-项次
 *
 * @author pig
 * @date 2023-04-27 20:22:26
 */
@Data
@Schema(description = "收料管理-收料单-项次")
public class WmsRtItemPageResp {

    private static final long serialVersionUID = 1L;


	/**
	* id
	*/
	@ExcelIgnore
    @Schema(description="id")
    private Integer id;

	/**
	* RT单ID
	*/
	@ExcelIgnore
    @Schema(description="RT单ID")
    private Integer rtId;

	@ExcelIgnore
	@Schema(description="收料单编号")
	private String rtNo;

	/**
	* 项次（序号）
	*/
	@ExcelProperty(index = 1, value = "项次")
    @Schema(description="项次（序号）")
    private Integer rtSeq;

	/**
	* 料号 ID（sys_part）
	*/
	@ExcelIgnore
    @Schema(description="料号 ID（sys_part）")
    private Integer partId;

	/**
	 * 料号
	 */
	@ExcelProperty(index = 2, value = "料号")
	@Schema(description="料号")
	private String partNo;

	/**
	* 料号版本
	*/
	@ExcelIgnore
    @Schema(description="料号版本")
    private String partVersion;

	/**
	* DateCode
	*/
	@ExcelIgnore
    @Schema(description="DateCode")
    private String datecode;

	/**
	* 应收数量
	*/
	@ExcelProperty(index = 3, value = "应收数量")
    @Schema(description="应收数量")
    private Integer incomingQty;

	/**
	* 状态（0：初始，1：收料中，2：收料完成）
	*/
    @Schema(description="状态（0：初始，1：收料中，2：收料完成）")
    private Integer status;

	/**
	* IQC检验批次号
	*/
	@ExcelProperty(index = 5, value = "IQC检验批次")
    @Schema(description="IQC检验批次号")
    private String lotNo;

	/**
	* 供应商批次
	*/
	@ExcelProperty(index = 6, value = "供应商批次")
    @Schema(description="供应商批次")
    private String vendorLotno;

	/**
	* 供应商料号
	*/
	@ExcelIgnore
    @Schema(description="供应商料号")
    private String vendorPartno;

	/**
	* 是否有效
	*/
	@ExcelIgnore
    @Schema(description="是否有效Y/N ")
    private String enabled;

	/**
	* 已收数量
	*/
	@ExcelProperty(index = 4, value = "已收数量")
    @Schema(description="已收数量")
    private Integer receiveQty;

	/**
	* 拒收数量
	*/
	@ExcelIgnore
    @Schema(description="拒收数量")
    private Integer rejectQty;
 
	/**
	* createUserid
	*/
	@ExcelIgnore
    @Schema(description="createUserid")
    private Integer createUserid;


	@ExcelIgnore
	@Schema(description="收料时间")
	private LocalDateTime receiveTime;
 
	/**
	* createTime
	*/
	@ExcelIgnore
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
	@ExcelIgnore
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
	/**
	* updateTime
	*/
	@ExcelIgnore
    @Schema(description="updateTime")
    private LocalDateTime updateTime;


	@ExcelIgnore
	@Schema(description="单据子表内嵌查询扫描记录")
	private List<WmsOrderDetailTrackPageResp> list;

}