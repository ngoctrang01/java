package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/6 10:38 AM
 * @Modified By
 */
@Data
public class WmsOrderDetailPageReq {

	@NotNull(message = "单据类型不能为空")
	@Schema(description="单据类型 可以通过接口（文档搜索接口 orderTypeSelection）查看不同的单据类型 类型 原材料收料=0101,原材料退料=0505,工单发料(产线发料)=0401, 工单退料=0302，杂收单=0303，杂发单=0403,成品入库单=0312,成品出库单=0411，盘点单=0701,调拨单=0321")
	private String orderType;

	@NotNull(message = "单据ID不能为空")
	@Schema(description="单据ID（wms_order）")
	private Integer orderId;

	@Schema(description="料号 ID（sys_part）*")
	private Integer partId;

	@Schema(description="料号")
	private String partNo;

	@Schema(description="状态（0:准备 ;1：执行中；2：已完成）")
	private Integer status;

	@Schema(description="仓库id,如果是调拨单则为源仓库id")
	private Integer sourceWhid;

	@Schema(description="仓库id,如果是调拨单则为源仓库Code")
	private String sourceWhNo;

	@Schema(description="仓库id,如果是调拨单则为源仓库名")
	private String sourceWhName;

	@Schema(description="目标仓别ID(wms_warehouse)（按单需求决定是否编辑*）")
	private Integer targetWhid;

	@Schema(description="目标仓库编号")
	private String targetWhNo;

	@Schema(description="目标仓库名称")
	private String targetWhName;

	@Schema(description="源储位ID（wms_location）（按单需求决定是否编辑*）")
	private Integer sourceLocid;

	@Schema(description="源储位编号*&")
	private String sourceLocNo;

	@Schema(description="源储位名称*&")
	private String sourceLocName;

	@Schema(description="目标储位ID（wms_location）（按单需求决定是否编辑*）")
	private Integer targetLocid;

	@Schema(description="目标储位编号*&")
	private String targetLocNo;

	@Schema(description="目标储位名称*&")
	private String targetLocName;


	@Schema(description="是否有效*")
	private String enabled;

	private String warehouseName;
}
