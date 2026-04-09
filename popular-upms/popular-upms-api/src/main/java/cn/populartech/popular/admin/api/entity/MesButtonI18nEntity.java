package cn.populartech.popular.admin.api.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 按钮报错国际化
 *
 * @author popular
 * @date 2025-12-09 17:43:41
 */
@Data
@TableName("mes_button_i18n")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "按钮报错国际化")
public class MesButtonI18nEntity extends Model<MesButtonI18nEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Long id;
 
	/**
	* name
	*/

    @Schema(description="name")
    private String name;
 
	/**
	* zhCn
	*/

    @Schema(description="zhCn")
    private String zhCn;
 
	/**
	* en
	*/

    @Schema(description="en")
    private String en;
 
	/**
	* vi
	*/

    @Schema(description="vi")
    private String vi;
 
	/**
	* zhHant
	*/

    @Schema(description="zhHant")
    private String zhHant;
 
	/**
	* type
	*/

    @Schema(description="type")
    private String type;
 
	/**
	* createBy
	*/

	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createBy")
    private String createBy;
 
	/**
	* createTime
	*/

	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateBy
	*/

	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateBy")
    private String updateBy;
 
	/**
	* updateTime
	*/

	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* delFlag
	*/

    @Schema(description="delFlag")
    private String delFlag;

	private String platform;
}