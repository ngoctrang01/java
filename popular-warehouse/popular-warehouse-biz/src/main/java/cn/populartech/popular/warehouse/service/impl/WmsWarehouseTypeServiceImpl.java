package cn.populartech.popular.warehouse.service.impl;


import cn.populartech.popular.common.core.exception.CheckedException;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.WmsWarehouseType;
import cn.populartech.popular.warehouse.entity.WmsWarehouseTypeHt;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseTypeHtMapper;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseTypeMapper;
import cn.populartech.popular.warehouse.service.WmsWarehouseTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class WmsWarehouseTypeServiceImpl extends ServiceImpl<WmsWarehouseTypeMapper, WmsWarehouseType> implements WmsWarehouseTypeService {

	@Autowired
	private WmsWarehouseTypeHtMapper wmsWarehouseTypeHtMapper;

	@Autowired
	private WmsWarehouseTypeMapper wmsWarehouseTypeMapper;

	@Override
	public boolean saveInfo(WmsWarehouseType wmsWarehouseType) {
		wmsWarehouseType.setCreateTime(LocalDateTime.now());
		return save(wmsWarehouseType);

	}

	@Override
	public boolean removeWarehouseTypeById(Integer typeId) {
		WmsWarehouseType wmsType = getById(typeId);
		if (wmsType == null) {
			throw new CheckedException("数据不存在");
		}
		WmsWarehouseTypeHt wmsTypeHt = new WmsWarehouseTypeHt();
		BeanUtils.copyProperties(wmsType,wmsTypeHt);
		wmsWarehouseTypeHtMapper.insert(wmsTypeHt);
		return removeById(typeId);

	}

	@Override
	public List<Map> getWmsType() {
		PopularUser user = SecurityUtils.getUser();
		return wmsWarehouseTypeMapper.getWmsType(user.getTenantId().intValue());
	}

	@Override
	public List<Map> getWarHouseNameByTypeId(Integer typeId) {
		PopularUser user = SecurityUtils.getUser();
		return wmsWarehouseTypeMapper.getWarHouseNameByTypeId(user.getTenantId().intValue(), typeId);
	}

	@Override
	public boolean fixTypeCodeOnly(Integer tenantId, String typeCode) {
		List list = baseMapper.fixTypeCodeOnly(tenantId, typeCode);
		if (list.size() > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean updateWmsWarehouseType(WmsWarehouseType wmsWarehouseType) {
		PopularUser user = SecurityUtils.getUser();
		wmsWarehouseType.setUpdateTime(LocalDateTime.now());
		wmsWarehouseType.setUpdateBy(user.getUsername());
		WmsWarehouseTypeHt warehouseTypeHt = new WmsWarehouseTypeHt();
		BeanUtils.copyProperties(wmsWarehouseType,warehouseTypeHt);
		wmsWarehouseTypeHtMapper.insert(warehouseTypeHt);
		updateById(wmsWarehouseType);
		return true;
	}
}
