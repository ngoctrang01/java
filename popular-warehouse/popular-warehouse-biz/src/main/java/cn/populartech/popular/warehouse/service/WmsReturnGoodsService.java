package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsScheduleEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsReturnGoodsEntity;

public interface WmsReturnGoodsService extends IService<WmsReturnGoodsEntity> {

	IPage getAllReturnGoods(Page page, WmsReturnGoodsEntity entity);

}