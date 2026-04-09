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

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 禁用与解禁
 *
 * @author pig
 * @date 2023-05-04 12:16:12
 */
@Data
@Schema(description = "分页查询参数")
public class WmsStockPageReq {

    private static final long serialVersionUID = 1L;



	/**
	* 料号ID（sys_part）
	*/
    @Schema(description="料号ID（sys_part）")
    private Integer partId;

	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;


	/**
	 * 仓库ID（wms_warehouse）
	 */
	@Schema(description="仓库ID（wms_warehouse）")
	private Integer warehouseId;


	@Schema(description="仓库编码*&")
	private String warehouseNo;

	/**
	 * 仓库名称*&
	 */
	@Schema(description="仓库名称*&")
	private String warehouseName;


	/**
	 * 储位ID（wms_location）
	 */
	@Schema(description="储位ID（wms_location）")
	private Integer locationId;

	/**
	 * 储位编号*&
	 */
	@Schema(description="储位编号*&")
	private String locationNo;

	/**
	 * 储位名称*&
	 */
	@Schema(description="储位名称*&")
	private String locationName;


	// 前端的是否可用，应该是状态已经确认
    @Schema(description="状态（0：入库，1：出库,2:hold，3:盘点，4：逾期，5：报废）")
    private Integer status;


	/**
	* 供应商ID（sys_vendor）
	*/
    @Schema(description="供应商ID（sys_vendor）")
    private Integer vendorId;

	/**
	 * 供应商代码
	 */
	@Schema(description="供应商代码")
	private String vendorCode;

	/**
	 * 供应商名称
	 */
	@Schema(description="供应商名称")
	private String vendorName;


	/**
	 * 批次号
	 */
	@Schema(description="批次号")
	private String lotNo;

	private String sysLotNo;


	@Schema(description="料卷编号 (条码)")
	private String reelNo;

	private List<Integer> wasIds;
	private List<Integer> loIds;

}