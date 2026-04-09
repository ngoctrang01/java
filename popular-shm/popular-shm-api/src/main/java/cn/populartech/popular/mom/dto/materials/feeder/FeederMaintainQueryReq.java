package cn.populartech.popular.mom.dto.materials.feeder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "飞达保养查询")
public class FeederMaintainQueryReq {

    /**
     * 飞达编号
     */
    @Schema(description = "飞达编号")
    private String feederNo;

    @Schema(description = "飞达编号集合")
    private List<String> feederNos;

    @Schema(description = "飞达类型ID")
    private String feederTypeId;

    @Schema(description = "是否超过使用次数：Y-是；N-否")
    private String choiceExceedMaxCount;

}
