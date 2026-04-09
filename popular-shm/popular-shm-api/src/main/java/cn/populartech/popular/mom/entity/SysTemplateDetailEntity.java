package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2023-12-11 17:26:59
 */
@Data
@TableName("sys_template_detail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysTemplateDetailEntity extends Model<SysTemplateDetailEntity> {


	/**
	* 主键
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="主键")
    private Integer id;

	/**
	* 模板id
	*/
    @Schema(description="模板id")
    private Long templateId;

	/**
	* 前端json字符串
	*/
    @Schema(description="前端json字符串")
    private String jsonString;

	/**
	* 创建人
	*/
    @Schema(description="创建人")
    private Integer createUserid;

	/**
	* 修改人
	*/
    @Schema(description="修改人")
    private Integer updateUesrid;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;

	@Schema(description="SqlID")
	private Integer sqlId;
}