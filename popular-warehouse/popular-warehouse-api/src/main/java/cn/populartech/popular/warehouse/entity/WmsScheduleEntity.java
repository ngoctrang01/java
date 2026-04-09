package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 排产表
 *
 * @author pig
 * @date 2023-09-26 14:56:42
 */
@Data
@TableName("wms_schedule")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "排产表")
public class WmsScheduleEntity extends Model<WmsScheduleEntity> {


	/**
	* 排班ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="排班ID")
    private Integer scheduleId;

	/**
	* 机台ID
	*/
    @Schema(description="机台ID")
    private Integer machineId;

	/**
	* 型号
	*/
    @Schema(description="型号")
    private String modelCode;

	/**
	* 是否排产(0:停产,1:排产)
	*/
    @Schema(description="是否排产(0:停产,1:排产)")
    private String isProduce;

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