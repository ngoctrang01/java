package cn.populartech.popular.warehouse.service;

import cn.populartech.popular.warehouse.entity.WmsInspectDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.populartech.popular.warehouse.entity.WmsInspectResultEntity;

import java.util.List;
import java.util.Map;

public interface WmsInspectResultService extends IService<WmsInspectResultEntity> {

	List<Map> getInspectItem(String partNo, String inspectId);

	void saveInspectResult(List<WmsInspectResultEntity> entity);

	void updateInspectResult(List<WmsInspectResultEntity> entity);

	Integer getItemNull(String partNo, String inspectId);

	IPage getWmsStockWIP27(Page page);

	IPage getWmsStockLockStatus(Page page);
}