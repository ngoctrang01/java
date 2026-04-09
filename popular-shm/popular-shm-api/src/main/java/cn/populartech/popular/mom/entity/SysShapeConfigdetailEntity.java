package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 工艺设置详情表
 *
 * @author popular
 * @date 2025-12-16 10:36:53
 */
@Data
@TableName("sys_shape_configdetail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工艺设置详情表")
public class SysShapeConfigdetailEntity extends Model<SysShapeConfigdetailEntity> {


	/**
	* 配置编号
	*/
	@TableId
	private Long detailId;

    @Schema(description="配置编号")
    private Long configId;

	/**
	* 尺码编号
	*/

    @Schema(description="尺码编号")
    private Long sizeId;

	/**
	* 大包数量
	*/

    @Schema(description="大包数量")
    private Integer bigQty;

	/**
	* 小包数量
	*/

    @Schema(description="小包数量")
    private Integer smallQty;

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
}