package cn.populartech.popular.warehouse.dto;

import cn.populartech.popular.warehouse.entity.WmsInputDetail;
import cn.populartech.popular.warehouse.entity.WmsOutDetail;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/5 6:11 PM
 * @Modified By
 */
@Data
@Schema(description = "入库详情分页查询请求参数")
public class WmsOutDetailPageResp extends WmsOutDetail {

	@Schema(description="型体")
	private String shapeName;
	@Schema(description="颜色")
	private String colorName;
	@Schema(description="尺码")
	private String sizeCode;
	@Schema(description="部位")
	private String artName;
	@Schema(description="型体Code")
	private String shapeCode;
	@Schema(description="颜色Code")
	private String colorCode;
	@Schema(description="部位Code")
	private String artCode;
}
