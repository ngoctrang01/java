package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * mac导入规则
 *
 * @author popular
 * @date 2025-10-14 15:15:20
 */
@Data
@TableName("sys_mac_rule")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "mac导入规则")
public class SysMacRuleEntity extends Model<SysMacRuleEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;
 
	/**
	* custmoerId
	*/

    @Schema(description="custmoerId")
    private Integer customerId;
 
	/**
	* type
	*/

    @Schema(description="type")
    private String type;
 
	/**
	* LENGTH1
	*/

    @Schema(description="LENGTH1")
    private Integer length1;
 
	/**
	* FROM1
	*/

    @Schema(description="FROM1")
    private Integer from1;
 
	/**
	* TO1
	*/

    @Schema(description="TO1")
    private Integer to1;
 
	/**
	* FIX1
	*/

    @Schema(description="FIX1")
    private String fix1;
 
	/**
	* FROM2
	*/

    @Schema(description="FROM2")
    private int from2;
 
	/**
	* TO2
	*/

    @Schema(description="TO2")
    private int to2;
 
	/**
	* FIX2
	*/

    @Schema(description="FIX2")
    private String fix2;
 
	/**
	* createUserid
	*/

    @Schema(description="createUserid")
    private long createUserid;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateUserid
	*/

    @Schema(description="updateUserid")
    private long updateUserid;
 
	/**
	* updateTime
	*/

    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* ENABLED
	*/

    @Schema(description="ENABLED")
    private String enabled;
 


	/**
	* tenantId
	*/
    @Schema(description="tenantId")
    private long tenantId;
}