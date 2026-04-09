package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.DeviceGroupDto;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysDeviceGroupEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface SysDeviceGroupService extends IService<SysDeviceGroupEntity> {
	public R addToGroup( DeviceGroupDto groupDto);

	public R removeDevices( DeviceGroupDto groupDto);

	public R clearGroup( DeviceGroupDto groupDto);




}