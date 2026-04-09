package cn.populartech.popular.warehouse.entity;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 取号详情表
 *
 * @author popular
 * @date 2025-12-30 17:00:11
 */
@Data
@TableName("order_instock_log")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "订单入库记录表")
public class OrderInStockLog extends Model<OrderInStockLog> {

	/**
	 * 订单ID
	 */
	@Schema(description="订单ID")
	private Long orderId;
	/**
	 * 订单详情ID
	 */
	@Schema(description="订单详情ID")
	private Long detailId;
	/**
	 * 入库时间
	 */
	@Schema(description="入库时间")
	private String instockTime;
	/**
	 * 入库数
	 */
	@Schema(description="入库数")
	private Integer instcokQty;
	/**
	 * 创建人
	 */
	@Schema(description="创建人")
	private String createBy;

	/**
	 * 创建时间
	 */
	@Schema(description="创建时间")
	private LocalDateTime createTime;


	/**
	 * 租户ID
	 */
	@Schema(description="租户ID")
	private Long tenantId;

	/**
	 * 部门ID
	 */
	@Schema(description="部门ID")
	private Long deptId;
}
