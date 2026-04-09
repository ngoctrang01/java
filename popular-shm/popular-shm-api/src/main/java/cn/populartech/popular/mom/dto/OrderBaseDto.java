package cn.populartech.popular.mom.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderBaseDto {
    @Schema(description="型体编号")
    private Long shapeId;

    @Schema(description="型体编号")
    private Long sizeId;

    private Long colorId;
}
