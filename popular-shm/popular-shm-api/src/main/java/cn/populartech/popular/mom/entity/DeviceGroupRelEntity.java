package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备组关联设备
 *
 * @author popular
 * @date 2024-11-29 16:05:00
 */
@Data
@TableName("device_group_rel")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "设备组关联设备")
public class DeviceGroupRelEntity extends Model<DeviceGroupRelEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 分组ID
	*/
    @Schema(description="分组ID")
    private Integer groupId;

	/**
	* 设备ID
	*/
    @Schema(description="设备ID")
    private Integer deviceId;
 
	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private Integer tenantId;
}