package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.ExcelIgnore;
import java.util.List;


/**
 * 客户料号
 *
 * @author mojianyue
 * @date 2023-09-17 21:42:55
 */
@Data
@TableName("sys_customer_part")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "客户料号")
public class SysCustomerPartEntity extends Model<SysCustomerPartEntity> {


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 客户ID（sys_customer）
	*/
    @Schema(description="客户ID（sys_customer）")
    private Integer customerId;

	/**
	* 料号ID（sys_part）
	*/
    @Schema(description="料号ID（sys_part）")
    private long partId;

	/**
	* 部门ID
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="部门ID")
    private Long deptId;

	/**
	* 创建员工ID
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建员工ID")
    private String createBy;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 更新员工ID
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="更新员工ID")
    private String updateBy;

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
	@TableField(fill = FieldFill.INSERT)
    private Integer tenantId;

	/**
	 * 等级
	 */
	@Schema(description="等级")
	@TableField(fill = FieldFill.INSERT)
	private String level;

    @ExcelIgnore
    @TableField(exist = false)

    private List<SysPart> sysPartList;
}