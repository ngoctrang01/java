package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 尺码信息表
 *
 * @author popular
 * @date 2025-12-15 14:57:58
 */
@Data
@TableName("product_size")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "尺码信息表")
public class ProductSizeEntity extends Model<ProductSizeEntity> {


	/**
	* 尺码编号
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="尺码编号")
    private Long sizeId;

	/**
	* 尺码代码
	*/
    @Schema(description="尺码代码")
    private String sizeCode;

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
	* 排序
	*/
    @Schema(description="排序")
    private Integer sort;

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

	private String sizeName;

	private String sizeType;

	private String description2;


}