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

import java.time.LocalDateTime;

/**
 * 
 *
 * @author hua
 * @date 2025-06-26 15:37:08
 */
@Data
@TableName("g_material")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "物料表")
public class GMaterial extends Model<GMaterial> {

    private static final long serialVersionUID = 1L;

    /**
     * RT_ID
     */
    @Schema(description="RT单号ID")
    private Integer rtId;

    /**
     * 料号ID(sys_part)
     */
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

    /**
     * DateCode 周期
     */
    @Schema(description="DateCode周期")
    private String dateCode;

    /**
     * MATERIAL_NO 物料编号
     */
    @Schema(description="物料编号")
    private String materialNo;

    /**
     * 物料数量
     */
    @Schema(description="物料数量 MATERIAL_QTY")
    private Integer materialQty;

    /**
     * 料卷编号
     */
    @Schema(description="料卷编号 REEL_NO")
    private String reelNo;

    /**
     * 料卷数量
     */
    @Schema(description="料卷数量 REEL_QTY")
    private Integer reelQty;

    /**
     * 状态
     */
    @Schema(description="状态 STATUS")
    private Integer Status;

    /**
     * 储位ID  LOCATION_ID
     */
    @Schema(description="储位ID LOCATION_ID")
    private Integer locationId;

    /**
     * 仓库ID  WAREHOUSE_ID
     */
    @Schema(description="仓库ID  WAREHOUSE_ID （wms_warehouse）")
    private String warehouseId;

    /**
     * 更新员工ID (sys_user)
     */
    @Schema(description="更新员工ID (sys_user)")
    private Integer updateUserId;

    /**
     * 更新时间 UPDATE_TIME
     */
    @Schema(description="更新时间 UPDATE_TIME")
    private  LocalDateTime updateTime;

    /**
     * 备注 REMARK
     */
    @Schema(description="备注 REMARK")
    private String reMark;

    /**
     * 版本 VERSION
     */
    @Schema(description="版本 VERSION")
    private String Version;

    /**
     * RELEASE_QTY
     */
    @Schema(description="RELEASE_QTY")
    private Integer releaseQty;

    /**
     * KEEP_QTY
     */
    @Schema(description="KEEP_QTY")
    private Integer keepQty;

    /**
     * 供应商ID（sys_vendor）
     */
    @Schema(description="供应商ID (sys_vendor)")
    private Integer vendorId;

    /**
     * 批次 LOT
     */
    @Schema(description="批次 LOT")
    private String Lot;

    /**
     * RT单允收 时间  RT_RECEIVE_TIME
     */
    @Schema(description="RT单允收 时间  RT_RECEIVE_TIME")
    private LocalDateTime rtReceiveTime;

    /**
     * Reel 编号备忘  REEL_MEMO
     */
    @Schema(description="Reel 编号备忘  REEL_MEMO")
    private String reelMemo;

    /**
     * RT单项次号 RT_SEQ
     */
    @Schema(description="RT单项次号 RT_SEQ")
    private Integer rtSeq;

    /**
     * 允收时间 INVENTORY_TIME
     */
    @Schema(description="允收时间 INVENTORY_TIME")
    private LocalDateTime inventoryTime;

    /**
     * 允收员工ID INVENTORY_EMPID
     */
    @Schema(description="允收员工ID INVENTORY_EMPID")
    private Integer inventoryEmpId;

    /**
     * WH_USEAL_TIME
     */
    @Schema(description="WH_USEAL_TIME")
    private LocalDateTime WHUsealTime;

    /**
     * 租户ID
     */
    @Schema(description="租户ID tenant_id (sys_tenant)")
    private Integer tenantId;

    /**
     * 条码打印次数 PRINT_NUM
     */
    @Schema(description="条码打印次数 PRINT_NUM")
    private Integer printNum;

    /**
     * 条码打印时间 PRINT_TIME
     * * */
    @Schema(description="条码打印时间 PRINT_TIME")
    private LocalDateTime printTime;

}
