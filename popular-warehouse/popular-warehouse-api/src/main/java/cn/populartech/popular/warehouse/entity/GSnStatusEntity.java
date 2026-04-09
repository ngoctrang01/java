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
 * 成品编号
 *
 * @author pig
 * @date 2023-05-22 15:37:32
 */
@Data
@TableName("g_sn_status")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "成品编号")
public class GSnStatusEntity extends Model<GSnStatusEntity> {

    private static final long serialVersionUID = 1L;


	/**
	* 工单号
	*/
    @Schema(description="工单号")
    private String workOrder;

	/**
	* 产品序号（SN）
	*/
    @Schema(description="产品序号（SN）")
    private String serialNumber;

	/**
	* 料号ID（sys_part，工单对应的料号）
	*/
    @Schema(description="料号ID（sys_part，工单对应的料号）")
    private Integer partId;

	/**
	* 版本（SN版本，默认N/A）
	*/
    @Schema(description="版本（SN版本，默认N/A）")
    private String version;

	/**
	* 途程ID（sys_route）
	*/
    @Schema(description="途程ID（sys_route）")
    private Integer routeId;

	/**
	* 线别ID（sys_pdline）
	*/
    @Schema(description="线别ID（sys_pdline）")
    private Integer pdlineId;

	/**
	* 区段ID（sys_stage）
	*/
    @Schema(description="区段ID（sys_stage）")
    private Integer stageId;

	/**
	* 制程ID（sys_process）
	*/
    @Schema(description="制程ID（sys_process）")
    private Integer processId;

	/**
	* 站点ID（sys_terminal）
	*/
    @Schema(description="站点ID（sys_terminal）")
    private Integer terminalId;

	/**
	* 下一个制程（sys_process,对应途程中，下一个需要过站的制程ID）
	*/
    @Schema(description="下一个制程（sys_process,对应途程中，下一个需要过站的制程ID）")
    private Integer nextProcess;

	/**
	* 状态（默认0，0：良品、OK过站，1：待维修NG过站）
	*/
    @Schema(description="状态（默认0，0：良品、OK过站，1：待维修NG过站）")
    private String currentStatus;

	/**
	* 工作状态（0：正常，1：报废）
	*/
    @Schema(description="工作状态（0：正常，1：报废）")
    private String workFlag;

	/**
	* 进入制程时间
	*/
    @Schema(description="进入制程时间")
    private LocalDateTime inProcessTime;

	/**
	* 离开制程时间
	*/
    @Schema(description="离开制程时间")
    private LocalDateTime outProcessTime;

	/**
	* 进入生产线时间
	*/
    @Schema(description="进入生产线时间")
    private LocalDateTime inPdlineTime;

	/**
	* 下线时间
	*/
    @Schema(description="下线时间")
    private LocalDateTime outPdlineTime;

	/**
	* ECN次数
	*/
    @Schema(description="ECN次数")
    private Integer encCnt;

	/**
	* 内盒号
	*/
    @Schema(description="内盒号，相当于料卷编号")
    private String boxNo;

	/**
	* 外箱号
	*/
    @Schema(description="外箱号")
    private String cartonNo;

	/**
	* 栈板号
	*/
    @Schema(description="栈板号")
    private String palletNo;

	/**
	* 货柜号
	*/
    @Schema(description="货柜号")
    private String container;

	/**
	* 抽检批次
	*/
    @Schema(description="抽检批次")
    private String qcNo;

	/**
	* 抽检结果
	*/
    @Schema(description="抽检结果")
    private String qcResult;

	/**
	* 客户ID（sys_customer）
	*/
    @Schema(description="客户ID（sys_customer）")
    private Integer customerId;

	/**
	* 保固期限
	*/
    @Schema(description="保固期限")
    private LocalDateTime warranty;

	/**
	* 重工单号
	*/
    @Schema(description="重工单号")
    private String reworkNo;

	/**
	* 员工ID（sys_user）
	*/
    @Schema(description="员工ID（sys_user）")
    private Integer empId;

	/**
	* 出货单ID（sys_ship）
	*/
    @Schema(description="出货单ID（sys_ship）")
    private Integer shippingId;

	/**
	* 客户序号（CSN）
	*/
    @Schema(description="客户序号（CSN）")
    private String customerSn;

	/**
	* WIP制程
	*/
    @Schema(description="WIP制程")
    private Integer wipProcess;

	/**
	* WIP数量
	*/
    @Schema(description="WIP数量")
    private Integer wipQty;

	/**
	* 板边号
	*/
    @Schema(description="板边号")
    private String panelNo;

	/**
	* 维修途程
	*/
    @Schema(description="维修途程")
    private String rpRoute;

	/**
	* 批量序号
	*/
    @Schema(description="批量序号")
    private String rcNo;

	/**
	* Hold(0;正常，1：Hold)
	*/
    @Schema(description="Hold(0;正常，1：Hold)")
    private String holdFlag;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;

}