package cn.populartech.popular.warehouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/5 6:11 PM
 * @Modified By
 */
@Data
@Schema(description = "单据分页查询请求参数")
public class WmsOrderPageReq {

	@NotNull(message = "单据类型不能为空")
	@Schema(description="单据类型 可以通过接口（文档搜索接口 orderTypeSelection）查看不同的单据类型 类型 原材料收料=0101,原材料退料=0505,工单发料(产线发料)=0401, 工单退料=0302，杂收单=0303，杂发单=0403,成品入库单=0312,成品出库单=0411，盘点单=0701,调拨单=0321")
	private String orderType;

	@Schema(description="单据类型id（wms_order_type_link_mvt）（不同的单据类型不一样）可以通过接口（文档搜索接口 orderTypeSelection） 获取")
	private Integer orderTypeId;

	@Schema(description="单号")
	private String orderNo;

	@Schema(description="关联单号")
	private String relationOrder;

	@Schema(description="供应商ID（sys_vendor）*&")
	private Integer vendorId;

	/**
	 * 供应商编码
	 */
	@Schema(description="供应商编码")
	private String vendorCode;

	/**
	 * 供应商名称
	 */
	@Schema(description="供应商名称")
	private String vendorName;



	/**
	 * 是否可用*&
	 */
	@Schema(description="是否可用*&")
	private String enabled;

	@Schema(description="单据状态(0：初始；1：执行；2：WMS提交完成；3：作废)&")
	private String status;
	@Schema(description="单据状态(0：初始；1：执行；2：WMS提交完成；3：作废)&")
	private List<String> statusIn;

	@Schema(description="客户ID")
	private Integer customsId;

	/**
	 * 代码
	 */
	@Schema(description="代码")
	private String customerCode;

	/**
	 * 名称
	 */
	@Schema(description="名称")
	private String customerName;

	private Integer type;

	private Integer partId;

	private Integer  tenantId;
}
