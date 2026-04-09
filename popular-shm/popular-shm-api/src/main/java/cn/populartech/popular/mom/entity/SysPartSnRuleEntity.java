package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 条码特征码规则配置
 *
 * @author popular
 * @date 2025-06-14 16:34:58
 */
@Data
@TableName("sys_part_sn_rule")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "条码特征码规则配置")
public class SysPartSnRuleEntity extends Model<SysPartSnRuleEntity> {

 
	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* SYS_PART.PART_ID
	*/

    @Schema(description="SYS_PART.PART_ID")
    private Integer partId;

	/**
	* 序號長度
	*/

    @Schema(description="序號長度")
    private Integer length1;

	/**
	* 固定碼起始位
	*/

    @Schema(description="固定碼起始位")
    private Integer from1;

	/**
	* 固定碼結束位
	*/

    @Schema(description="固定碼結束位")
    private Integer to1;

	/**
	* 固定碼內容
	*/

    @Schema(description="固定碼內容")
    private String fix1;

	/**
	* 第二組固定碼起始位
	*/

    @Schema(description="第二組固定碼起始位")
    private Integer from2;

	/**
	* 第二組固定碼結束位
	*/

    @Schema(description="第二組固定碼結束位")
    private Integer to2;

	/**
	* 第二組固定碼內容
	*/

    @Schema(description="第二組固定碼內容")
    private String fix2;
 
	/**
	* createUserid
	*/

    @Schema(description="createUserid")
    private Long createUserid;
 
	/**
	* createTime
	*/

    @Schema(description="createTime")
    private LocalDateTime createTime;

	/**
	* SYS_EMP.EMP_ID
	*/

    @Schema(description="SYS_EMP.EMP_ID")
    private Long updateUserid;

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
	* RECID
	*/
    @Schema(description="RECID")
    private Integer recid;

	/**
	* 租户ID
	*/
    @Schema(description="租户ID")
    private Integer tenantId;

    private Integer parentPartId;
}