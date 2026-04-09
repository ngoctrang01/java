package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * eva订单信息
 *
 * @author popular
 * @date 2026-01-26 11:03:40
 */
@Data
@TableName("order_base_eva")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "eva订单信息")
public class OrderBaseEvaEntity extends Model<OrderBaseEvaEntity> {


	/**
	* 订单编号
	*/
    @TableId(type = IdType.AUTO)
    @Schema(description="订单编号")
    private Long evaOrderId;

	/**
	* 客户编号
	*/

    @Schema(description="客户编号")
    private Long customerId;

	/**
	* 客户代码
	*/

    @Schema(description="客户代码")
    private String custArt;

	/**
	* po_no
	*/

    @Schema(description="po_no")
    private String poNo;

	/**
	* 日期
	*/

    @Schema(description="日期")
    private String crd;
 
	/**
	* matCode
	*/

    @Schema(description="matCode")
    private String matCode;

	/**
	* 颜色编码
	*/

    @Schema(description="颜色编码")
    private Long colorId;
 
	/**
	* matPantone
	*/

    @Schema(description="matPantone")
    private String matPantone;
 
	/**
	* supperName
	*/

    @Schema(description="supperName")
    private String supperName;
 
	/**
	* shmNo
	*/

    @Schema(description="shmNo")
    private String shmNo;
 
	/**
	* jhvNo
	*/

    @Schema(description="jhvNo")
    private String jhvNo;
 
	/**
	* shapeId
	*/

    @Schema(description="shapeId")
    private Long shapeId;
 
	/**
	* artId
	*/

    @Schema(description="artId")
    private Long artId;
 
	/**
	* etd
	*/

    @Schema(description="etd")
    private LocalDateTime etd;
 
	/**
	* poNo2
	*/

    @Schema(description="poNo2")
    private String poNo2;
 
	/**
	* purchaseMonetaryUnit
	*/

    @Schema(description="purchaseMonetaryUnit")
    private String purchaseMonetaryUnit;
 
	/**
	* createDate
	*/

    @Schema(description="createDate")
    private String createDate;
 
	/**
	* deptId
	*/

    @Schema(description="deptId")
    private Long deptId;
 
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

	private String orderStatus;

	private String customPo;

	private Double qty;


}