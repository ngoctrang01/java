package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 品牌历史记录
 *
 * @author popular
 * @date 2025-12-11 15:55:47
 */
@Data
@TableName("product_brand_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "品牌历史记录")
public class ProductBrandHtEntity extends Model<ProductBrandHtEntity> {


	/**
	* 品牌编号
	*/

    @Schema(description="品牌编号")
    private Long brandId;

	/**
	* 品牌编码
	*/

    @Schema(description="品牌编码")
    private String brandCode;

	/**
	* 品牌名称
	*/

    @Schema(description="品牌名称")
    private String brandName;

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
	* 规则组合
	*/

    @Schema(description="规则组合")
    private Long ruleIds;

	/**
	* 模板组合
	*/

    @Schema(description="模板组合")
    private Long templateIds;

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
}