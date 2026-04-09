package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 库存表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Data
@TableName("wms_stock_log")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "库存记录表")
public class WmsStockLog extends Model<WmsStockLog> {


	/**
	* 库存id
	*/
    @Schema(description="库存id")
    private Long stockId;

	/**
	* 条码
	*/
    @Schema(description="条码")
    private String cartonNo;
	/**
	 * 料号
	 */
	@Schema(description="料号")
	private Long partId;
	/**
	 * 数量
	 */
	@Schema(description="数量")
	private Integer qty;

	/**
	 * 状态
	 */
	@Schema(description="状态")
	private String status;
	/**
	 * 仓库编号
	 */
	@Schema(description="仓库编号")
	private Long warehouseId;

	/**
	 * 储位编号
	 */
	@Schema(description="储位编号")
	private Long locationId;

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
	 * 尺码编号
	 */
	@Schema(description="尺码编号")
	private Long sizeId;
	/**
	 * 部位编号
	 */
	@Schema(description="部位编号")
	private Long artId;
	/**
	 * 单位
	 */
	@Schema(description="单位")
	private String unit;
	/**
	 * 入库/出库时间
	 */
	@Schema(description="入库/出库时间")
	private LocalDateTime instockTime;

	/**
	 * 入库单号
	 */
	@Schema(description="入库单号")
	private String orderNo;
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

	/**
	 * 操作类型
	 */
	@Schema(description="操作类型 IN:入库 OUT:出库")
	private String operation;
}