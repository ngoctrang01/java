package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.QmsIqcLotEntity;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/8 4:31 PM
 * @Modified By
 */
@Data
public class QmsIqcLotPageResp extends QmsIqcLotEntity {

	@Schema(description="供应商编码")
	private String vendorCode;

	@Schema(description="供应商名称")
	private String vendorName;

	@Schema(description="料号")
	private String partNo;
}
