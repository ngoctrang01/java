package cn.populartech.popular.warehouse.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/9 11:48 AM
 * @Modified By
 */
@Data
public class WmsReelPageReq {

	@Schema(description="料号 ID（sys_part）*")
	private Integer partId;

	@Schema(description="料号")
	private String partNo;

	@Schema(description="料卷编号")
	private String reelNo;

}
