package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 工单记录表
 *
 * @author popular
 * @date 2025-12-22 16:17:34
 */
@Data
@TableName("order_work_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "工单记录表")
public class OrderWorkInfoEntity extends Model<OrderWorkInfoEntity> {


	/**
	* 机台编号
	*/

    @Schema(description="机台编号")
    private Long machineId;

	/**
	* 班别编号
	*/

    @Schema(description="班别编号")
    private Long shiftId;

	/**
	* 型体编号
	*/

//    @Schema(description="型体编号")
//    private Long shapeId;

	/**
	* 颜色编号
	*/

//    @Schema(description="颜色编号")
//    private Long colorId;

	/**
	* 备注
	*/

    @Schema(description="备注")
    private String remarks;

	/**
	* 状态
	*/

    @Schema(description="状态")
    private String workStatus;

	/**
	* 生效日期
	*/

    @Schema(description="生效日期")
    private String effectiveDate;

	/**
	* 部门编号
	*/

    @Schema(description="部门编号")
    private Long deptId;
 
	/**
	* workOrder
	*/

    @Schema(description="workOrder")
    private String workOrder;
 
	/**
	* workId
	*/
	@TableId(type = IdType.AUTO)
    @Schema(description="workId")
    private Long workId;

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

	private Long classId;

}