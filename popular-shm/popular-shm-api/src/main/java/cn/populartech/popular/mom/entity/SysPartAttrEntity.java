package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 料号属性表
 *
 * @author popular
 * @date 2025-05-26 14:59:45
 */
@Data
@TableName("sys_part_attr")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "料号属性表")
public class SysPartAttrEntity extends Model<SysPartAttrEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* partId
	*/

    @Schema(description="partId")
    private Long partId;
 
	/**
	* attrId
	*/

    @Schema(description="attrId")
    private Integer attrId;
 
	/**
	* attrValue
	*/

    @Schema(description="attrValue")
    private String attrValue;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;
}