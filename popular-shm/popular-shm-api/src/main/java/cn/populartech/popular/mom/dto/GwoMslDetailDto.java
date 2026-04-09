package cn.populartech.popular.mom.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class GwoMslDetailDto {
	@Schema(description="料站表编号")
	private String woSequence;

	/**
	 * 站位（机台站位）
	 */
	@Schema(description="站位（机台站位）")
	private String stationNo;

	/**
	 * 物料料号ID
	 */
	@Schema(description="物料料号ID")
	private Integer itemPartId;

	/**
	 * 单位用量
	 */
	@Schema(description="单位用量")
	private Integer itemCount;

	/**
	 * 飞达（可为空）
	 */
	@Schema(description="飞达（可为空）")
	private String feeder;

	/**
	 * 位置（打料位置）
	 */
	@Schema(description="位置（打料位置）")
	private String location;

	/**
	 * seq
	 */
	@Schema(description="seq")
	private String seq;

	/**
	 * 吸嘴
	 */
	@Schema(description="吸嘴")
	private String nozzle;

	/**
	 * 飞达类型
	 */
	@Schema(description="飞达类型")
	private String feederType;

	/**
	 * 飞达描述
	 */
	@Schema(description="飞达描述")
	private String feederSpec;

	/**
	 * 左/右飞达
	 */
	@Schema(description="左/右飞达")
	private String feederLr;

	/**
	 * 台车ID（备料功能用）
	 */
	@Schema(description="台车ID（备料功能用）")
	private String tableId;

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

	private List woSequenceList;

	private String state;
}
