package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 型体历史记录表
 *
 * @author popular
 * @date 2025-12-15 11:00:24
 */
@Data
@TableName("product_shape_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "型体历史记录表")
public class ProductShapeHtEntity extends Model<ProductShapeHtEntity> {


	/**
	* 型体编号
	*/

    @Schema(description="型体编号")
    private Long shapeId;

	/**
	* 型体编码
	*/

    @Schema(description="型体编码")
    private String shapeCode;

	/**
	* 型体名称
	*/

    @Schema(description="型体名称")
    private String shapeName;

	/**
	* 描述
	*/

    @Schema(description="描述")
    private String description;

	/**
	* 是否使用
	*/

    @Schema(description="是否使用")
    private String enabled;

	/**
	* 品牌编号
	*/

    @Schema(description="品牌编号")
    private Long brandId;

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

	private Double lossNumber;
}