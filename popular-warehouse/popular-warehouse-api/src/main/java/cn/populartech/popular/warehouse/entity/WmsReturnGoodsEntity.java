package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 退货表
 *
 * @author pig
 * @date 2023-10-04 20:18:09
 */
@Data
@TableName("wms_return_goods")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "退货表")
public class WmsReturnGoodsEntity extends Model<WmsReturnGoodsEntity> {


	/**
	* 退货id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="退货id")
    private Integer returnId;

	/**
	* 退货单号
	*/
    @Schema(description="退货单号")
    private String returnNo;

	/**
	* 关联单号
	*/
    @Schema(description="关联单号")
    private String relationId;

	/**
	* 状态(0:初始,1:退料中)
	*/
    @Schema(description="状态(0:初始,1:退料中)")
    private Integer status;

	/**
	* 仓库id
	*/
    @Schema(description="仓库id")
    private int warehouseId;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String notes;

	/**
	* 是否可用（可用/停用）
	*/
    @Schema(description="是否可用（可用/停用）")
    private Integer enabled;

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
}