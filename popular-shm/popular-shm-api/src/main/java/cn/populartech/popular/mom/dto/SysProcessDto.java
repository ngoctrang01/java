package cn.populartech.popular.mom.dto;

import com.baomidou.mybatisplus.annotation.TableId;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SysProcessDto {
	private static final long serialVersionUID = 1L;

	/**
	 * 制程ID
	 */
	private Integer processId;

	/**
	 * 制程名称
	 */
	private String processName;

	/**
	 * 代码
	 */
	private String processCode;

	/**
	 * 描述
	 */
	private String processDesc;

	/**
	 * 区段ID（关联区段表sys_stage:stage_id）
	 */
	private Integer stageId;

	/**
	 * 是否有效（Y/N）
	 */
	private String enabled;

	/**
	 * 创建时间
	 */
	private LocalDateTime createTime;

	/**
	 * 创建员工ID
	 */
	private Integer createUserid;

	/**
	 * 更新时间
	 */
	private LocalDateTime updateTime;

	/**
	 * 更新员工ID
	 */
	private Integer updateUserid;

	/**
	 * 租户ID
	 */
	private Long tenantId;

	private List stageList;
}
