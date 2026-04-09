package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderdetailEntity;
import cn.populartech.popular.warehouse.mapper.WmsTransferOrderdetailMapper;
import cn.populartech.popular.warehouse.service.WmsTransferOrderdetailService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 调拨单详情
 *
 * @author popular
 * @date 2025-03-14 16:30:37
 */
@Service
public class WmsTransferOrderdetailServiceImpl extends ServiceImpl<WmsTransferOrderdetailMapper, WmsTransferOrderdetailEntity> implements WmsTransferOrderdetailService {
	@Override
	public IPage getWmsTransferOrderdetailPage(Page page, WmsTransferOrderdetailEntity wmsDocumentInfo) {
		Map paramMap = new HashMap();
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("transferId",wmsDocumentInfo.getTransferId());
		paramMap.put("tenantId",user.getTenantId().intValue());
		return baseMapper.getWmsTransferOrderdetailPage(page,paramMap);
	}
}