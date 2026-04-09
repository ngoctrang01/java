package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.DeviceDto;
import cn.populartech.popular.mom.dto.DeviceGroupDto;
import cn.populartech.popular.mom.service.SysDeviceGroupService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysDeviceInfoEntity;
import cn.populartech.popular.mom.mapper.SysDeviceInfoMapper;
import cn.populartech.popular.mom.service.SysDeviceInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.AccessType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备信息
 *
 * @author popular
 * @date 2024-11-28 15:28:41
 */
@Service
public class SysDeviceInfoServiceImpl extends ServiceImpl<SysDeviceInfoMapper, SysDeviceInfoEntity> implements SysDeviceInfoService {
	@Autowired
	private SysDeviceGroupService groupService;
	@Override
	public R getSysDeviceInfoPage(Page page, DeviceDto sysDeviceInfo) {
		Map paramMap = new HashMap<>();
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("productKey",sysDeviceInfo.getProductKey());
		paramMap.put("online",sysDeviceInfo.getOnline());
		paramMap.put("groupId",sysDeviceInfo.getGroupId());
		paramMap.put("tenantId",user.getTenantId().intValue());
		return R.ok(baseMapper.getSysDeviceInfoPage(page,paramMap));
	}

	@Override
	@Transactional
	public R saveInfo(DeviceDto sysDeviceInfo) {
		SysDeviceInfoEntity infoEntity = new SysDeviceInfoEntity();
		BeanUtils.copyProperties(sysDeviceInfo,infoEntity);
		PopularUser user = SecurityUtils.getUser();
		infoEntity.setTenantId(user.getTenantId().intValue());
		infoEntity.setCreateUserid(user.getId().intValue());
		infoEntity.setCreateTime(LocalDateTime.now());
		infoEntity.setOnline(0);
		save(infoEntity);
		DeviceGroupDto groupDto = new DeviceGroupDto();
		groupDto.setGroupId(sysDeviceInfo.getGroupId());
		List deviceList = new ArrayList<>();
		deviceList.add(infoEntity.getId());
		groupDto.setDevices(deviceList);
		groupService.addToGroup(groupDto);
		return R.ok();
	}
}