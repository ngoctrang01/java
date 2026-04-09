package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * mac地址维护
 *
 * @author jiangchao
 * @date 2025-07-28 15:26:41
 */
@Data
@TableName("sys_mac_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "mac地址维护")
public class SysMacInfoEntity extends Model<SysMacInfoEntity> {

 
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
	* CMEI
	*/

    @Schema(description="CMEI")
    private String cmei;
 
	/**
	* MAC
	*/

    @Schema(description="MAC")
    private String mac;

	@Schema(description="MAC2")
	private String mac2;
 
	/**
	* STBID
	*/

    @Schema(description="STBID")
    private String stbid;
 
	/**
	* createUser
	*/

    @Schema(description="createUser")
    private Long createUser;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private Long updateUser;
 
	/**
	* useFlag
	*/

    @Schema(description="useFlag")
    private String useFlag;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Long tenantId;

    private LocalDateTime updateTime;

    private String  descrition;

    private String zsn;

    private String fsn;

    private String pn;

    private String machinePn;

    private String partPn;
}