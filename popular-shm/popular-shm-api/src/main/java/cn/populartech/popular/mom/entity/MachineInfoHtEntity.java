package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 机台历史记录表
 *
 * @author popular
 * @date 2025-12-18 15:24:26
 */
@Data
@TableName("machine_info_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "机台历史记录表")
public class MachineInfoHtEntity extends Model<MachineInfoHtEntity> {


	/**
	* 机台编号
	*/
    @Schema(description="机台编号")
    private Integer machineId;

	/**
	* 机台编码
	*/
    @Schema(description="机台编码")
    private String machineCode;

	/**
	* 机台名称
	*/
    @Schema(description="机台名称")
    private String machineName;

	/**
	* 机台类型
	*/
    @Schema(description="机台类型")
    private Long typeId;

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
	* 枪数
	*/
    @Schema(description="枪数")
    private Integer gunQty;

	/**
	* 孔位数
	*/
    @Schema(description="孔位数")
    private Integer holeQty;

	/**
	* 操作类型（新增add 修改 update 删除 delete）
	*/
    @Schema(description="操作类型（新增add 修改 update 删除 delete）")
    private String operation;

	/**
	* 站位数
	*/
    @Schema(description="站位数")
    private Integer stationQty;

	/**
	* 创建人
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改人
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改人")
    private String updateBy;

	/**
	* 修改时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户编号
	*/
    @Schema(description="租户编号")
    private Long tenantId;

	private Long stageId;
}