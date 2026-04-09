package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-13 16:43:10
 */
@Data
@TableName("sys_parttemplate_terminal")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysParttemplateTerminalEntity extends Model<SysParttemplateTerminalEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 模版编码
	*/
    @Schema(description="模版编码")
    private Integer templateId;

	/**
	* 线别编码
	*/
    @Schema(description="线别编码")
    private Integer pdlineId;

	/**
	* 区段编码
	*/
    @Schema(description="区段编码")
    private Integer stageId;

	/**
	* 制程编码
	*/
    @Schema(description="制程编码")
    private Integer processId;

	/**
	* 站点编码
	*/
    @Schema(description="站点编码")
    private Integer terminalId;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;

	/**
	* 部门编码
	*/
    @Schema(description="部门编码")
    private Long deptId;
}