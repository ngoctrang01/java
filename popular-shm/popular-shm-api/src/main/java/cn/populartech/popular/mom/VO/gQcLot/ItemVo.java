package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class ItemVo {

    @Schema(description = "g_sn_testitem_detail表id")
    private Integer id;

    @Schema(description = "小项表单id sys_part_iqc_testitem")
    @NotNull(message = "小项表单id不能为空")
    private Integer itemId;

    @Schema(description = "小项名称")
    private String itemName;

    @Schema(description = "小项值")
    @NotNull(message = "小项值不能为空")
    private String itemValue;

    @Schema(description = "关联值,无需前端传")
    private String recId;

}
