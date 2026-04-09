package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 颜色信息表
 *
 * @author popular
 * @date 2025-12-15 15:41:25
 */
@Data
@TableName("product_color")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "颜色信息表")
public class ProductColorEntity extends Model<ProductColorEntity> {


	/**
	* 颜色编号
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="颜色编号")
    private Long colorId;

	/**
	* 颜色编码
	*/

    @Schema(description="颜色编码")
    private String colorCode;

	private String colorName;

	/**
	* 颜色描述
	*/

    @Schema(description="颜色描述")
    private String description;

	/**
	* 是否使用
	*/

    @Schema(description="是否使用")
    private String enabled;

	/**
	* 品牌编号(product_brand)
	*/

    @Schema(description="品牌编号(product_brand)")
    private Long brandId;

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

	private String colorType;

	private String pantoneCode;
}