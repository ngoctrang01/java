package cn.populartech.popular.mom.dto;

import lombok.Data;

@Data
public class QueryListDto {
	private Object value;
	private String tenantId;
	private long factoryId;
}
