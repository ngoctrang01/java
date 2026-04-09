package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 配方信息历史表
 *
 * @author popular
 * @date 2025-12-15 20:26:56
 */
@Data
@TableName("product_recioe_info_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "配方信息历史表")
public class ProductRecioeInfoHtEntity extends Model<ProductRecioeInfoHtEntity> {


	/**
	* 配方编码
	*/

    @Schema(description="配方编码")
    private String recipeCode;

	/**
	* 配方名称
	*/

    @Schema(description="配方名称")
    private String recipeName;

	/**
	* 描述
	*/

    @Schema(description="描述")
    private String description;

	/**
	* 版本
	*/

    @Schema(description="版本")
    private String version;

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
	* 料号
	*/

    @Schema(description="料号")
    private Long partId;
 
	/**
	* recipeId
	*/

    @Schema(description="recipeId")
    private Long recipeId;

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

	private Long shapeId;
}