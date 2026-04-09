package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 五金仓临时表
 *
 * @author pig
 * @date 2023-10-12 09:53:31
 */
@Data
@TableName("wms_hardware_record")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "五金仓临时表")
public class WmsHardwareRecordEntity extends Model<WmsHardwareRecordEntity> {


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 仓库id
	*/
    @Schema(description="仓库id")
    private String warehouseId;

	/**
	* 储位id
	*/
    @Schema(description="储位id")
    private String locationId;

	/**
	* 料号id
	*/
    @Schema(description="料号id")
    private String partId;

	/**
	* 批次
	*/
    @Schema(description="批次")
    private String batchNum;

	/**
	* 入库数量
	*/
    @Schema(description="入库数量")
    private BigDecimal inputNum;

	/**
	* 状态
	*/
    @Schema(description="状态")
    private Integer status;

	/**
	* 操作人员
	*/
    @Schema(description="操作人员")
    private String operateId;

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

	@Schema(description="类型")
	private Integer type;

	@Schema(description="备注")
	private String notes;
}