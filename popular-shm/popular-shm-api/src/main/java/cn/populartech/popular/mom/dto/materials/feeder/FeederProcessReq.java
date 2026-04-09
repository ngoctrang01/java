package cn.populartech.popular.mom.dto.materials.feeder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@Schema(description = "飞达执行")
public class FeederProcessReq {

    @Schema(description = "飞达ID")
    private List<String> feederId;

    @Schema(description = "飞达编号")
    private List<String> feederNo;

    @Schema(description = "状态,I:在库,U:下线,C:清洗,P:领用,L:上线,R:归还,M:保养,D:维修,S:报废")
    @NotBlank(message = "状态不能为空")
    private String status;

    @Schema(description = "备注")
    private String desc;
}
