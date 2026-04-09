package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 渠道商品数量
 *
 * @author popular
 * @date 2025-02-22 16:45:35
 */
@Data
@TableName("wms_channel_details")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "渠道商品数量")
public class WmsChannelDetailsEntity extends Model<WmsChannelDetailsEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* channelId
	*/

    @Schema(description="channelId")
    private Integer channelId;
 
	/**
	* partId
	*/

    @Schema(description="partId")
    private Integer partId;

	/**
	* 数量
	*/

    @Schema(description="数量")
    private Integer amount;
 
	/**
	* createUser
	*/

    @Schema(description="createUser")
    private Integer createUser;
 
	/**
	* updateUser
	*/

    @Schema(description="updateUser")
    private LocalDateTime updateUser;
 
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
	* 删除标志
	*/


    @Schema(description="删除标志")
    private Integer delFlag;
}