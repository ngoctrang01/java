package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-02-27 14:24:44
 */
@Data
@TableName("sequence")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "${tableComment}")
public class SequenceEntity extends Model<SequenceEntity> {

 
	/**
	* name
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="name")
    private String name;
 
	/**
	* currentValue
	*/
    @Schema(description="currentValue")
    private Long currentValue;
 
	/**
	* increment
	*/
    @Schema(description="incrementVal")
    private Integer incrementVal;
 
	/**
	* partId
	*/
    @Schema(description="partId")
    private Integer partId;

	/**
	* 料号id
	*/
    @Schema(description="料号id")
    private String sequencecol;

	/**
	* 规则组合Id
	*/
    @Schema(description="规则组合Id")
    private Integer ruleGroupId;

	/**
	* 规则id
	*/
    @Schema(description="规则id")
    private Long ruleId;
}