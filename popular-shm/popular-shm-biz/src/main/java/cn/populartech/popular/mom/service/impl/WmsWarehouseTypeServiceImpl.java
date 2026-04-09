package cn.populartech.popular.mom.service.impl;


import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.WmsWarehouseType;
import cn.populartech.popular.mom.entity.WmsWarehouseTypeHt;
import cn.populartech.popular.mom.mapper.WmsWarehouseTypeHtMapper;
import cn.populartech.popular.mom.mapper.WmsWarehouseTypeMapper;
import cn.populartech.popular.mom.service.WmsWarehouseTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WmsWarehouseTypeServiceImpl extends ServiceImpl<WmsWarehouseTypeMapper, WmsWarehouseType> implements WmsWarehouseTypeService {

	@Autowired
	private WmsWarehouseTypeHtMapper wmsWarehouseTypeHtMapper;

	@Autowired
	private WmsWarehouseTypeMapper wmsWarehouseTypeMapper;

	@Override
	public Map saveInfo(WmsWarehouseType wmsWarehouseType) {
		Map returnMap = new HashMap();
		try {
			wmsWarehouseType.setCreateTime(LocalDateTime.now());
			save(wmsWarehouseType);

			WmsWarehouseTypeHt warehouseTypeHt = new WmsWarehouseTypeHt();
			BeanUtils.copyProperties(wmsWarehouseType,warehouseTypeHt);
			wmsWarehouseTypeHtMapper.insert(warehouseTypeHt);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","保存失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","添加成功");
		return returnMap;
	}

	@Override
	public Map removeWarehouseTypeById(Integer typeId) {
		Map returnMap = new HashMap();
		try {
			PopularUser user = SecurityUtils.getUser();
			WmsWarehouseType wmsType = getById(typeId);
			WmsWarehouseTypeHt wmsTypeHt = new WmsWarehouseTypeHt();
			BeanUtils.copyProperties(wmsType,wmsTypeHt);

			wmsTypeHt.setUpdateTime(LocalDateTime.now());
			wmsTypeHt.setUpdateUserid(user.getId().intValue());
			wmsWarehouseTypeHtMapper.insert(wmsTypeHt);

			removeById(typeId);
		} catch (Exception e) {
			returnMap.put("code",false);
			returnMap.put("message","删除失败");
			return returnMap;
		}
		returnMap.put("code",true);
		returnMap.put("message","删除成功");
		return returnMap;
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
		wmsWarehouseType.setUpdateUserid(user.getId().intValue());

		WmsWarehouseTypeHt warehouseTypeHt = new WmsWarehouseTypeHt();
		BeanUtils.copyProperties(wmsWarehouseType,warehouseTypeHt);
		wmsWarehouseTypeHtMapper.insert(warehouseTypeHt);
		updateById(wmsWarehouseType);
		return true;
	}
}
