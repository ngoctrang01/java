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

import cn.populartech.popular.warehouse.entity.WmsStockEntity;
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
@Schema(description = "分页查询结果")
public class WmsStockPageResp extends WmsStockEntity {


	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;

	private String partDesc;



	@Schema(description="仓库编码*&")
	private String warehouseNo;

	/**
	 * 仓库名称*&
	 */
	@Schema(description="仓库名称*&")
	private String warehouseName;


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

	@Schema(description="序列")
	private Integer id;

}