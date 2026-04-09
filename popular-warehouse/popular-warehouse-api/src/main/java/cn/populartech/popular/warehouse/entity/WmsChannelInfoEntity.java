package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 仓位
 *
 * @author popular
 * @date 2025-02-22 16:31:31
 */
@Data
@TableName("wms_channel_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "仓位")
public class WmsChannelInfoEntity extends Model<WmsChannelInfoEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 渠道名称
	*/

    @Schema(description="渠道名称")
    private String channelName;

	/**
	* 渠道代码
	*/

    @Schema(description="渠道代码")
    private String channelCode;

	/**
	* 描述
	*/

    @Schema(description="描述")
    private String description;
 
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
	* 创建时间
	*/

	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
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
}