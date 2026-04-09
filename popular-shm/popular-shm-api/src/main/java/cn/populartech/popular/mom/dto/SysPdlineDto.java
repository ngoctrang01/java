package cn.populartech.popular.mom.dto;


import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysPdlineDto {
	/**
	 * 线别ID
	 */
	@TableId
	@Schema(description="线别ID")
	private Integer pdlineId;

	/**
	 * 线别名称
	 */
	@Schema(description="线别名称")
	private String pdlineName;

	/**
	 * 描述
	 */
	@Schema(description="描述")
	private String pdlineDesc;

	/**
	 * 是否有效（Y/N）
	 */
	@Schema(description="是否有效（Y/N）")
	private String enabled;

	/**
	 * 创建时间
	 */
	@Schema(description="创建时间")
	private LocalDateTime createTime;

	/**
	 * 创建员工ID
	 */
	@Schema(description="创建员工ID")
	private Integer createBy;

	/**
	 * 更新时间
	 */
	@Schema(description="更新时间")
	private LocalDateTime updateTime;

	/**
	 * 更新员工ID
	 */
	@Schema(description="更新员工ID")
	private Integer updateUserid;

	/**
	 * 租户ID
	 */
	@Schema(description="租户ID",hidden=true)
	private Integer tenantId;

	private Integer factoryId;

	private String factoryName;
}
