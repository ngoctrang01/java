package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 原材料入库表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Data
@TableName("wms_order_out")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "原材料出库表")
public class WmsOrderOut extends Model<WmsOrderOut> {


	/**
	* 入库id
	*/
	@TableId(type = IdType.AUTO)
    @Schema(description="入库id")
    private Long outId;

	/**
	* 仓库id
	*/
    @Schema(description="仓库id")
    private Integer warehouseId;

	/**
	 * 出库单据号
	 */
	@Schema(description="出库单据号")
	@NotNull(message = "出库单据号不能为空")
	private String outOrderNo;


	/**
	* 状态
	*/
    @Schema(description="状态")
    private String status;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String remarks;

	/**
	* 是否可用（可用/停用）
	*/
    @Schema(description="是否可用（Y可用/N停用）")
    private String enabled;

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
	 * 部门id
	 */
	@Schema(description="部门id")
	private Long deptId;

	/**
	* 所属租户ID
	*/
    @Schema(description="所属租户ID")
    private Long tenantId;
}