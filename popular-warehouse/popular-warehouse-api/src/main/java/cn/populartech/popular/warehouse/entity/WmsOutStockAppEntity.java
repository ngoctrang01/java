package cn.populartech.popular.warehouse.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 成品出库表
 *
 * @author pig
 * @date 2023-10-09 17:14:44
 */
@Data
@Schema(description = "成品出库App详情表")
public class WmsOutStockAppEntity  {

    @Schema(description="入库id")
    private List<Integer> outIds;

	/**
	* 型号
	*/
    @Schema(description="型号")
    private String partNo;

	/**
	 * 总量
	 */
	@Schema(description="总量")
	private BigDecimal totail;

	/**
	 * 总量
	 */
	@Schema(description="总量")
	private String partDesc;

}