package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 设备品类
 *
 * @author popular
 * @date 2024-12-04 16:39:05
 */
@Data
@TableName("sys_category_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "设备品类")
public class SysCategoryInfoEntity extends Model<SysCategoryInfoEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 名称
	*/
    @Schema(description="名称")
    private String name;

	/**
	* 编码
	*/
    @Schema(description="编码")
    private String code;
 
	/**
	* createTime
	*/
    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* createUserid
	*/
    @Schema(description="createUserid")
    private Integer createUserid;
 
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