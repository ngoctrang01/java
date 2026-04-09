package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsMaterialRecordEntity;
import cn.populartech.popular.warehouse.mapper.WmsMaterialRecordMapper;
import cn.populartech.popular.warehouse.service.WmsMaterialRecordService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 排产表
 *
 * @author pig
 * @date 2024-02-29 10:04:56
 */
@Service
public class WmsMaterialRecordServiceImpl extends ServiceImpl<WmsMaterialRecordMapper, WmsMaterialRecordEntity> implements WmsMaterialRecordService {
	@Override
	public IPage getMaterialList(Page page, WmsMaterialRecordEntity wmsMaterialRecord) {
		PopularUser user = SecurityUtils.getUser();
		wmsMaterialRecord.setTenantId(user.getTenantId().intValue());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		long start = (current-1)*pageSize;
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("id",wmsMaterialRecord.getId());
		paramMap.put("productId",wmsMaterialRecord.getProductId());
		paramMap.put("lotNo",wmsMaterialRecord.getLotNo());
		paramMap.put("processId",wmsMaterialRecord.getProcessId());
		paramMap.put("start",start);
		paramMap.put("end",pageSize);
		List processList = baseMapper.getMaterialList(paramMap);
		int count = baseMapper.getMaterialPageCount(paramMap);
		page.setRecords(processList);
		page.setTotal(count);
		return page;
	}
}