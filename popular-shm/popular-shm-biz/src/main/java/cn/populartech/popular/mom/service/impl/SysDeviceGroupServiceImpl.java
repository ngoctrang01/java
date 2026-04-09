package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.data.datascope.DataScope;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DeviceGroupDto;
import cn.populartech.popular.mom.entity.DeviceGroupRelEntity;
import cn.populartech.popular.mom.mapper.DeviceGroupRelMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysDeviceGroupEntity;
import cn.populartech.popular.mom.mapper.SysDeviceGroupMapper;
import cn.populartech.popular.mom.service.SysDeviceGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备分组
 *
 * @author popular
 * @date 2024-11-28 14:57:11
 */
@Service
public class SysDeviceGroupServiceImpl extends ServiceImpl<SysDeviceGroupMapper, SysDeviceGroupEntity> implements SysDeviceGroupService {
	@Autowired
	private DeviceGroupRelMapper groupRelMapper;


	@Override
	public R addToGroup(DeviceGroupDto groupDto) {
		List<Integer> devices = groupDto.getDevices();
		PopularUser user = SecurityUtils.getUser();
		for(int deviceId : devices){
			DeviceGroupRelEntity relEntity = new DeviceGroupRelEntity();
			relEntity.setDeviceId(deviceId);
			relEntity.setGroupId(groupDto.getGroupId());
			relEntity.setTenantId(user.getTenantId().intValue());
			groupRelMapper.insert(relEntity);
		}
		//获取设备组下设备数量
		DeviceGroupRelEntity groupRelEntity = new DeviceGroupRelEntity();
		groupRelEntity.setTenantId(user.getTenantId().intValue());
		groupRelEntity.setGroupId(groupDto.getGroupId());
		int count = groupRelMapper.selectCountByGroupId(groupRelEntity);

		SysDeviceGroupEntity entity =new SysDeviceGroupEntity();
		entity.setId(groupDto.getGroupId());
		entity.setDeviceQty(count);
	//	QueryWrapper<SysDeviceGroupEntity> updateWrapper = Wrappers.query(entity);
		baseMapper.updateQty(entity);
		return R.ok();
	}

	@Override
	public R removeDevices(DeviceGroupDto groupDto) {
		List<Integer> devices = groupDto.getDevices();
		PopularUser user = SecurityUtils.getUser();
		for(int deviceId : devices){
			Map<String, Object> columnMap =new HashMap<>();
			columnMap.put("group_id",groupDto.getGroupId());
			columnMap.put("device_id",deviceId);
			groupRelMapper.deleteByMap(columnMap);
		}
		//获取设备组下设备数量
		DeviceGroupRelEntity groupRelEntity = new DeviceGroupRelEntity();
		groupRelEntity.setTenantId(user.getTenantId().intValue());
		groupRelEntity.setGroupId(groupDto.getGroupId());
		QueryWrapper<DeviceGroupRelEntity> queryWrapper = Wrappers.query(groupRelEntity);
		DataScope dataScope = new DataScope();
		dataScope.setUsername(SecurityUtils.getUser().getUsername());
		Long count = groupRelMapper.selectCountByScope(queryWrapper,dataScope);

		SysDeviceGroupEntity entity =new SysDeviceGroupEntity();
		entity.setId(groupDto.getGroupId());
		entity.setDeviceQty(count.intValue());
		QueryWrapper<SysDeviceGroupEntity> updateWrapper = Wrappers.query(entity);
		update(updateWrapper);
		return R.ok();
	}

	@Override
	public R clearGroup(DeviceGroupDto groupDto) {
		Map<String, Object> columnMap =new HashMap<>();
		columnMap.put("group_id",groupDto.getGroupId());
		groupRelMapper.deleteByMap(columnMap);
		return R.ok();
	}




}