package cn.populartech.popular.mom.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysStencilDto {
	@Schema(description="stencilId")
	private Integer stencilId;

	/**
	 * stencilCode
	 */
	@Schema(description="stencilCode")
	private String stencilCode;

	/**
	 * stencilDesc
	 */
	@Schema(description="stencilDesc")
	private String stencilDesc;

	/**
	 * usedCount
	 */
	@Schema(description="usedCount")
	private Integer usedCount;

	/**
	 * enabled
	 */
	@Schema(description="enabled")
	private String enabled;

	/**
	 * createUserid
	 */
	@Schema(description="createUserid")
	private Integer createUserid;

	/**
	 * createTime
	 */
	@Schema(description="createTime")
	private LocalDateTime createTime;

	/**
	 * updateUserid
	 */
	@Schema(description="updateUserid")
	private Integer updateUserid;

	/**
	 * updateTime
	 */
	@Schema(description="updateTime")
	private LocalDateTime updateTime;

	/**
	 * status
	 */
	@Schema(description="status")
	private String status;

	/**
	 * think
	 */
	@Schema(description="think")
	private String think;

	/**
	 * vendor
	 */
	@Schema(description="vendor")
	private String vendor;

	/**
	 * makeDate
	 */
	@Schema(description="makeDate")
	private String makeDate;

	/**
	 * tension
	 */
	@Schema(description="tension")
	private String tension;

	/**
	 * sizes
	 */
	@Schema(description="sizes")
	private String sizes;

	/**
	 * stationNo
	 */
	@Schema(description="stationNo")
	private String stationNo;

	/**
	 * sideType
	 */
	@Schema(description="sideType")
	private String sideType;

	/**
	 * vension
	 */
	@Schema(description="vension")
	private String vension;

	/**
	 * warningCount
	 */
	@Schema(description="warningCount")
	private String warningCount;

	/**
	 * updateUserid1
	 */
	@Schema(description="updateUserid1")
	private Integer updateUserid1;

	/**
	 * onlineTime
	 */
	@Schema(description="onlineTime")
	private String onlineTime;

	/**
	 * viewCk
	 */
	@Schema(description="viewCk")
	private String viewCk;

	/**
	 * cCell
	 */
	@Schema(description="cCell")
	private String ccell;

	/**
	 * eCell
	 */
	@Schema(description="eCell")
	private String ecell;

	/**
	 * dCell
	 */
	@Schema(description="dCell")
	private String dcell;

	/**
	 * bCell
	 */
	@Schema(description="bCell")
	private Integer bcell;

	/**
	 * aCell
	 */
	@Schema(description="aCell")
	private String acell;

	/**
	 * cellMin
	 */
	@Schema(description="cellMin")
	private String cellMin;

	/**
	 * cellMan
	 */
	@Schema(description="cellMan")
	private String cellMan;

	/**
	 * cellMax
	 */
	@Schema(description="cellMax")
	private String cellMax;

	/**
	 * jobCode
	 */
	@Schema(description="jobCode")
	private String jobCode;

	/**
	 * location
	 */
	@Schema(description="location")
	private String location;

	/**
	 * machine
	 */
	@Schema(description="machine")
	private String machine;

	/**
	 * iCell
	 */
	@Schema(description="iCell")
	private String icell;

	/**
	 * hCell
	 */
	@Schema(description="hCell")
	private String hcell;

	/**
	 * gCell
	 */
	@Schema(description="gCell")
	private String gcell;

	/**
	 * fCell
	 */
	@Schema(description="fCell")
	private String fcell;

	/**
	 * openStyle
	 */
	@Schema(description="openStyle")
	private String openStyle;

	/**
	 * tenantId
	 */
	@Schema(description="tenantId")
	private Integer tenantId;
}
