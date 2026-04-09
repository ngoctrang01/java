package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 调换单信息
 *
 * @author popular
 * @date 2025-12-26 19:55:06
 */
@Data
@TableName("order_work_defferent")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "调换单信息")
public class OrderWorkDefferentEntity extends Model<OrderWorkDefferentEntity> {

 
	/**
	* differentId
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="differentId")
    private Long differentId;
 
	/**
	* workId
	*/

    @Schema(description="workId")
    private Long workId;
 
	/**
	* workOrder
	*/

    @Schema(description="workOrder")
    private String workOrder;
 
	/**
	* type
	*/

    @Schema(description="type")
    private String type;
 
	/**
	* oldValue
	*/

    @Schema(description="oldValue")
    private String oldValue;
 
	/**
	* newValue
	*/

    @Schema(description="newValue")
    private String newValue;
 
	/**
	* shiftId
	*/

    @Schema(description="shiftId")
    private Long shiftId;
 
	/**
	* classId
	*/

    @Schema(description="classId")
    private Long classId;
 
	/**
	* remarks
	*/

    @Schema(description="remarks")
    private String remarks;
 
	/**
	* effectiveDate
	*/

    @Schema(description="effectiveDate")
    private String effectiveDate;
 
	/**
	* createBy
	*/

    @Schema(description="createBy")
    private String createBy;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;

	private String operation;

	private int outerLayerNo;

	private int insideNo;

	private Long sizeId;

	private Long oldSizeId;

	private Long machineId;
	private Long shapeId;
}