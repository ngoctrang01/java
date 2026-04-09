package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.SysCustomerPartEntity;
import cn.populartech.popular.mom.entity.SysPart;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/9/17 11:40 PM
 * @Modified By
 */
@Data
public class SysCustomerPartPageReq extends SysCustomerPartEntity {
	/**
	 * 料号
	 */
	@Schema(description="料号")
	private String partNo;

}
