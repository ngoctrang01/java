package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * eva订单信息历史表
 *
 * @author popular
 * @date 2026-01-26 11:05:03
 */
@Data
@TableName("order_base_eva_ht")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "eva订单信息历史表")
public class OrderBaseEvaHtEntity extends Model<OrderBaseEvaHtEntity> {

 
	/**
	* evaOrderId
	*/

    @Schema(description="evaOrderId")
    private Long evaOrderId;
 
	/**
	* customerId
	*/

    @Schema(description="customerId")
    private Long customerId;
 
	/**
	* custArt
	*/

    @Schema(description="custArt")
    private String custArt;
 
	/**
	* poNo
	*/

    @Schema(description="poNo")
    private String poNo;
 
	/**
	* crd
	*/

    @Schema(description="crd")
    private String crd;
 
	/**
	* matCode
	*/

    @Schema(description="matCode")
    private String matCode;
 
	/**
	* colorId
	*/

    @Schema(description="colorId")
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
    private LocalDateTime createDate;
 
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

	private String operation;
}