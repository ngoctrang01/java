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
 * @date 2024-02-23 16:01:07
 */
@Data
@TableName("sys_template_group")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysTemplateGroupEntity extends Model<SysTemplateGroupEntity> {


	/**
	* 模板组合ID
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="模板组合ID")
    private Long groupId;

	/**
	* 组合名称
	*/
    @Schema(description="组合名称")
    private String groupName;

	/**
	* 组合描述
	*/
    @Schema(description="组合描述")
    private String groupDesc;
 
	/**
	* createUserid
	*/
    @Schema(description="createUserid")
    private String createBy;
 
	/**
	* createTime
	*/
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
    @Schema(description="updateUserid")
    private String updateBy;
 
	/**
	* updateTime
	*/
    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* ENABLED
	*/
    @Schema(description="enabled")
    private String enabled;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Long tenantId;
}