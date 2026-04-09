package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 调拨单
 *
 * @author popular
 * @date 2025-03-14 16:28:55
 */
@Data
@TableName("wms_transfer_order")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "调拨单")
public class WmsTransferOrderEntity extends Model<WmsTransferOrderEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* inWarehouser
	*/

    @Schema(description="inWarehouser")
    private Integer inWarehouser;
 
	/**
	* outWarehouser
	*/

    @Schema(description="outWarehouser")
    private Integer outWarehouser;
 
	/**
	* status
	*/

    @Schema(description="status")
    private String status;
 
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
	* description
	*/

    @Schema(description="description")
    private String description;
 
	/**
	* createTime
	*/

	@TableField(fill = FieldFill.INSERT)
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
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

    private String transferNo;

	private String transferDate;

	private String examineUser;
}