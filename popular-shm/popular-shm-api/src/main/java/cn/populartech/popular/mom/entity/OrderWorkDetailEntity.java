package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 工单详情表
 *
 * @author popular
 * @date 2025-12-23 15:24:39
 */
@Data
@TableName("order_work_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工单详情表")
public class OrderWorkDetailEntity extends Model<OrderWorkDetailEntity> {

	@TableId(type = IdType.AUTO)
	private Long detailId;

	/**
	* 工单号
	*/

    @Schema(description="工单号")
    private String workOrder;

	/**
	* 新禾订单
	*/



	/**
	* 尺码编号
	*/

    @Schema(description="尺码编号")
    private Long sizeId;

	/**
	* 站位
	*/

    @Schema(description="站位")
    private Integer station;

	/**
	* 派工数量
	*/

    @Schema(description="派工数量")
    private Integer qty;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;

	/**
	* 模具编号
	*/

    @Schema(description="模具编号")
    private Long modelId;
 
	/**
	* workId
	*/

    @Schema(description="workId")
    private Long workId;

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

	private Integer outerLayerNo;

	private Integer insideNo;

    @Schema(description="型体编号")
    private Long shapeId;

	/**
	 * 颜色编号
	 */

    @Schema(description="颜色编号")
    private Long colorId;
}