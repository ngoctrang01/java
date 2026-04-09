package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsEntity;
import cn.populartech.popular.warehouse.mapper.WmsReturnGoodsMapper;
import cn.populartech.popular.warehouse.service.WmsReturnGoodsService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 退货表
 *
 * @author pig
 * @date 2023-10-04 20:18:09
 */
@Service
public class WmsReturnGoodsServiceImpl extends ServiceImpl<WmsReturnGoodsMapper, WmsReturnGoodsEntity> implements WmsReturnGoodsService {
	@Override
	public IPage getAllReturnGoods(Page page, WmsReturnGoodsEntity entity) {
		PopularUser user = SecurityUtils.getUser();
		Map paramMap = new HashMap<>();
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("returnNo",entity.getReturnNo());
		paramMap.put("relationId",entity.getRelationId());
		paramMap.put("status",entity.getStatus());
		paramMap.put("enabled",entity.getStatus());
		long current = page.getCurrent();
		long pageSize = page.getSize();
		if(0==pageSize){
			pageSize=10;
		}
		long start = (current-1)*pageSize;
		paramMap.put("start",start);
		paramMap.put("end",start+pageSize);
		List<Map> modeList = baseMapper.getAllReturnGoods(paramMap);
		int count = baseMapper.getReturnGoodsCount(paramMap);
		//Page returnPage = new Page();
		page.setRecords(modeList);
		page.setTotal(count);
		return page;
	}
}