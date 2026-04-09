package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 取号详情表
 *
 * @author popular
 * @date 2025-12-30 17:00:11
 */
@Data
@TableName("order_rc_status")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "取号详情表")
public class OrderRcStatusEntity extends Model<OrderRcStatusEntity> {


	/**
	* 派工单号
	*/
    @Schema(description="派工单号")
    private String workOrder;

	/**
	* 料号ID
	*/

    @Schema(description="料号ID")
    private Long partId;

	/**
	* 途程ID
	*/

    @Schema(description="途程ID")
    private Long routeId;

	/**
	* 线别ID
	*/

    @Schema(description="线别ID")
    private Long pdlineId;

	/**
	* 区段ID
	*/

    @Schema(description="区段ID")
    private Long stageId;

	/**
	* 制程ID
	*/

    @Schema(description="制程ID")
    private Long processId;

	/**
	* 站点ID
	*/
    @Schema(description="站点ID")
    private Long termianlId;

	/**
	* 状态（0：生成|领料；1：进站/入库；2：出站/出库；3：HOLD；4：在库/工序中其他状态；5：拆分；6：合并；8:已包装；-1：作废）
	*/

    @Schema(description="状态（0：生成|领料；1：进站/入库；2：出站/出库；3：HOLD；4：在库/工序中其他状态；5：拆分；6：合并；8:已包装；-1：作废）")
    private String status;

	/**
	* 配方ID
	*/

    private Long bomId;

	/**
	* 底模号
	*/

    private String shNo;

	/**
	* 颜色ID
	*/

    private Long colorId;

	/**
	* 部位ID
	*/

    private Long artId;

	/**
	* 尺码ID
	*/

    private Long sizeId;

	/**
	* 成功数量
	*/

    private Integer okQty;

	/**
	* NG数量
	*/

    private Integer ngQty;

	/**
	* 单位
	*/

    private String unit;

	/**
	* 型体ID
	*/

    private Long shapeId;

	/**
	* 部门Id
	*/

    private Long deptIt;

	/**
	* 序列号
	*/

    private String serialNumber;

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
	* 租户ID
	*/

    @Schema(description="租户ID")
    private Long tenantId;

	private String codeType;

	private Integer packageQty;

	private Long shiftId;

	private Long machineId;

	private String effectiveDate;
}