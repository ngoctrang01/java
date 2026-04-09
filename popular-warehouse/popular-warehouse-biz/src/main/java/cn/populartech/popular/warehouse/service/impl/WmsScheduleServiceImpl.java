package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.admin.api.dto.UserInfo;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsScheduleEntity;
import cn.populartech.popular.warehouse.mapper.WmsScheduleMapper;
import cn.populartech.popular.warehouse.service.WmsScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 排产表
 *
 * @author pig
 * @date 2023-09-26 14:56:42
 */
@Service
public class WmsScheduleServiceImpl extends ServiceImpl<WmsScheduleMapper, WmsScheduleEntity> implements WmsScheduleService {

	@Autowired
	WmsScheduleMapper scheduleMapper;

	@Override
	public boolean saveProductSchedule(WmsScheduleEntity entity) {

		PopularUser user = SecurityUtils.getUser();
		//把更新人插入
		entity.setUpdateBy(user.getId().intValue()+"");
		//保存历史表
		scheduleMapper.insertScheduleHis(entity);
		//更新排产记录
		scheduleMapper.updateScheduleProduce(entity);
		//更新停产记录
		scheduleMapper.updateScheduleStopProduce(entity);

		return true;
	}

	@Override
	public IPage getAllWmsSchedule(Page page, WmsScheduleEntity entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("machineId",entity.getMachineId());
		paramMap.put("modelCode",entity.getModelCode());
		paramMap.put("isProduce",entity.getIsProduce());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List<Map> modeList = baseMapper.getAllWmsSchedule(paramMap);
		int count = baseMapper.getWmsScheduleCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}
}