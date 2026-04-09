package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsDocumentDetailEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;



public interface WmsDocumentDetailService extends IService<WmsDocumentDetailEntity> {
	IPage getWmsDocumentDetailPage(Page page, WmsDocumentDetailEntity wmsDocumentDetail);
}