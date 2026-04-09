package cn.populartech.popular.mom.dto.materials.solder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "辅料管理-搜索")
public class MaterialsSearchReq {

    /**
     * 料号 模糊匹配
     */
    @Schema(description = "料号（模糊搜索）")
    private String partNo;

    /**
     * 类型 solder-锡膏；hj-红胶
     */
    @Schema(description = "辅料类型：Solder-锡膏；HJ-红胶")
    private String partType;

    /**
     * 辅料条码/编号
     */
    @Schema(description = "辅料条码/编号(模糊搜索)")
    private String reelNo;

    @Schema(description = "F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用")
    private String partStatus;

    @Schema(description = "料号ID")
    private String partId;

    @Schema(description = "F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用")
    private String currentStatus;

    @Schema(description = "F:入冰库，W：回温，M：搅拌，O：开封，R：回冰，U：上料，T：用完，S：报废，P：领用")
    private List<String> statusLimit;
}
