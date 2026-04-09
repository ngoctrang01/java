package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 盘点表
 *
 * @author pig
 * @date 2023-10-13 17:40:05
 */
@Data
@TableName("wms_pd_tmp")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "盘点表")
public class WmsPdTmpEntity extends Model<WmsPdTmpEntity> {


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 订单id
	*/
    @Schema(description="订单id")
    private String orderId;

	/**
	* 盘点数量
	*/
    @Schema(description="盘点数量")
    private BigDecimal pdNum;

	/**
	* 状态
	*/
    @Schema(description="状态")
    private Integer status;

	/**
	* 创建人
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改人
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改人")
    private String updateBy;

	/**
	* 修改时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 所属租户ID
	*/
    @Schema(description="所属租户ID")
    private Long tenantId;

	/**
	 * 库存ID
	 */
	@Schema(description="库存ID")
	private String stockId;

	/**
	 * 订单id
	 */
	@Schema(description="详情id")
	private String detailId;
}
