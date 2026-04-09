package cn.populartech.popular.mom.dto;

import com.baomidou.mybatisplus.annotation.TableId;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SysFeederDto {
	private static final long serialVersionUID = 1L;

	/**
	 * 飞达ID
	 */
	@TableId
	@Schema(description="飞达ID")
	private Integer feederId;

	/**
	 * 飞达编号
	 */
	@Schema(description="飞达编号")
	private String feederNo;

	/**
	 * 描述
	 */
	@Schema(description="描述")
	private String feederDesc;

	/**
	 * 组
	 */
	@Schema(description="组")
	private String feederGroup;

	/**
	 * 飞达类型ID（关联sys_feeder_type）
	 */
	@Schema(description="飞达类型ID（关联sys_feeder_type）")
	private Integer feederTypeId;

	/**
	 * 使用次数
	 */
	@Schema(description="使用次数")
	private Integer usedCount;

	/**
	 * 是否有效（Y/N）
	 */
	@Schema(description="是否有效（Y/N）")
	private String enabled;

	/**
	 * 最近一次保养时间
	 */
	private String lastMaintainTime;

	/**
	 * 面别（单面、双面）
	 */
	@Schema(description="面别（单面、双面）")
	private String side;

	/**
	 * 状态（领用，归还，保养，维修，报废）
	 */
	@Schema(description="状态（领用，归还，保养，维修，报废）")
	private String feederStatus;

	/**
	 * 创建员工ID
	 */
	@Schema(description="创建员工ID")
	private Integer createUserid;

	/**
	 * 创建时间
	 */
	@Schema(description="创建时间")
	private LocalDateTime createTime;

	/**
	 * 更新员工ID
	 */
	@Schema(description="更新员工ID")
	private Integer updateUserid;

	/**
	 * 更新时间
	 */
	@Schema(description="更新时间")
	private LocalDateTime updateTime;

	/**
	 * 租户ID
	 */
	@Schema(description="租户ID",hidden=true)
	private Integer tenantId;

	private List feederTypeList;

}
