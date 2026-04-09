package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsEntity;
import cn.populartech.popular.warehouse.mapper.WmsReturnGoodsDetailsMapper;
import cn.populartech.popular.warehouse.service.WmsReturnGoodsDetailsService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 退货详情表
 *
 * @author pig
 * @date 2023-10-04 20:18:36
 */
@Service
public class WmsReturnGoodsDetailsServiceImpl extends ServiceImpl<WmsReturnGoodsDetailsMapper, WmsReturnGoodsDetailsEntity> implements WmsReturnGoodsDetailsService {
	@Override
	public IPage getAllReturnGoodsDetails(Page page, WmsReturnGoodsDetailsDto entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("returnId",entity.getReturnId());
		paramMap.put("partNo",entity.getPartNo());
		paramMap.put("enabled",entity.getEnabled());
		paramMap.put("warehouseName",entity.getWarehouseName());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List<Map> modeList = baseMapper.getAllReturnGoodsDetails(paramMap);
		int count = baseMapper.getReturnGoodsDetailsCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}
}