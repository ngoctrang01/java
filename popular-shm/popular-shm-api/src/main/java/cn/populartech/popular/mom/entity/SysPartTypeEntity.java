package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 料号类型表
 *
 * @author pig
 * @date 2023-12-05 15:19:56
 */
@Data
@TableName("sys_part_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "料号类型表")
public class SysPartTypeEntity extends Model<SysPartTypeEntity> {


	/**
	* 类型ID
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="类型ID")
    private Long partTypeId;

	/**
	* 类型名称
	*/
    @Schema(description="类型名称")
    private String name;

	/**
	* 类型编码
	*/
    @Schema(description="类型编码")
    private String code;

	/**
	* 父类型
	*/
    @Schema(description="父类型")
    private Long parentId;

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
	* 更新时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Long tenantId;

	private Long deptId;
}