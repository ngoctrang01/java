package cn.populartech.popular.warehouse.service;


import cn.populartech.popular.warehouse.entity.WmsTransferOrderdetailEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


public interface WmsTransferOrderdetailService extends IService<WmsTransferOrderdetailEntity> {
	IPage getWmsTransferOrderdetailPage(Page page, WmsTransferOrderdetailEntity wmsDocumentInfo);
}