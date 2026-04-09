package cn.populartech.popular.mom.dto;

import lombok.Data;

import java.util.List;

@Data
public class DeviceGroupDto {

	private Integer groupId;

	private List<Integer> devices;
}
