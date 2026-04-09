package cn.populartech.popular.mom.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum WmsOrderEnum {

	YCLRKD("100001","原材料入库单");

	/**
	 * 类型
	 */
	private String type;

	/**
	 * 描述
	 */
	private String description;
}
