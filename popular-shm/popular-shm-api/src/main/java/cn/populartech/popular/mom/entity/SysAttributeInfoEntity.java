package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 属性维护
 *
 * @author popular
 * @date 2025-05-26 10:28:16
 */
@Data
@TableName("sys_attribute_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "属性维护")
public class SysAttributeInfoEntity extends Model<SysAttributeInfoEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* attributeCode
	*/

    @Schema(description="attributeCode")
    private String attributeCode;
 
	/**
	* attributeName
	*/

    @Schema(description="attributeName")
    private String attributeName;
 
	/**
	* attributeType
	*/

    @Schema(description="attributeType")
    private Integer attributeType;
 
	/**
	* createUser
	*/

    @Schema(description="createUser")
    private String createBy;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private String updateBy;
 
	/**
	* createTime
	*/

	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateTime
	*/

	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;

	private String  defaultValue;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;
}