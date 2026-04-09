package cn.populartech.popular.warehouse.constants;

import lombok.Data;

/**
 * @Author: Mo Jianyue
 * @Description
 * @Date: 2023/4/25 3:18 PM
 * @Modified By
 */
@Data
public class SelectOption<L,V> {
	private L label;
	private V value;

	public SelectOption(L label, V value) {
		this.label = label;
		this.value = value;
	}
}
