package cn.populartech.popular.mom.dto;


import com.baomidou.mybatisplus.annotation.TableId;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GMaterialSolderDto {
	private static final long serialVersionUID = 1L;

	/**
	 * 料卷号
	 */
	@TableId
	@Schema(description="料卷号")
	private String reelNo;


	private Integer partId;


	private Integer pdlineId;


	private String dateCode;


	private Integer returnCount;


	private Integer mixMin;


	private String currentStatus;


	private LocalDateTime currentDataetime;


	private Integer currentUserid;


	private String lastStatus;


	private LocalDateTime lastTime;


	private Integer lastUserid;


	private LocalDateTime createTime;


	private Integer createUserid;


	private String memo;


	private LocalDateTime takeoutTime;


	private Integer takeoutUserid;


	private String opened;


	private LocalDateTime openTime;


	private Integer openUserid;

	/**
	 * 租户ID
	 */
	@Schema(description="租户ID")
	private Integer tenantId;

}
