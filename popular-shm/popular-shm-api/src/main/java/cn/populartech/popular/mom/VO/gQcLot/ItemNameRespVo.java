package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemNameRespVo {

    @Schema(description = "小项表单id sys_part_iqc_testitem")
    private Integer itemId;

    @Schema(description = "小项名称")
    private String itemName;


    private String hasValue;

	private BigDecimal upperLimit;

	@Schema(description="规格下限")
	private BigDecimal lowerLimit;

	private String standard;


}
