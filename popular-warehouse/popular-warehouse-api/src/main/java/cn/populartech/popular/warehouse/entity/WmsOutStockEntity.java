package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 成品出库表
 *
 * @author pig
 * @date 2023-10-09 17:14:44
 */
@Data
@TableName("wms_out_stock")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "成品出库表")
public class WmsOutStockEntity extends Model<WmsOutStockEntity> {


	/**
	* 入库id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="入库id")
    private Integer outId;

	/**
	* 仓库id
	*/
    @Schema(description="仓库id")
    private String customerId;

	/**
	 * 出货单id
	 */
	@Schema(description="出货单id")
	private String orderId;

	/**
	* 料号id
	*/
    @Schema(description="料号id")
    private String partId;

	/**
	* 入库数量
	*/
    @Schema(description="入库数量")
    private BigDecimal inputNum;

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

	/**
	 * 流水号
	 */
	@Schema(description="流水号")
	private String serialNumber;

	/**
	 * 生产日期
	 */
	@Schema(description="生产日期")
	private String produceDate;

	/**
	 * 重量
	 */
	@Schema(description="重量")
	private String weight;
	/**
	 * 状态
	 */
	@Schema(description="状态")
	private Integer status;

	/**
	 * 状态
	 */
	@Schema(description="类型")
	private Integer type;

}