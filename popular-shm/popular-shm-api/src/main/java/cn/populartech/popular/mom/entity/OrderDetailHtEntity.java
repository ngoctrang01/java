package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 工单详情历史表
 *
 * @author popular
 * @date 2025-12-19 15:03:29
 */
@Data
@TableName("order_detail_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工单详情历史表")
public class OrderDetailHtEntity extends Model<OrderDetailHtEntity> {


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
	* 料号
	*/

    @Schema(description="料号")
    private Long partId;

	/**
	* 备注
	*/

    @Schema(description="备注")
    private String remarks;
 
	/**
	* detailId
	*/

    @Schema(description="detailId")
    private Long detailId;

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

    private Long orderId;
    /**
     * 租户编号
     */
    @Schema(description="租户编号")
    private Long tenantId;

    private Long deptId;

    private String operation;

    private Long unitId;
}