package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * eva订单详情表
 *
 * @author popular
 * @date 2026-01-26 11:17:31
 */
@Data
@TableName("order_detail_eva")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "eva订单详情表")
public class OrderDetailEvaEntity extends Model<OrderDetailEvaEntity> {

 
	/**
	* shmNo
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="shmNo")
    private String shmNo;
 
	/**
	* sizeId
	*/

    @Schema(description="sizeId")
    private Long sizeId;
 
	/**
	* qty
	*/

    @Schema(description="qty")
    private Double qty;
 
	/**
	* partId
	*/

    @Schema(description="partId")
    private Long partId;
 
	/**
	* remarks
	*/

    @Schema(description="remarks")
    private String remarks;
 
	/**
	* deptId
	*/

    @Schema(description="deptId")
    private Long deptId;
 
	/**
	* detailId
	*/

    @Schema(description="detailId")
    private Long detailId;
 
	/**
	* evaOrderId
	*/

    @Schema(description="evaOrderId")
    private Long evaOrderId;
 
	/**
	* inStockQty
	*/

    @Schema(description="inStockQty")
    private Double inStockQty;
 
	/**
	* workQty
	*/

    @Schema(description="workQty")
    private Double workQty;
 
	/**
	* unitId
	*/

    @Schema(description="unitId")
    private Long unitId;
 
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
 
	/**
	* updateBy
	*/

    @Schema(description="updateBy")
    private String updateBy;
 
	/**
	* updateTime
	*/

    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;
}