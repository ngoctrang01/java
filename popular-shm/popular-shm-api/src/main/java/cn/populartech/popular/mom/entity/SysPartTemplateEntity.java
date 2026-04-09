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
 * @date 2024-06-13 16:39:42
 */
@Data
@TableName("sys_part_template")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysPartTemplateEntity extends Model<SysPartTemplateEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 模版名称
	*/
    @Schema(description="模版名称")
    private String templateName;

	/**
	* 物料编码
	*/
    @Schema(description="物料编码")
    private Integer partId;
 
	/**
	* createBy
	*/
    @Schema(description="createBy")
    private Integer createBy;
 
	/**
	* createTime
	*/
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
	/**
	* updateTime
	*/
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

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