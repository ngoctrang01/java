package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 维修记录
 *
 * @author popular
 * @date 2025-09-03 16:39:52
 */
@Data
@TableName("sys_repair_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "维修记录")
public class SysRepairInfoEntity extends Model<SysRepairInfoEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* serialNumber
	*/

    @Schema(description="serialNumber")
    private String serialNumber;
 
	/**
	* desctription
	*/

    @Schema(description="desctription")
    private String desctription;
 
	/**
	* repairUser
	*/


	@Schema(description="createUser")
	private Long createUser;

	/**
	 * repairTime
	 */

	@Schema(description="repairTime")
	private LocalDateTime createTime;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private Long updateUser;
 
	/**
	* udpateTime
	*/

    @Schema(description="udpateTime")
    private LocalDateTime udpateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;

	@Schema(description="repairUser")
	private Long repairUser;
	@Schema(description="repairTime")
	private LocalDateTime repairTime;
	private LocalDateTime returnTime; //退回日期
	private String trackingNumber; //物流单号
	private String customerName;//客户名称
	private String fsn;//
	private String sn;//
	private String returnResson;//客退原因
	private String qualityResult;//品质复判
	private String amount;//维修/金额
	private LocalDateTime sendTime;//回寄时间
	private String sendOrder; //回寄物流单号
	private String remark;//备注




}