package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 班次历史表
 *
 * @author popular
 * @date 2025-12-25 17:51:47
 */
@Data
@TableName("sys_shift_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "班次历史表")
public class SysShiftHtEntity extends Model<SysShiftHtEntity> {


	/**
	* 班次名称
	*/

	private Long classId;

    @Schema(description="班次名称")
    private String shiftName;

	/**
	* 班次编码
	*/

    @Schema(description="班次编码")
    private String shiftCode;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Integer deptId;

	/**
	* 班次编号
	*/

    @Schema(description="班次编号")
    private Integer shiftId;

	/**
	* 开始时间
	*/

    @Schema(description="开始时间")
    private Object beginTime;

	/**
	* 结束时间
	*/

    @Schema(description="结束时间")
    private Object endTime;

	/**
	* 创建人
	*/

    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间

    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 修改人
	*/

    @Schema(description="修改人")
    private LocalDateTime updateBy;

	/**
	* 修改时间
	*/

    @Schema(description="修改时间")
    private LocalDateTime updateTime;

	/**
	* 租户编号
	*/

    @Schema(description="租户编号")
    private Integer tenantId;
}