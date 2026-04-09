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
 * 工单主表
 *
 * @author pigx code generator
 * @date 2023-02-02 10:27:53
 */
@Data
@TableName("g_wo_base")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工单主表")
public class GWoBase extends Model<GWoBase> {

    private static final long serialVersionUID = 1L;

    /**
     * 工单
     */
    @TableId(type = IdType.INPUT)
    @Schema(description="工单")
    private String workOrder;

    /**
     * 工单类型
     */
    @Schema(description="工单类型")
    private String woType;

    /**
     * 工单规则
     */
    @Schema(description="工单规则")
    private String woRule;

    /**
     * 成品料号ID(sys_part)
     */
    @Schema(description="成品料号ID(sys_part)")
    private Integer partId;

    /**
     * 版本
     */
    @Schema(description="版本")
    private String version;

    /**
     * 生产目标数量
     */
    @Schema(description="生产目标数量")
    private Integer targetQty;



    private Integer groupId;
    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime woCreateDatetime;

    /**
     * 预计投产时间
     */
    @Schema(description="预计投产时间")
    private LocalDateTime woScheduleDatetime;

    /**
     * 时间投产时间
     */
    @Schema(description="时间投产时间")
    private LocalDateTime woStartDatetime;

    /**
     * 完结时间
     */
    @Schema(description="完结时间")
    private LocalDateTime woCloseDatetime;

    /**
     * 途程 ID（sys_route工艺路径ID）
     */
    @Schema(description="途程 ID（sys_route工艺路径ID）")
    private Integer routeId;

    /**
     * 投入数
     */
    @Schema(description="投入数")
    private Integer inputQty;

    /**
     * 产出数
     */
    @Schema(description="产出数")
    private Integer outputQty;

    /**
     * 标记
     */
    @Schema(description="标记")
    private String workFlag;

    /**
     * 状态
     */
    @Schema(description="状态")
    private String woStatus;

    /**
     * 预设线别ID(sys_pdline)
     */
    @Schema(description="预设线别ID(sys_pdline)")
    private Integer defaultPdlineId;

    /**
     * 开始制程ID(sys_route;sys_route_detail)
     */
    @Schema(description="开始制程ID(sys_route;sys_route_detail)")
    private Integer startProcessId;

    /**
     * 结束制程ID(sys_route;sys_route_detail)
     */
    @Schema(description="结束制程ID(sys_route;sys_route_detail)")
    private Integer endProcessId;

    /**
     * 客户ID(sys_customer)
     */
    @Schema(description="客户ID(sys_customer)")
    private Integer customerId;

    /**
     * PO单号
     */
    @Schema(description="PO单号")
    private String poNo;

    /**
     * 备注
     */
    @Schema(description="备注")
    private String remark;

    /**
     * 展开时间（打条码时间）
     */
    @Schema(description="展开时间（打条码时间）")
    private LocalDateTime releaseDatetime;

    /**
     * 机种名称
     */
    @Schema(description="机种名称")
    private Integer modelId;

    /**
     * 厂别ID
     */
    @Schema(description="厂别ID")
    private Integer factoryId;

    /**
     * 销售订单号（SO）
     */
    @Schema(description="销售订单号（SO）")
    private String salesOrder;

    /**
     * 烧机（老化时间）
     */
    @Schema(description="烧机（老化时间）")
    private Integer burninTime;

    /**
     * 报废数量
     */
    @Schema(description="报废数量")
    private Integer scrapQty;

    /**
     * 扩展1
     */
    @Schema(description="扩展1")
    private String woOption1;

    /**
     * 扩展2
     */
    @Schema(description="扩展2")
    private String woOption2;

    /**
     * 扩展3
     */
    @Schema(description="扩展3")
    private String woOption3;

    /**
     * 扩展4
     */
    @Schema(description="扩展4")
    private String woOption4;

    /**
     * 扩展5
     */
    @Schema(description="扩展5")
    private String woOption5;

    /**
     * 扩展6
     */
    @Schema(description="扩展6")
    private String woOption6;

    /**
     * 扩展7
     */
    @Schema(description="扩展7")
    private String woOption7;

    /**
     * 扩展8
     */
    @Schema(description="扩展8")
    private String woOption8;

    /**
     * 扩展9
     */
    @Schema(description="扩展9")
    private String woOption9;

    /**
     * 扩展10
     */
    @Schema(description="扩展10")
    private String woOption10;

    /**
     * 创建员工ID
     */
    @Schema(description="创建员工ID")
    private Integer createUserid;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 更新员工ID
     */
    @Schema(description="更新员工ID")
    private Integer updateUserid;

    /**
     * 更新时间
     */
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID",hidden=true)
    private Integer tenantId;

	private Integer pksId;

    private Integer salesQty;

}
