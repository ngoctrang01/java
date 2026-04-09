package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsChannelDetailsEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springdoc.api.annotations.ParameterObject;


public interface WmsChannelDetailsService extends IService<WmsChannelDetailsEntity> {

	IPage getWmsChannelDetailsPage(Page page, WmsChannelDetailsEntity wmsChannelDetails);

}