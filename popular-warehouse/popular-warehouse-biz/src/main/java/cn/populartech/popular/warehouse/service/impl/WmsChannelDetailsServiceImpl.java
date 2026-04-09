package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.warehouse.entity.WmsChannelDetailsEntity;
import cn.populartech.popular.warehouse.mapper.WmsChannelDetailsMapper;
import cn.populartech.popular.warehouse.service.WmsChannelDetailsService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 渠道商品数量
 *
 * @author popular
 * @date 2025-02-22 16:45:35
 */
@Service
public class WmsChannelDetailsServiceImpl extends ServiceImpl<WmsChannelDetailsMapper, WmsChannelDetailsEntity> implements WmsChannelDetailsService {
	@Override
	public IPage getWmsChannelDetailsPage(Page page, WmsChannelDetailsEntity wmsChannelDetails) {
		Map paramMap = new HashMap();
		paramMap.put("channelId",wmsChannelDetails.getChannelId());

		paramMap.put("partId",wmsChannelDetails.getPartId());

	//	long start = (page.getCurrent()-1)*page.getSize();
//		paramMap.put("start",start);
//		paramMap.put("pageSize",page.getSize());
		return baseMapper.getWmsChannelDetailsPage(page,paramMap);
	}
}