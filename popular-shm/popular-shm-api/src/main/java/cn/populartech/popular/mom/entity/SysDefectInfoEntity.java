package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 不良代码
 *
 * @author popular
 * @date 2025-06-12 18:00:34
 */
@Data
@TableName("sys_defect_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "不良代码")
public class SysDefectInfoEntity extends Model<SysDefectInfoEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="id")
    private Integer id;
 
	/**
	* defectCode
	*/

    @Schema(description="不良代码")
    private String defectCode;
 
	/**
	* defectName
	*/

    @Schema(description="defectName")
    private String defectName;

	@Schema(description = "不良等级 0-重缺 1-主缺 2-次缺")
	private Integer defectLevel;

	/**
	* desctription
	*/

    @Schema(description="不良描述")
    private String desctription;

	@Schema(description = "不良描述(2)")
	private String description2;

	@Schema(description = "不良类型代码")
	private String defectTypeCode;

	@Schema(description = "不良类型描述")
	private String defectTypeDescription;

	@Schema(description = "阶层")
	private Integer classes;

	@Schema(description = "上层不良代码")
	private String upperDefectCode;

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

    private String imageUrl;
}