package cn.populartech.popular.mom.VO.base;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

//下拉基础vo
@Data
public class BasePullDownVo {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "名称")
    private String name;

}
