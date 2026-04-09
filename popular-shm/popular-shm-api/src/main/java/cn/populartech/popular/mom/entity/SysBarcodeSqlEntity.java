package cn.populartech.popular.mom.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

/**
 * 条码数据源
 *
 * @author pig
 * @date 2024-02-23 10:17:07
 */
@Data
@TableName("sys_barcode_sql")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "条码数据源")
public class SysBarcodeSqlEntity extends Model<SysBarcodeSqlEntity> {


	/**
	* 主键
	*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description="主键")
    private Integer id;

	/**
	* 数据源名称
	*/
    @Schema(description="数据源名称")
    private String dataSourceName;

	/**
	* 描述
	*/
    @Schema(description="描述")
    private String description;

	/**
	* sql脚本
	*/
    @Schema(description="sql脚本")
    private String sqlScript;

	/**
	 * 条码类型
	 */
	@Schema(description="条码类型")
	private int barcodeType;

	/**
	* 备注信息
	*/
    @Schema(description="备注信息")
    private String remarks;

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
	* 修改人
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="修改人")
    private String updateBy;

	/**
	* 更新时间
	*/
	@TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

	/**
	* 删除标志
	*/
    @Schema(description="删除标志")
    private String delFlag;

	/**
	* 所属租户
	*/
    @Schema(description="所属租户")
    private Long tenantId;
}