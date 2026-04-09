package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 单据管理
 *
 * @author popular
 * @date 2025-02-23 17:46:59
 */
@Data
@TableName("wms_document_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "单据管理")
public class WmsDocumentInfoEntity extends Model<WmsDocumentInfoEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 单据号
	*/

    @Schema(description="单据号")
    private String documentNo;

	/**
	* 单据类型
	*/

    @Schema(description="单据类型")
    private String documentType;

	/**
	* 年
	*/

    @Schema(description="年")
    private String year;

	/**
	* 月
	*/

    @Schema(description="月")
    private String month;

	/**
	* 摘要
	*/

    @Schema(description="摘要")
    private String description;

	/**
	* 供应商
	*/

    @Schema(description="供应商")
    private Integer vendorId;

    private Integer customerId;

	/**
	* 采购部门
	*/

    @Schema(description="采购部门")
    private String purchCode;

	/**
	* 业务员
	*/

    @Schema(description="业务员")
    private String salespersonName;

	/**
	* 制单员
	*/

    @Schema(description="制单员")
    private String creator;

	/**
	* 交货地点
	*/

    @Schema(description="交货地点")
    private String deliveryPlace;

	/**
	* 交货日期
	*/

    @Schema(description="交货日期")
    private String deliveryDate;

	/**
	* 关闭标志
	*/

    @Schema(description="关闭标志")
    private String closeFlag;
 
	/**
	* createUser
	*/

    @Schema(description="createUser")
    private Integer createUser;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private Integer updateUser;
 
	/**
	* createTime
	*/


    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateTime
	*/


    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Integer tenantId;

    private String logisticsMethod;

    private String logisticsNumber;

    private String  stockType;

    private String deliveryNumber;

    private String documentData;
}