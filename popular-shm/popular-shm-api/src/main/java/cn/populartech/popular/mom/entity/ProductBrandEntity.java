package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 品牌信息表
 *
 * @author popular
 * @date 2025-12-11 15:48:27
 */
@Data
@TableName("product_brand")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "品牌信息表")
public class ProductBrandEntity extends Model<ProductBrandEntity> {


	/**
	* 品牌编号
	*/
    @TableId(type = IdType.AUTO)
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