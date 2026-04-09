package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class TypeAndItemSaveReqVo {

    @Schema(description = "sn码")
    @NotEmpty(message = "sn码不能为空")
    private String serialNumber;

    @Schema(description = "检验批号")
    @NotEmpty(message = "检验批号不能为空")
    private String qcLotno;

    @Schema(description = "大项列表包含名称")
    @NotEmpty(message = "大项列表不能为空")
    @Valid
    private List<ItemTypeVo> itemTypeList;

    @Schema(description="不良代码集合")
    @Valid
    private List<DefectReqVo> defectVos;

    private String  isOk;

   // private List<ItemTypeVo>

}
