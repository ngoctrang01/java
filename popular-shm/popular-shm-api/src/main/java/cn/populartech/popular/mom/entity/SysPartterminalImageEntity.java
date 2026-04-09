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
 * @date 2024-06-13 16:44:11
 */
@Data
@TableName("sys_partterminal_image")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysPartterminalImageEntity extends Model<SysPartterminalImageEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 模版站点编码
	*/
    @Schema(description="模版站点编码")
    private Integer temterminId;

	/**
	* sop文件编码
	*/
    @Schema(description="sop文件编码")
    private Integer fileId;

	/**
	* 图片编码
	*/
    @Schema(description="图片编码")
    private Integer imageId;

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