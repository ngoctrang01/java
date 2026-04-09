package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 调拨单详情
 *
 * @author popular
 * @date 2025-03-14 16:30:37
 */
@Data
@TableName("wms_transfer_orderdetail")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "调拨单详情")
public class WmsTransferOrderdetailEntity extends Model<WmsTransferOrderdetailEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* transferId
	*/

    @Schema(description="transferId")
    private Integer transferId;
 
	/**
	* inChannal
	*/

    @Schema(description="inChannal")
    private Long inChannal;
 
	/**
	* outChannal
	*/

    @Schema(description="outChannal")
    private Long outChannal;
 
	/**
	* partId
	*/

    @Schema(description="partId")
    private Integer partId;
 
	/**
	* num
	*/

    @Schema(description="num")
    private Integer num;
 
	/**
	* description
	*/

    @Schema(description="description")
    private String description;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private Integer updateUser;
 
	/**
	* updateTime
	*/

	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Integer tenantId;
}