package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.DeviceGroupRelEntity;
import cn.populartech.popular.mom.mapper.DeviceGroupRelMapper;
import cn.populartech.popular.mom.service.DeviceGroupRelService;
import org.springframework.stereotype.Service;
/**
 * 设备组关联设备
 *
 * @author popular
 * @date 2024-11-29 16:05:00
 */
@Service
public class DeviceGroupRelServiceImpl extends ServiceImpl<DeviceGroupRelMapper, DeviceGroupRelEntity> implements DeviceGroupRelService {
}