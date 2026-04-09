package cn.populartech.popular.mom.dto;

import cn.populartech.popular.mom.entity.SysDeviceInfoEntity;
import lombok.Data;

@Data
public class DeviceDto extends SysDeviceInfoEntity {
	private int groupId;
}
