package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 设备分组
 *
 * @author popular
 * @date 2024-11-28 14:57:11
 */
@Data
@TableName("sys_device_group")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "设备分组")
public class SysDeviceGroupEntity extends Model<SysDeviceGroupEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 设备组名称
	*/
    @Schema(description="设备组名称")
    private String name;

	/**
	* 分组说明
	*/
    @Schema(description="分组说明")
    private String remark;

	/**
	* 所属用户
	*/
    @Schema(description="所属用户")
    private Integer uid;
 
	/**
	* createUserid
	*/
    @Schema(description="createUserid")
    private Integer createUserid;

    private Integer deviceQty;
 
	/**
	* createTime
	*/
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/
    @Schema(description="updateUserid")
    private Integer updateUserid;
 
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
}