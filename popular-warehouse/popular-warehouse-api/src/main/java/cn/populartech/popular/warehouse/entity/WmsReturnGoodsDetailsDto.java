package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 退货详情表
 *
 * @author pig
 * @date 2023-10-04 20:18:36
 */
@Data
@TableName("wms_return_goods_details")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "退货详情表")
public class WmsReturnGoodsDetailsDto extends Model<WmsReturnGoodsDetailsDto> {


	/**
	* 退货id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="退货id")
    private Integer detailsId;

	/**
	* 退货单号
	*/
    @Schema(description="退货单号")
    private String returnId;

	/**
	 * 料号id
	 */
	@Schema(description="料号id")
	private String partId;

	/**
	* 退货数量
	*/
    @Schema(description="退货数量")
    private String returnNum;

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

	private String partNo;

	private String warehouseName;
}