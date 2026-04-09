package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class QualityInspectRespVo {

    @Schema(description = "工单号")
    private String workOrder;

    @Schema(description = "料号")
    private String partNo;

    @Schema(description = "检验批次")
    private String qcLotno;

    @Schema(description = "批次大小")
    private Integer lotSize;

    @Schema(description = "送检数量")
    private Integer samplingSize;

    @Schema(description = "已抽数量")
    private Integer quantityDrawn;

    @Schema(description = "大项列表包含名称")
    private List<ItemTypeNameRespVo> itemTypeList;

}
