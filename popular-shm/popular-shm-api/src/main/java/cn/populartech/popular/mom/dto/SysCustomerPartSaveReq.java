package cn.populartech.popular.mom.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/9/17 10:55 PM
 * @Modified By
 */
@Data
public class SysCustomerPartSaveReq {
	/**
	 * id
	 */
	@Schema(description="id")
	private Integer id;

	/**
	 * 客户ID（sys_customer）
	 */
	@Schema(description="客户ID（sys_customer）")
	@NotNull(message = "客户ID不能为空")
	private Integer customerId;

	/**
	 * 料号ID（sys_part）
	 */
//	@NotNull(message = "料号ID不能为空")
	@Schema(description="料号ID（sys_part）")
	private Long partId;

	@Schema(description="料号")
	private String partNo;

	@Schema(description="等级")
	private String level;

}
