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
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@Data
@TableName("wms_stock")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "库存")
public class WmsStockEntity extends Model<WmsStockEntity> {

    private static final long serialVersionUID = 1L;

	@TableId(type = IdType.ASSIGN_ID)
	private Integer id;

    @Schema(description="主键id")
    private Integer groupId;

	/**
	* 料卷编号
	*/
    @Schema(description="料卷编号 (条码)")
    private String reelNo;

	/**
	* 料号ID（sys_part）
	*/
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	* Date Code(周期)
	*/
    @Schema(description="Date Code(周期)")
    private String datecode;

	/**
	* 批次号
	*/
    @Schema(description="批次号")
    private String lotNo;

	/**
	* 数量
	*/
    @Schema(description="数量")
    private BigDecimal qty;

	/**
	* 状态（0：入库，1：出库,2:hold，3:盘点，4：逾期，5：报废）
	*/
    @Schema(description="状态（0：入库，1：出库,2:hold，3:盘点，4：逾期，5：报废）")
    private Integer status;

	/**
	* 储位ID（wms_location）
	*/
    @Schema(description="储位ID（wms_location）")
    private Integer locationId;

	/**
	* 仓库ID（wms_warehouse）
	*/
    @Schema(description="仓库ID（wms_warehouse）")
    private Long warehouseId;

	/**
	* 更新员工号
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="更新员工号")
    private Integer updateUserid;

	/**
	* 更新时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
	@Schema(description="更新时间")
    private LocalDateTime updateTime;

	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	* 存储类型（K:收货，Q:检验，U：入库）
	*/
    @Schema(description="存储类型（K:收货，Q:检验，U：入库）")
    private String stockType;

	/**
	* 彩盒号（g_wo_box）
	*/
    @Schema(description="彩盒号（g_wo_box）")
    private String boxNo;

	/**
	* 外箱号（g_wo_carton）
	*/
    @Schema(description="外箱号（g_wo_carton）")
    private String cartonNo;

	/**
	* 栈板号（g_wo_pallet）
	*/
    @Schema(description="栈板号（g_wo_pallet）")
    private String palletNo;

	/**
	* 单据号（wms_order）
	*/
    @Schema(description="单据号（wms_order）")
    private String orderNo;

	/**
	* 单据类型（wms_order_type_link_mvt）
	*/
    @Schema(description="单据类型（wms_order_type_link_mvt）")
    private String orderType;

	/**
	* 工单号
	*/
    @Schema(description="工单号")
    private String workOrder;

	/**
	* 线别ID（sys_pdline）
	*/
    @Schema(description="线别ID（sys_pdline）")
    private Integer pdlineId;

	/**
	* 制程ID（sys_process）
	*/
    @Schema(description="制程ID（sys_process）")
    private Integer processId;

	/**
	* 机台ID（sys_machine）
	*/
    @Schema(description="机台ID（sys_machine）")
    private Integer machineId;

	/**
	* 站位
	*/
    @Schema(description="站位")
    private String stationNo;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String remark;

	/**
	* 入库时间
	*/
    @Schema(description="入库时间")
    private LocalDateTime instockTime;

	/**
	* 失效日期（检验完成后自动清空）
	*/
    @Schema(description="失效日期（检验完成后自动清空）")
    private LocalDateTime invalidTime;

	/**
	* 上次操作源储位
	*/
    @Schema(description="上次操作源储位")
    private Integer lastOutWh;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;


	/**
	 * 单位
	 */
	@Schema(description="单位")
	private String unit;

	/**
	 * 生产日期
	 */
	@Schema(description="生产日期")
	private String produceDate;

	/**
	 * 发货日期
	 */
	@Schema(description="发货日期")
	private String sendDate;

	/**
	 * 流水号
	 */
	@Schema(description="流水号")
	private String serialNumber;

	/**
	 * 产品名称
	 */
	@Schema(description="产品名称")
	private String productName;

	/**
	 * 系统批号
	 */
	@Schema(description="系统批号")
	private String sysLotNo;

	/**
	 * 保质期
	 */
	@Schema(description="保质期")
	private String secureDate;

	/**
	 * jde工号
	 */
	@Schema(description="jde工号")
	private String jdeNo;

	@Schema(description = "锁定状态")
	private String lockStatus;

	@Schema(description="等级")
	private String level;
}