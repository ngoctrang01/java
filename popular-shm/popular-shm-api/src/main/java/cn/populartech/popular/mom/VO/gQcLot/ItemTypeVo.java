package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class ItemTypeVo {

    @Schema(description = "大项id")
    @NotNull(message ="大项id不能为空" )
    private Integer typeId;

    @Schema(description = "大项名称,保存接口无需上传")
    private String typeName;

    @Schema(description = "检验结果 0-PASS 1-REJECT，保存接口无需上传")
    private String qcResult;

    @Schema(description = "小项集合")
    @NotNull(message ="小项集合不能为空" )
    @Valid
    private List<ItemVo> itemVoList;

    @Schema(description = "g_qc_sn表主键id,如果有返回就传")
    private Integer id;

}
