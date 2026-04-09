package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 排产表
 *
 * @author pig
 * @date 2023-10-27 10:35:50
 */
@Data
@TableName("wms_material_record")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "排产表")
public class WmsMaterialRecordEntity extends Model<WmsMaterialRecordEntity> {


	/**
	* 投料id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="投料id")
    private Integer id;

	/**
	* 产品料号
	*/
    @Schema(description="产品料号")
    private String productId;

	/**
	* 原料料号
	*/
    @Schema(description="原料料号")
    private String partId;

	/**
	* 批次号
	*/
    @Schema(description="批次号")
    private String lotNo;

	/**
	* 原材料批次号
	*/
    @Schema(description="原材料批次号")
    private String partLotNo;

	/**
	* 投料数量
	*/
    @Schema(description="投料数量")
    private BigDecimal num;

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

	@Schema(description="bomId")
	private Integer bomId;

	@Schema(description="状态")
	private Integer status;

	@Schema(description="料卷号")
	private String reelNo;

	@Schema(description = "制图流程id")
	private Integer processId;

	@Schema(description = "制图流程id")
	private String orderNo;

	@Schema(description = "制图流程id")
	private String machineCode;
}