package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.warehouse.VO.WmsDocumentInfoVo;
import cn.populartech.popular.warehouse.entity.WmsDocumentInfoEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.validation.BindingResult;

import java.util.List;


public interface WmsDocumentInfoService extends IService<WmsDocumentInfoEntity> {
	IPage getWmsDocumentInfoPage(Page page, WmsDocumentInfoEntity wmsDocumentInfo);

	R importDocument(List<WmsDocumentInfoVo> excelVOList, BindingResult bindingResult,String documentType) throws Exception;
}