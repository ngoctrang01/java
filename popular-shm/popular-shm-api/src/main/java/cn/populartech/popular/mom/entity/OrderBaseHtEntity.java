package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 订单信息主表历史记录
 *
 * @author popular
 * @date 2025-12-19 11:12:44
 */
@Data
@TableName("order_base_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "订单信息主表历史记录")
public class OrderBaseHtEntity extends Model<OrderBaseHtEntity> {




	/**
	* 订单编码
	*/

    @Schema(description="订单编码")
    private String orderNo;

	/**
	* 佳新订单
	*/

    @Schema(description="佳新订单")
    private String jhvNo;

	/**
	* 新禾订单
	*/

    @Schema(description="新禾订单")
    private String shmNo;

	/**
	* 型体编号
	*/

    @Schema(description="型体编号")
    private Long shapeId;

	/**
	* 颜色编号
	*/

    @Schema(description="颜色编号")
    private Long colorId;

	/**
	* 部位编号
	*/

    @Schema(description="部位编号")
    private Long artId;

	/**
	* 客户编号
	*/

    @Schema(description="客户编号")
    private Long customerId;

	/**
	* 国家编号
	*/

    @Schema(description="国家编号")
    private Long countryId;

	/**
	* 订单总数
	*/

    @Schema(description="订单总数")
    private Integer qty;

	/**
	* 预计交付时间（ETD）
	*/

    @Schema(description="预计交付时间（ETD）")
    private String estimatedTime;

	/**
	* 计划交付时间(ETD PLAN WEEK)
	*/

    @Schema(description="计划交付时间(ETD PLAN WEEK)")
    private String planWeek;

	/**
	* 收货时间(CUST RTD)
	*/

    @Schema(description="收货时间(CUST RTD)")
    private String custRtd;

	/**
	* 料号
	*/

    @Schema(description="料号")
    private Long partId;

	/**
	* 订单状态
	*/

    @Schema(description="订单状态")
    private String orderStatus;

	/**
	* 备注
	*/

    @Schema(description="备注")
    private String remarks;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;

	/**
	* 操作类型（新增add 修改 update 删除 delete）
	*/

    @Schema(description="操作类型（新增add 修改 update 删除 delete）")
    private String operation;

	/**
	* 订单编号
	*/

    @Schema(description="订单编号")
    private Long orderId;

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
	* 修改人
	*/

    @Schema(description="修改人")
    private String updateBy;

	/**
	* 修改时间
	*/

    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户编号
	*/

    @Schema(description="租户编号")
    private Long tenantId;

	private String custArt;

	private String poNo;

	private String crd;

	private String supperName;

	private String custPo;

	private String purchaseMonetaryUnit;

	private String createDate;

	private String estimatedTime2;

	private String poNo2;
}