package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class TypeAndItemRespVo {

    @Schema(description = "大项列表包含名称")
    private List<ItemTypeResultVo>  itemTypeList;

    @Schema(description="不良代码集合")
    private List<DefectRespVo> defectVos;


}
