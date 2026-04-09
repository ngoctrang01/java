package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 配方详情历史表
 *
 * @author popular
 * @date 2025-12-15 20:58:36
 */
@Data
@TableName("product_recipe_detail_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "配方详情历史表")
public class ProductRecipeDetailHtEntity extends Model<ProductRecipeDetailHtEntity> {


	/**
	* 料号编号
	*/

    @Schema(description="料号编号")
    private Long itemPartId;

	/**
	* 制程编号
	*/

    @Schema(description="制程编号")
    private Long processId;

	/**
	* 数量
	*/

    @Schema(description="数量")
    private Double amount;

	/**
	* 是否可用
	*/

    @Schema(description="是否可用")
    private String enabled;

	/**
	* 配方表编号
	*/

    @Schema(description="配方表编号")
    private Long recipeId;
 
	/**
	* detailId
	*/

    @Schema(description="detailId")
    private Long detailId;

    private String operation;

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

    private Long sizeId;

    private Long unitId;
}