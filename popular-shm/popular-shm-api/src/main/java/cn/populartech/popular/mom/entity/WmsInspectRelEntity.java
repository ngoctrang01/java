package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 校验关联表
 *
 * @author pig
 * @date 2023-10-17 22:56:34
 */
@Data
@TableName("wms_inspect_rel")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "校验关联表")
public class WmsInspectRelEntity extends Model<WmsInspectRelEntity> {


	/**
	* id
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="id")
    private Integer id;

	/**
	* 仓库id
	*/
    @Schema(description="仓库id")
    private Integer inspectId;

	/**
	* 储位id
	*/
    @Schema(description="储位id")
    private Integer stockId;
}