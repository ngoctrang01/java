package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 班别历史表
 *
 * @author popular
 * @date 2025-12-25 17:50:48
 */
@Data
@TableName("sys_class_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "班别历史表")
public class SysClassHtEntity extends Model<SysClassHtEntity> {


	/**
	* 班别编码
	*/

    @Schema(description="班别编码")
    private String classCode;

	/**
	* 班别名称
	*/

    @Schema(description="班别名称")
    private String className;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;

	/**
	* 班别编号
	*/

    @Schema(description="班别编号")
    private Long classId;

	/**
	* 是否默认
	*/

    @Schema(description="是否默认")
    private String defaultFlag;

	/**
	* 创建人
	*/

    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间
	*/

    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改人
	*/

    @Schema(description="修改人")
    private String updateBy;

	/**
	* 修改时间
	*/

    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户编号
	*/
    @Schema(description="租户编号")
    private Long tenantId;
}