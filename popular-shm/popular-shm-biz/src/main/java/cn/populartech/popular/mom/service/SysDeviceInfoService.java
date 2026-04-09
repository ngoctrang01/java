package cn.populartech.popular.mom.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.DeviceDto;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.mom.entity.SysDeviceInfoEntity;
import org.springdoc.api.annotations.ParameterObject;

public interface SysDeviceInfoService extends IService<SysDeviceInfoEntity> {
	R getSysDeviceInfoPage(Page page,  DeviceDto sysDeviceInfo);

	R saveInfo(DeviceDto sysDeviceInfo);

}