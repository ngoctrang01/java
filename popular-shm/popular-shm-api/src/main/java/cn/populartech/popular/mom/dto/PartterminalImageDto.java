package cn.populartech.popular.mom.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class PartterminalImageDto {

	@Schema(description="模版站点编码")
	private Integer temterminId;

	/**
	 * sop文件编码
	 */
	@Schema(description="sop文件编码")
	private Integer fileId;

	private List<Integer> imageIds;
}
