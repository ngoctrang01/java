package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 订单详情表
 *
 * @author popular
 * @date 2025-12-19 14:59:19
 */
@Data
@TableName("order_base_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "订单详情表")
public class OrderBaseDetailEntity extends Model<OrderBaseDetailEntity> {


    @TableId(type = IdType.AUTO)
    private Long detailId;


    private Long orderId;

	/**
	* 新禾订单
	*/

    @Schema(description="新禾订单")
    private String shmNo;

	/**
	* 尺码编号
	*/

    @Schema(description="尺码编号")
    private Long sizeId;

	/**
	* 数量
	*/

    @Schema(description="数量")
    private Integer qty;
	/**
	 * 入库数量
	 */

	@Schema(description="入库数量")
	private Integer inStockQty;
	/**
	* 料号
	*/

    @Schema(description="料号")
    private Long partId;

	/**
	* 备注
	*/

    @Schema(description="备注")
    private String remarks;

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

    private Long deptId;
}