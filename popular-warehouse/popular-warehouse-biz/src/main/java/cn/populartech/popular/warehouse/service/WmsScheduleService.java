package cn.populartech.popular.warehouse.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsScheduleEntity;

public interface WmsScheduleService extends IService<WmsScheduleEntity> {

	boolean saveProductSchedule(WmsScheduleEntity entity);

	IPage getAllWmsSchedule(Page page, WmsScheduleEntity entity);

}