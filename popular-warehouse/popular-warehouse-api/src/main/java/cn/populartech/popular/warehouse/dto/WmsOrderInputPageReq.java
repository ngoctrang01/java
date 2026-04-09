package cn.populartech.popular.warehouse.dto;

import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/5/5 6:11 PM
 * @Modified By
 */
@Data
@Schema(description = "入库分页查询请求参数")
public class WmsOrderInputPageReq {


	/**
	 * 是否可用*&
	 */
	@Schema(description="是否可用*&")
	private String enabled;

	@Schema(description="状态")
	private String status;

	@Schema(description="入库单据号")
	private String inputOrderNo;
	private Integer  tenantId;
}
