package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 检验结果表
 *
 * @author pig
 * @date 2023-10-01 00:18:29
 */
@Data
@TableName("wms_inspect_result")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "检验结果表")
public class WmsInspectResultEntity extends Model<WmsInspectResultEntity> {


	/**
	* 结果id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="结果id")
    private Integer resultId;

	/**
	* 检验id
	*/
    @Schema(description="检验id")
    private String inspectId;

	/**
	* 测试项目id
	*/
    @Schema(description="测试项目id")
    private String itemId;

	/**
	 * 检验结果
	 */
	@Schema(description="检验结果")
	private String resultValue;

	/**
	* 状态(0:保存,1:确认)
	*/
    @Schema(description="状态(0:保存,1:确认)")
    private Integer status;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String notes;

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