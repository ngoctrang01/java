package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsDto;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsDetailsEntity;

public interface WmsReturnGoodsDetailsService extends IService<WmsReturnGoodsDetailsEntity> {

	IPage getAllReturnGoodsDetails(Page page, WmsReturnGoodsDetailsDto entity);

}