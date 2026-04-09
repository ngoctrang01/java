package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 单位历史表
 *
 * @author popular
 * @date 2025-12-15 17:47:31
 */
@Data
@TableName("sys_unit_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单位历史表")
public class SysUnitHtEntity extends Model<SysUnitHtEntity> {


	/**
	* 单位编号
	*/

    @Schema(description="单位编号")
    private Integer unitId;

	/**
	* 单位符号
	*/

    @Schema(description="单位符号")
    private String unitCode;

	/**
	* 单位名称
	*/

    @Schema(description="单位名称")
    private String unitName;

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