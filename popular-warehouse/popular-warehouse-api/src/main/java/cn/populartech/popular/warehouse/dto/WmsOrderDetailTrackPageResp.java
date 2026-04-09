package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.WmsOrderTrackEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/7 9:19 PM
 * @Modified By
 */
@Data
@Schema(description = "单据子表内嵌查询扫描记录分页查询结果")
public class WmsOrderDetailTrackPageResp extends WmsOrderTrackEntity {

	@Schema(description="料号")
	private String partNo;

	@Schema(description="仓库编号,如果是调拨单则为源仓库编号")
	private String sourceWhNo;

	@Schema(description="仓库名称,如果是调拨单则为源仓库名")
	private String sourceWhName;

	@Schema(description="目标仓库编号")
	private String targetWhNo;

	@Schema(description="目标仓库名称")
	private String targetWhName;

	@Schema(description="源储位编号*&")
	private String sourceLocNo;

	@Schema(description="源储位名称*&")
	private String sourceLocName;

	@Schema(description="目标储位编号*&")
	private String targetLocNo;

	@Schema(description="目标储位名称*&")
	private String targetLocName;

	@Schema(description="供应商编码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;
}
