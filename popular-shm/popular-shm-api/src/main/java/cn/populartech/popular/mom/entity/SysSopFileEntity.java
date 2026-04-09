package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-11 15:50:32
 */
@Data
@TableName("sys_sop_file")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SysSopFileEntity extends Model<SysSopFileEntity> {


	/**
	* ID
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="ID")
    private Integer id;

	/**
	* 文件名称
	*/
    @Schema(description="文件名称")
    private String fileName;

	/**
	* 文件路径
	*/
    @Schema(description="文件路径")
    private String url;

	/**
	* 是否可用（可用/停用）
	*/
    @Schema(description="是否可用（可用/停用）")
    private String enabled;
 
	/**
	* createBy
	*/
    @Schema(description="createBy")
    private Integer createBy;
 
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
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;

	/**
	* 备注
	*/
    @Schema(description="备注")
    private String remarks;

	/**
	* 部门编码
	*/
    @Schema(description="部门编码")
    private Long deptId;
}