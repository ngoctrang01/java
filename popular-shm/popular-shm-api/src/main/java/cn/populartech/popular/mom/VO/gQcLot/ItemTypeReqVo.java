package cn.populartech.popular.mom.VO.gQcLot;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class ItemTypeReqVo {

    @Schema(description = "大项id")
    @NotNull(message ="大项id不能为空" )
    private Integer typeId;

    @Schema(description = "g_qc_sn表主键id,如果有返回就传")
    private Integer id;


}
