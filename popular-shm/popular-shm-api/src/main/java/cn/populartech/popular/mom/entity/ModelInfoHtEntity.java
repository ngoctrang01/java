package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 模具历史表
 *
 * @author popular
 * @date 2025-12-18 15:35:57
 */
@Data
@TableName("model_info_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "模具历史表")
public class ModelInfoHtEntity extends Model<ModelInfoHtEntity> {


	/**
	* 模具编号
	*/
    @Schema(description="模具编号")
    private Long modelId;

	/**
	* 模具条码
	*/
    @Schema(description="模具条码")
    private String modelBarcode;

	/**
	* 型体编号
	*/
    @Schema(description="型体编号")
    private Long shapeId;

	/**
	* 尺码编号
	*/
    @Schema(description="尺码编号")
    private Long sizeId;

	/**
	* 每模双数
	*/
    @Schema(description="每模双数")
    private Float qty;

	/**
	* 生管回转
	*/
    @Schema(description="生管回转")
    private Integer rotateQty;

	/**
	* 客户回转
	*/
    @Schema(description="客户回转")
    private Integer customerQty;

	/**
	* 部位编号
	*/
    @Schema(description="部位编号")
    private Long artId;

	/**
	* 状态（1排模 2 上模）
	*/
    @Schema(description="状态（1排模 2 上模）")
    private String status;

	/**
	* 部门编号
	*/
    @Schema(description="部门编号")
    private Long deptId;

	/**
	* 操作类型（新增add 修改 update 删除 delete）
	*/
    @Schema(description="操作类型（新增add 修改 update 删除 delete）")
    private String operation;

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
	* 租户编号
	*/
    @Schema(description="租户编号")
    private Long tenantId;

	private String modelNo;

	private String enabled;

	private Long brandId;
}