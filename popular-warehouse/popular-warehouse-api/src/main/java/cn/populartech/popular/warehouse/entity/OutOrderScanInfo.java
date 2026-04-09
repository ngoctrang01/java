package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 扫码临时表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Data
@TableName("out_order_scaninfo")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "扫码临时表")
public class OutOrderScanInfo extends Model<OutOrderScanInfo> {


	/**
	* 入库id
	*/
	@TableId(type = IdType.AUTO)
    @Schema(description="id")
    private Integer scanId;

	/**
	 * 条码号
	 */
	@Schema(description="条码号")
	private String cartonNo;

	/**
	 * 状态
	 */
	@Schema(description="状态 1-待出库 2-已出库")
	private String status;

	/**
	 * 出库id
	 */
	@Schema(description="出库id")
	private Long outId;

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