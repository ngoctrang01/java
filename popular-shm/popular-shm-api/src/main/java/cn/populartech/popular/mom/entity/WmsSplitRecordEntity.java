package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 拆分合并表
 *
 * @author pig
 * @date 2023-10-27 17:02:00
 */
@Data
@TableName("wms_split_record")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "拆分合并表")
public class WmsSplitRecordEntity extends Model<WmsSplitRecordEntity> {


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 旧料卷号
	*/
    @Schema(description="旧料卷号")
    private String oldReelNo;

	/**
	* 旧料卷号
	*/
    @Schema(description="旧料卷号")
    private String newReelNo;

	/**
	* 操作类型(1:拆分,2:合并)
	*/
    @Schema(description="操作类型(1:拆分,2:合并)")
    private Integer oprType;

	/**
	* 旧数量
	*/
    @Schema(description="旧数量")
    private BigDecimal oldNum;

	/**
	* 新数量
	*/
    @Schema(description="新数量")
    private BigDecimal newNum;

	/**
	* 创建人
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建人")
    private String createBy;

	/**
	* 创建时间
	*/
	@TableField(fill = FieldFill.INSERT)
    @Schema(description="创建时间")
    private LocalDateTime createTime;

	/**
	* 所属租户ID
	*/
    @Schema(description="所属租户ID")
    private Long tenantId;

	@Schema(description="料号id")
	private Integer partId;
}