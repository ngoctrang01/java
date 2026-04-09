package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 料号属性类型历史表
 *
 * @author popular
 * @date 2025-12-12 16:34:25
 */
@Data
@TableName("sys_attrtype_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "料号属性类型历史表")
public class SysAttrtypeHtEntity extends Model<SysAttrtypeHtEntity> {


	/**
	* 编号
	*/

    @Schema(description="编号")
    private Long typeId;

	/**
	* 类型名称
	*/

    @Schema(description="类型名称")
    private String typeName;

	/**
	* 类型编码
	*/

    @Schema(description="类型编码")
    private String typeCode;

	/**
	* 类型描述
	*/

    @Schema(description="类型描述")
    private String typeDesc;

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

	private Long deptId;
}