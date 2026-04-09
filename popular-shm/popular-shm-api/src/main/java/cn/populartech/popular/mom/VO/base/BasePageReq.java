package cn.populartech.popular.mom.VO.base;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BasePageReq {

    @Schema(description = "当前页")
    private Integer currentPage;

    @Schema(description = "页大小")
    private Integer pageSize;
}
