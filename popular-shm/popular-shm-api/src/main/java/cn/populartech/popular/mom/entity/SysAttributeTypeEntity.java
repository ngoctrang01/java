package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 属性类型
 *
 * @author popular
 * @date 2025-05-26 14:38:05
 */
@Data
@TableName("sys_attribute_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "属性类型")
public class SysAttributeTypeEntity extends Model<SysAttributeTypeEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="id")
    private Long typeId;
 
	/**
	* typeName
	*/

    @Schema(description="typeName")
    private String typeName;


	private String typeCode;


	private String typeDesc;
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
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;

	private Long deptId;
}