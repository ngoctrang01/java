package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 区段制程关联表
 *
 * @author popular
 * @date 2026-01-09 11:23:21
 */
@Data
@TableName("stage_process_info")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "区段制程关联表")
public class StageProcessInfoEntity extends Model<StageProcessInfoEntity> {

 
	/**
	* stageId
	*/

    @Schema(description="stageId")
    private Long stageId;
 
	/**
	* processId
	*/

    @Schema(description="processId")
    private Long processId;
 
	/**
	* deptId
	*/

    @Schema(description="deptId")
    private Long deptId;
 
	/**
	* id
	*/
	@TableId(type = IdType.AUTO)
    @Schema(description="id")
    private Long id;
 
	/**
	* createBy
	*/

    @Schema(description="createBy")
    private String createBy;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;
 
	/**
	* updateBy
	*/

    @Schema(description="updateBy")
    private String updateBy;
 
	/**
	* updateTime
	*/

    @Schema(description="updateTime")
    private LocalDateTime updateTime;
 
	/**
	* tenantId
	*/

    @Schema(description="tenantId")
    private Long tenantId;

	private String machineId;
}