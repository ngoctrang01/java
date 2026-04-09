package cn.populartech.popular.warehouse.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/11 8:10 PM
 * @Modified By
 */
@Data
public class AppWmsOrderPageReq {

	@NotNull(message = "单据类型不能为空")
	@Schema(description="单据类型 可以通过接口（文档搜索接口 orderTypeSelection）查看不同的单据类型 类型 原材料收料=0101,原材料退料=0505,工单发料(产线发料)=0401, 工单退料=0302，杂收单=0303，杂发单=0403,成品入库单=0312,成品出库单=0411，盘点单=0701,调拨单=0321")
	private String orderType;

	@Schema(description="单号模糊查询")
	private String orderNo;
}
