package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.VO.TransferOrderVo;

import cn.populartech.popular.warehouse.entity.WmsTransferOrderEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.validation.BindingResult;

import java.util.List;


public interface WmsTransferOrderService extends IService<WmsTransferOrderEntity> {
	IPage getWmsTransferOrderPage(Page page, WmsTransferOrderEntity wmsDocumentInfo);

	R importTrans(List<TransferOrderVo> excelVOList, BindingResult bindingResult) throws Exception;
}