package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 机台类型表
 *
 * @author popular
 * @date 2025-12-18 14:55:18
 */
@Data
@TableName("machine_type_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "机台类型历史表")
public class MachineTypeHtEntity extends Model<MachineTypeHtEntity> {


	/**
	* 类型编号
	*/
    @Schema(description="类型编号")
    private Long machineTypeId;

	/**
	* 类型编码
	*/
    @Schema(description="类型编码")
    private String machineTypeCode;

	/**
	* 类型名称
	*/
    @Schema(description="类型名称")
    private String machineTypeName;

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