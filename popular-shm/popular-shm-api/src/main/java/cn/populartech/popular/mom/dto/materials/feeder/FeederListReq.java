package cn.populartech.popular.mom.dto.materials.feeder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
@Schema(description = "飞达查询")
public class FeederListReq {

    /**
     * 飞达编号
     */
    @Schema(description = "飞达编号（精确匹配）")
    private String feederNo;

    @Schema(description = "飞达类型")
    private String feederType;

    @Schema(description = "飞达状态：usedDays-超过使用天数,usedTimes-超过使用次数")
    private List<String> status;

}
