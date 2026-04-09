package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class ItemTypeNameRespVo {

    @Schema(description = "大项id")
    private Integer typeId;

    @Schema(description = "大项名称")
    private String typeName;

    @Schema(description = "小项集合")
    private List<ItemNameRespVo> itemVoList;
}
