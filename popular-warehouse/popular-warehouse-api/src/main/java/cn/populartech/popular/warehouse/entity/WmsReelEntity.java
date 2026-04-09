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

package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 料卷管理
 *
 * @author pig
 * @date 2023-05-09 11:14:24
 */
@Data
@TableName("wms_reel")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "料卷管理")
public class WmsReelEntity extends Model<WmsReelEntity> {

    private static final long serialVersionUID = 1L;

	@TableId(type = IdType.ASSIGN_ID)
	@Schema(description="主键id")
	private Integer id;

	/**
	* 料卷编号
	*/
    @Schema(description="料卷编号")
    private String reelNo;

	/**
	* 料号ID（sys_part）
	*/
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	* 数量
	*/
    @Schema(description="数量")
    private Integer qty;

	/**
	* 周期（datacode）
	*/
    @Schema(description="周期（datacode）")
    private String datecode;

	/**
	* 批次
	*/
    @Schema(description="批次")
    private String lotNo;

	/**
	* 内箱号码
	*/
    @Schema(description="内箱号码")
    private String boxNo;

	/**
	* 外箱号码
	*/
    @Schema(description="外箱号码")
    private String cartonNo;

	/**
	* 栈板号码
	*/
    @Schema(description="栈板号码")
    private String palletNo;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String remark;

	/**
	* 是否有效（停用/可用）
	*/
    @Schema(description="是否有效（停用/可用）")
    private String enabled;

	/**
	* 收料时间
	*/
    @Schema(description="收料时间")
    private LocalDateTime receiveTime;

	/**
	* 产生方式,PO,ASN,SPLIT,MANUAL;1:原材料入库;2:杂收入库;3:完工入库
	*/
    @Schema(description="产生方式,PO,ASN,SPLIT,MANUAL;1:原材料入库;2:杂收入库;3:完工入库")
    private String createType;

	/**
	* 逾期天数
	*/
    @Schema(description="逾期天数")
    private Integer overdueDays;

	/**
	* 重检次数
	*/
    @Schema(description="重检次数")
    private Integer recheckTimes;

	/**
	* 产生方式,PO,ASN,SPLIT,MANUAL;1:原材料入库;2:杂收入库;3:完工入库
	*/
    @Schema(description="产生方式,PO,ASN,SPLIT,MANUAL;1:原材料入库;2:杂收入库;3:完工入库")
    private Integer overdueInspectDate;
 
	/**
	* createUserid
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createUserid")
    private Integer createUserid;
 
	/**
	* createTime
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
	/**
	* updateTime
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="tenantId")
    private Integer tenantId;

}