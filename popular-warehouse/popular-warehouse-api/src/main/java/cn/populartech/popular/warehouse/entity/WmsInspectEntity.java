package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 检验执行表
 *
 * @author pig
 * @date 2023-09-27 20:51:25
 */
@Data
@TableName("wms_inspect")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "检验执行表")
public class WmsInspectEntity extends Model<WmsInspectEntity> {


	/**
	* 检验id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="检验id")
    private Integer inspectId;

	/**
	* 检验批次
	*/
    @Schema(description="检验批次")
    private String inspectCode;

	/**
	* 料号id
	*/
    @Schema(description="料号id")
    private String partId;

	/**
	* 检验类型
	*/
    @Schema(description="检验类型")
    private String inspectType;

	/**
	* 检验工序
	*/
    @Schema(description="检验工序")
    private String inspectProcess;

	/**
	* 状态(0:未检,1:检验中;2:完结)
	*/
    @Schema(description="状态(0:未检,1:检验中;2:完结)")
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

	/**
	 * 是否可用
	 */
	@Schema(description="是否可用")
	private Integer isUse;

	/**
	 * 建议
	 */
	@Schema(description="建议")
	private String suggest;

	/**
	 * 是否合格
	 */
	@Schema(description="是否合格")
	private Integer isQualify;

	/**
	 * 等级
	 */
	@Schema(description="等级")
	private String level;

	/**
	 * 检查状态
	 */
	@Schema(description="检查状态")
	private Integer reCheck;
}