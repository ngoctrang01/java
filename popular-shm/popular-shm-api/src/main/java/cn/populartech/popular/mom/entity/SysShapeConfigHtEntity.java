package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 工艺设置历史表
 *
 * @author popular
 * @date 2025-12-16 10:49:25
 */
@Data
@TableName("sys_shape_config_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工艺设置历史表")
public class SysShapeConfigHtEntity extends Model<SysShapeConfigHtEntity> {


	/**
	* 配置编号
	*/

    @Schema(description="配置编号")
    private Long configId;

	/**
	* 品牌编号
	*/

    @Schema(description="品牌编号")
    private Long brandId;

	/**
	* 型体编号
	*/

    @Schema(description="型体编号")
    private Long shapeId;

	/**
	* 部位编号
	*/

    @Schema(description="部位编号")
    private Long artId;

	/**
	* 颜色编号
	*/

    @Schema(description="颜色编号")
    private Long colorId;

	/**
	* 涂程编号
	*/

    @Schema(description="涂程编号")
    private Long routeId;

	/**
	* 条码规则
	*/

    @Schema(description="条码规则")
    private Long ruleId;

	/**
	* 条码模板
	*/

    @Schema(description="条码模板")
    private Long templateId;

	/**
	* 是否使用
	*/

    @Schema(description="是否使用")
    private String enabled;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;

	/**
	* 创建人
	*/

    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间
	*/

    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改人
	*/

    @Schema(description="修改人")
    private String updateBy;

	/**
	* 修改时间
	*/

    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户编号
	*/

    @Schema(description="租户编号")
    private Long tenantId;

	private String operation;

	private Long startProcess;

	private Long endProcess;
}