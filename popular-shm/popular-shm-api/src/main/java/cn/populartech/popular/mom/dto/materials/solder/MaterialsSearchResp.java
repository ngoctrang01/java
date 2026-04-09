package cn.populartech.popular.mom.dto.materials.solder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "辅料管理-搜索")
public class MaterialsSearchResp {

    /**
     * 料号 模糊匹配
     */
    @Schema(description = "料号")
    private List<String> partNo;
}
