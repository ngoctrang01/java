package cn.populartech.popular.warehouse.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsMaterialRecordEntity;


public interface WmsMaterialRecordService extends IService<WmsMaterialRecordEntity> {
	IPage getMaterialList(Page page, WmsMaterialRecordEntity wmsMaterialRecord);
}