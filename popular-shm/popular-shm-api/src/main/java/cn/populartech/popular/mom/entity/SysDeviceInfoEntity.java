package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 设备信息
 *
 * @author popular
 * @date 2024-11-28 15:28:41
 */
@Data
@TableName("sys_device_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "设备信息")
public class SysDeviceInfoEntity extends Model<SysDeviceInfoEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 设备id
	*/
    @Schema(description="设备id")
    private String deviceId;

	/**
	* 设备名称
	*/
    @Schema(description="设备名称")
    private String deviceName;

	/**
	* 设备类型
	*/
    @Schema(description="设备类型")
    private String model;

	/**
	* 父级id
	*/
    @Schema(description="父级id")
    private String parentId;

	/**
	* 产品key
	*/
    @Schema(description="产品key")
    private String productKey;

	/**
	* 设备描述
	*/
    @Schema(description="设备描述")
    private String secret;

	/**
	* 经度
	*/
    @Schema(description="经度")
    private Integer longitude;

	/**
	* 纬度
	*/
    @Schema(description="纬度")
    private Integer latitude;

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

	/**
	* 设备离线时间
	*/
    @Schema(description="设备离线时间")
    private Long offlineTime;

	/**
	* 设备在线时间
	*/
    @Schema(description="设备在线时间")
    private Long onlineTime;

    private int online;
}