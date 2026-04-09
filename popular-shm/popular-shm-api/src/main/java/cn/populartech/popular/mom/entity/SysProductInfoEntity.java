package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 产品信息
 *
 * @author popular
 * @date 2024-11-22 16:40:10
 */
@Data
@TableName("sys_product_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "产品信息")
public class SysProductInfoEntity extends Model<SysProductInfoEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 产品key
	*/
    @Schema(description="产品key")
    private String productKey;

	/**
	* 产品密钥
	*/
    @Schema(description="产品密钥")
    private String productSecret;

	/**
	* 产品名称
	*/
    @Schema(description="产品名称")
    private String name;

	/**
	* 产品类别
	*/
    @Schema(description="产品类别")
    private String category;

	/**
	* 节点类型
	*/
    @Schema(description="节点类型")
    private Integer nodeType;

	/**
	* 备注
	*/
    @Schema(description="用户ID")
    private String uid;

	/**
	* 图片
	*/
    @Schema(description="图片")
    private String img;
 
	/**
	* iconId
	*/
	@Schema(description = "产品图标ID")
    private Long iconId;
 
	/**
	* transparent
	*/
    @Schema(description="是否透传")
    private Integer transparent;
 
	/**
	* isOpenLocate
	*/
    @Schema(description="是否开启设备定位")
    private Integer isOpenLocate;
 
	/**
	* locateUpdateType
	*/
    @Schema(description="定位更新方式")
    private String locateUpdateType;
 
	/**
	* keepAliveTime
	*/
    @Schema(description="keepAliveTime")
    private Long keepAliveTime;
 
	/**
	* createAt
	*/
    @Schema(description="createAt")
    private Long createAt;
 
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
}