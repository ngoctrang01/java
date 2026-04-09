package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsInspectDto;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import cn.populartech.popular.warehouse.mapper.WmsInspectMapper;
import cn.populartech.popular.warehouse.service.WmsInspectService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 检验执行表
 *
 * @author pig
 * @date 2023-09-27 20:51:25
 */
@Service
public class WmsInspectServiceImpl extends ServiceImpl<WmsInspectMapper, WmsInspectEntity> implements WmsInspectService {
	@Override
	public int getUncheckedCount(int tenantId) {
		return baseMapper.getUncheckedCount(tenantId);
	}

	@Override
	public List<Map> getInspectItem(String partId) {
		return baseMapper.getInspectItem(partId);
	}

	@Override
	public IPage getAllWmsInspect(Page page, WmsInspectDto entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("inspectCode",entity.getInspectCode());
		paramMap.put("inspectType",entity.getInspectType());
		paramMap.put("inspectProcess",entity.getInspectProcess());
		paramMap.put("produceDate",entity.getProduceDate());
		paramMap.put("jdeNo",entity.getJdeNo());
		paramMap.put("partDesc",entity.getPartDesc());
		paramMap.put("status",entity.getStatus());
		paramMap.put("isQualify",entity.getIsQualify());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List<Map> modeList = baseMapper.getAllWmsInspect(paramMap);

		if (null != modeList && modeList.size() > 0) {
			for (int i = 0; i < modeList.size(); i++) {
				if (StringUtils.isEmpty((String)modeList.get(i).get("jdeNo"))){
					modeList.get(i).put("jdeNo", modeList.get(i).get("jdeNoRe"));
				}
			}
		}

		int count = baseMapper.getAllWmsInspectCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}

	@Override
	public List<Map> getInputStockList(int tenantId, String type) {
		return baseMapper.getInputStockList(tenantId, type);
	}
}