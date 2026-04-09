package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 原材料入库表
 *
 * @author pig
 * @date 2023-10-05 17:24:31
 */
@Data
@TableName("wms_order_input_tmp")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "原材料入库表")
public class WmsOrderInputTmpEntity extends Model<WmsOrderInputTmpEntity> {


	/**
	* 入库id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="入库id")
    private Integer inputId;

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
    private String inputNum;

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