package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 仓库类型表
 *
 * @author zhangbai
 * @date 2023-04-07
 */
@Data
@TableName("wms_warehouse_type")
@EqualsAndHashCode(callSuper = true)
@Schema(description = "仓库类型表")
public class WmsWarehouseType extends Model<WmsWarehouseType> {

	private static final long serialVersionUID = 1L;

	/**
	 * 类型ID
	 */
	@TableId(type = IdType.AUTO)
	@Schema(description="类型ID")
	private Integer typeId;

	/**
	 * 类型代码
	 */
	@Schema(description="类型代码")
	private String typeCode;

	/**
	 * 类型名称
	 */
	@Schema(description="类型名称")
	private String typeName;

	/**
	 * 类型描述
	 */
	@Schema(description="类型描述")
	private String description;

	/**
	 * 创建员工ID
	 */
	@Schema(description="创建员工ID")
	private String createBy;

	/**
	 * 创建时间
	 */
	@Schema(description="创建时间")
	private LocalDateTime createTime;

	/**
	 * 更新员工ID
	 */
	@Schema(description="更新员工ID")
	private String updateBy;

	/**
	 * 更新时间
	 */
	@Schema(description="更新时间")
	private LocalDateTime updateTime;

	/**
	 * 是否可用（可用/停用）
	 */
	@Schema(description="是否可用（可用/停用）")
	private String enabled;

	/**
	 * 租户ID
	 */
	@Schema(description="租户ID")
	private long tenantId;

	private Long deptId;
}
