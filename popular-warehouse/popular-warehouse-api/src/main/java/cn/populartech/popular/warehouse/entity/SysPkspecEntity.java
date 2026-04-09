package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 包装
 *
 * @author popular
 * @date 2024-10-18 10:43:33
 */
@Data
@TableName("sys_pkspec")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "包装")
public class SysPkspecEntity extends Model<SysPkspecEntity> {


	/**
	* 棧板可裝的箱數
	*/
    @Schema(description="棧板可裝的箱數")
    private Integer palletQty;

	/**
	* 包裝規則名稱
	*/
    @Schema(description="包裝規則名稱")
    private String pkspecName;

	/**
	* 箱可裝的彩盒數量
	*/
    @Schema(description="箱可裝的彩盒數量")
    private Integer cartonQty;

	/**
	* SYS_User.ID
	*/
    @Schema(description="SYS_User.ID")
    private Integer updateUserid;

	/**
	* 資料異動時間
	*/
    @Schema(description="資料異動時間")
    private LocalDateTime updateTime;

	/**
	* 資料是否有效
	*/
    @Schema(description="資料是否有效")
    private String enabled;

	/**
	* 彩盒可裝的機台數量
	*/
    @Schema(description="彩盒可裝的機台數量")
    private Integer boxQty;
 
	/**
	* pkspecId
	*/
    @Schema(description="pkspecId")
    private Integer pkspecId;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;
 
	/**
	* pksId
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="pksId")
    private Integer pksId;
}