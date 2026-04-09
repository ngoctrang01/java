package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import cn.populartech.popular.common.core.util.TenantTable;
import java.time.LocalDateTime;

/**
 * 包装设定
 *
 * @author popular
 * @date 2024-10-22 14:52:54
 */
@Data
@TableName("sys_pks_setting")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "包装设定")
public class SysPksSettingEntity extends Model<SysPksSettingEntity> {


	/**
	* 编码
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="编码")
    private Integer id;

	/**
	* 线别ID
	*/
    @Schema(description="线别ID")
    private Integer pdlineId;

	/**
	* 站点ID
	*/
    @Schema(description="站点ID")
    private Integer terminalId;

	/**
	* 彩盒
	*/
    @Schema(description="彩盒")
    private String boxModel;

	/**
	* 箱
	*/
    @Schema(description="箱")
    private String caseModel;

	/**
	* 栈板
	*/
    @Schema(description="栈板")
    private String boardModel;

	/**
	* 包装动作
	*/
    @Schema(description="包装动作")
    private String packAction;

	/**
	* 包装依据
	*/
    @Schema(description="包装依据")
    private String packBase;

	/**
	* 描述
	*/
    @Schema(description="描述")
    private String description;

	/**
	* 更新员工ID
	*/
    @Schema(description="更新员工ID")
    private Integer updateUserid;

	/**
	* 部门编码
	*/
    @Schema(description="部门编码")
    private Long deptId;

	/**
	* 创建员工ID
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建员工ID")
    private Integer createBy;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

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
    private Integer tenantId;
}