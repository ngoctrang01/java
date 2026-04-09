package cn.populartech.popular.mom.dto.materials.feeder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
@Schema(description = "飞达查询")
public class FeederQueryReq {

    /**
     * 飞达编号
     */
    @Schema(description = "飞达编号（精确匹配）")
    @NotBlank(message = "飞达编号不能为空")
    private List<String> feederNo;

}
