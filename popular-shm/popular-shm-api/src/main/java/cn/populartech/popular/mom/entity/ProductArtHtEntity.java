package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 部位历史表
 *
 * @author popular
 * @date 2025-12-15 16:17:27
 */
@Data
@TableName("product_art_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "部位历史表")
public class ProductArtHtEntity extends Model<ProductArtHtEntity> {


	/**
	* 部位编号
	*/
    @Schema(description="部位编号")
    private Long artId;

	/**
	* 部位编码
	*/
    @Schema(description="部位编码")
    private String artCode;

	/**
	* 部位名称
	*/
    @Schema(description="部位名称")
    private String artName;

	/**
	* 是否可用
	*/
    @Schema(description="是否可用")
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

	private String description;

	private String description2;
}