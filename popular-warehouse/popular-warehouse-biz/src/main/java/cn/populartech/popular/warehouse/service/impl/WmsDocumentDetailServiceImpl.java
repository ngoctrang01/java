package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsDocumentDetailEntity;
import cn.populartech.popular.warehouse.mapper.WmsDocumentDetailMapper;
import cn.populartech.popular.warehouse.service.WmsDocumentDetailService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 单据详情
 *
 * @author popular
 * @date 2025-02-23 18:17:59
 */
@Service
public class WmsDocumentDetailServiceImpl extends ServiceImpl<WmsDocumentDetailMapper, WmsDocumentDetailEntity> implements WmsDocumentDetailService {
	@Override
	public IPage getWmsDocumentDetailPage(Page page, WmsDocumentDetailEntity wmsDocumentDetail) {
		Map paramMap = new HashMap();
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("documentId",wmsDocumentDetail.getDocumentId());
		paramMap.put("tenantId",user.getTenantId().intValue());
		return baseMapper.getWmsDocumentDetailPage(page,paramMap);
	}
}