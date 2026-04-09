package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsInspectResultEntity;
import cn.populartech.popular.warehouse.mapper.WmsInspectResultMapper;
import cn.populartech.popular.warehouse.service.WmsInspectResultService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 检验结果表
 *
 * @author pig
 * @date 2023-10-01 00:18:29
 */
@Service
public class WmsInspectResultServiceImpl extends ServiceImpl<WmsInspectResultMapper, WmsInspectResultEntity> implements WmsInspectResultService {
	@Override
	public List<Map> getInspectItem(String partNo, String inspectId) {
		PopularUser user = SecurityUtils.getUser();
		Map map = new HashMap();
		map.put("partNo", partNo);
		map.put("tenantId", user.getTenantId().intValue());
		map.put("inspectId", inspectId);
		return baseMapper.getInspectItem(map);
	}

	@Override
	public void saveInspectResult(List<WmsInspectResultEntity> entity) {
		for (WmsInspectResultEntity e : entity) {
			baseMapper.insert(e);
		}
	}

	@Override
	public void updateInspectResult(List<WmsInspectResultEntity> entity) {
		for (WmsInspectResultEntity e : entity) {
			if (null != e.getResultId() && e.getResultId() > 0) {
				baseMapper.updateById(e);
			} else {
				baseMapper.insert(e);
			}
		}
	}

	@Override
	public Integer getItemNull(String partNo, String inspectId) {
		PopularUser user = SecurityUtils.getUser();
		Map map = new HashMap();
		map.put("partNo", partNo);
		map.put("tenantId", user.getTenantId().intValue());
		map.put("inspectId", inspectId);
		return baseMapper.getItemNull(map);
	}

	@Override
	public IPage getWmsStockWIP27(Page page) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List<Map> modeList = baseMapper.getWmsStockWIP27(paramMap);
		int count = baseMapper.getWmsStockWIP27Count(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}

	@Override
	public IPage getWmsStockLockStatus(Page page) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List<Map> modeList = baseMapper.getWmsStockLockStatus(paramMap);
		int count = baseMapper.getWmsStockLockStatusCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}

}