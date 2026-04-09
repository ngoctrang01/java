package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/10 11:04 AM
 * @Modified By
 */
@Data
public class WmsStockDetail extends WmsStockEntity {
	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;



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
}
