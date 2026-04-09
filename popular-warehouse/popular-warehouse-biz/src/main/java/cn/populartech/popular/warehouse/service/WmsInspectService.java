package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsInspectDto;
import cn.populartech.popular.warehouse.entity.WmsInspectEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WmsInspectService extends IService<WmsInspectEntity> {

	int getUncheckedCount(int tenantId);

	List<Map> getInspectItem(String partId);

	IPage getAllWmsInspect(Page page, WmsInspectDto entity);

	List<Map> getInputStockList (int tenantId, String type);
}