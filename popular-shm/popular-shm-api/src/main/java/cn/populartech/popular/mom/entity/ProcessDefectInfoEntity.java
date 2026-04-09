package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 制程不良信息表
 *
 * @author popular
 * @date 2025-12-18 15:41:41
 */
@Data
@TableName("process_defect_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "制程不良信息表")
public class ProcessDefectInfoEntity extends Model<ProcessDefectInfoEntity> {


	@TableId(type = IdType.AUTO)
	private Long id ;
	/**
	* 制程编号
	*/

    @Schema(description="制程编号")
    private Long processId;

	/**
	* 描述
	*/

    @Schema(description="描述")
    private String description;

	/**
	* 是否使用
	*/

    @Schema(description="是否使用")
    private String enabled;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;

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