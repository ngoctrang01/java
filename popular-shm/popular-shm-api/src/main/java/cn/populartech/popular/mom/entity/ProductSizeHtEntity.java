package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 尺码信息历史表
 *
 * @author popular
 * @date 2025-12-15 14:58:28
 */
@Data
@TableName("product_size_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "尺码信息历史表")
public class ProductSizeHtEntity extends Model<ProductSizeHtEntity> {


	/**
	* 尺码编号
	*/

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

	private String sizeName;


	private String sizeType;

	private String description2;
}