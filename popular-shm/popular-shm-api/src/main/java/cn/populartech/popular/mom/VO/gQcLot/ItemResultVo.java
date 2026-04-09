package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemResultVo {

    @Schema(description = "g_sn_testitem_detail表id")
    private Integer id;

    @Schema(description = "小项表单id sys_part_iqc_testitem")
    private Integer itemId;

	private BigDecimal upperLimit;

	@Schema(description="规格下限")
	private BigDecimal lowerLimit;

	private String standard;

    @Schema(description = "小项值")
    private String itemValue;
	@Schema(description = "值名称")
	private String itemName;

	private String hasValue;

}
