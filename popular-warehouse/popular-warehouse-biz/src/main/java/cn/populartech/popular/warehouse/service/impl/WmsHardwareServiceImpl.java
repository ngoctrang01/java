package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.*;
import cn.populartech.popular.warehouse.service.WmsHardwareService;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.service.WmsHardwareTmpService;
import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.math.ec.custom.sec.SecT113Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 五金仓临时表
 *
 * @author pig
 * @date 2023-10-12 09:53:31
 */
@Service
public class WmsHardwareServiceImpl extends ServiceImpl<WmsHardwareMapper, WmsHardwareEntity> implements WmsHardwareService {

	@Autowired
	WmsHardwareTmpMapper tmpMapper;

	@Autowired
	WmsStockMapper stockMapper;

	@Autowired
	WmsStockHtMapper stockHtMapper;

	@Autowired
	WmsHardwareRecordMapper recordMapper;

	/**
	 * @param jsonObject
	 * @return
	 */
	@Override
	public List<Map> saveWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception {
		List<Map> list = new ArrayList<>();
		if (null != jsonObject && null != jsonObject.get("data")){
			PopularUser user = SecurityUtils.getUser();
			JSONArray array = jsonObject.getJSONArray("data");
			Map map = new HashMap();
			for (int i = 0; i < array.size(); i++) {
				String partNo = array.getJSONObject(i).getString("partNo");
				WmsStockHtEntity entity = new WmsStockHtEntity();

				entity.setStatus(status);
				entity.setTenantId(user.getTenantId().intValue());
				entity.setUpdateUserid(user.getId().intValue());
				entity.setUpdateTime(LocalDateTime.now());

				entity.setSerialNumber(array.getJSONObject(i).getString("serialNumber"));
				String relNo = partNo + "-" + (StringUtils.isEmpty(entity.getLotNo()) ?"null":entity.getLotNo()) + "-" + entity.getSerialNumber();

				entity.setReelNo(relNo);

				entity.setStockType("W");

				List<Map> partList = stockMapper.selectPartByPartNo(partNo);
				if (null != partList && partList.size() > 0){
					entity.setPartId((Integer) partList.get(0).get("part_id"));
				} else {
					throw new Exception("找不到对应的料号，请检查！");
				}

				entity.setQty(array.getJSONObject(i).getBigDecimal("num"));
				entity.setWarehouseId(array.getJSONObject(i).getLong("warehouseId"));
				entity.setLocationId(array.getJSONObject(i).getInteger("locationId"));
				entity.setJdeNo(array.getJSONObject(i).getString("operateId"));

				WmsStockHtEntity where = new WmsStockHtEntity();
				where.setPartId((Integer) partList.get(0).get("part_id"));
				where.setSerialNumber(array.getJSONObject(i).getString("serialNumber"));
				where.setStatus(status);
				QueryWrapper<WmsStockHtEntity> wrapper = Wrappers.query(where);
				WmsStockHtEntity hardwareTmpEntity = stockHtMapper.selectOne(wrapper);
				WmsStockEntity hardwareEntity = null;
				if (status == 3 || status == 5) {
					WmsStockEntity whereHardware = new WmsStockEntity();
					whereHardware.setReelNo(relNo);
					QueryWrapper<WmsStockEntity> wrapperHardware = Wrappers.query(whereHardware);
					hardwareEntity = stockMapper.selectOne(wrapperHardware);
					if (null == hardwareEntity) {
						throw new Exception("没找到对应的五金材料！");
					}
					entity.setWarehouseId(hardwareEntity.getWarehouseId());
					entity.setLocationId(hardwareEntity.getLocationId());
				}
				if (null != hardwareTmpEntity ){
					BigDecimal total = array.getJSONObject(i).getBigDecimal("num").add(hardwareTmpEntity.getQty());
					if (status == 3 || status == 5) {
						if (hardwareEntity.getQty().compareTo(total) < 0) {
							throw new Exception("仓库五金材料库存不足！");
						}
					}

					hardwareTmpEntity.setQty(total);

					stockHtMapper.updateById(hardwareTmpEntity);
				} else {
					if (status == 3 || status == 5) {
						if (hardwareEntity.getQty().compareTo(array.getJSONObject(i).getBigDecimal("num")) < 0) {
							throw new Exception("仓库五金材料库存不足！");
						}
					}
					stockHtMapper.insert(entity);
					map.put(entity.getPartId(), entity.getId());
					list.add(map);
				}

			}
		}
		return list;
	}

	@Override
	public void delWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception {
		String partNo =jsonObject.getString("partNo");
		BigDecimal num =jsonObject.getBigDecimal("num");
		List<Map> partList = stockMapper.selectPartByPartNo(partNo);
		String partId = "";
		if (null != partList && partList.size() > 0){
			partId = partList.get(0).get("part_id")+"";
		} else {
			throw new Exception("找不到对应的料号，请检查！");
		}
		WmsStockHtEntity where = new WmsStockHtEntity();
		where.setPartId(Integer.valueOf(partId));
		where.setStatus(status);
		QueryWrapper<WmsStockHtEntity> wrapper = Wrappers.query(where);
		WmsStockHtEntity hardwareTmpEntity = stockHtMapper.selectOne(wrapper);
		if (hardwareTmpEntity == null){
			throw new Exception("该料号未扫描，请检查！");
		}
		int result = hardwareTmpEntity.getQty().compareTo(num);
		if (result < 0){
			throw new Exception("输入的料号数量大于扫描数量，请检查！");
		} else if (result == 0){
			stockHtMapper.deleteById(hardwareTmpEntity.getId());
		} else if (result > 0){
			hardwareTmpEntity.setQty(hardwareTmpEntity.getQty().subtract(num));
			stockHtMapper.updateById(hardwareTmpEntity);
		}
	}

	@Override
	public List<Map> getWmsHardwareInfo(JSONObject jsonObject, Integer status) {
		PopularUser user = SecurityUtils.getUser();
		if(1 ==status){
			return stockHtMapper.getWarehousingHtList(user.getId().intValue(),jsonObject.getString("operateId"), "W", status);
		}else{
			return stockHtMapper.getHtList(user.getId().intValue(),jsonObject.getString("operateId"), "W", status);
		}

	}

	@Override
	public void submitWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		int type = 0;
//		if (status == 6){
//			status = 4;
//			type = 2;
//		}
		String notes = jsonObject.getString("notes");
		if (null != jsonObject && null != jsonObject.get("data")){
			List list = jsonObject.getObject("data", List.class);
			Integer[] array = (Integer[]) list.toArray(new Integer[list.size()]);

			WmsStockHtEntity where = new WmsStockHtEntity();
			QueryWrapper wrapper = Wrappers.query(where);
			wrapper.in("ID", list);

			List<WmsStockHtEntity> tmpList = stockHtMapper.selectList(wrapper);
			List<Integer> newList = new ArrayList<>();

			if (null != tmpList && tmpList.size() > 0){
				for (WmsStockHtEntity tmp : tmpList) {
					WmsStockEntity entity = new WmsStockEntity();
					entity.setReelNo(tmp.getReelNo()); //todo
					QueryWrapper<WmsStockEntity> queryWrapper = Wrappers.query(entity);
					WmsStockEntity entity1 = stockMapper.selectOne(queryWrapper);
					if (status == 4 || status == 8 || status == 2|| status == 6){
						WmsHardwareRecordEntity recordEntity = new WmsHardwareRecordEntity();
						recordEntity.setWarehouseId(tmp.getWarehouseId()+"");
						recordEntity.setLocationId(tmp.getLocationId()+"");
						recordEntity.setPartId(tmp.getPartId()+"");
						recordEntity.setInputNum(tmp.getQty());
						recordEntity.setStatus(status);
						if (status == 4){
							type = 4;
						} else if (status == 8){
							type = 1;
						} else if (status == 2){
							type = 3;
						}else if (status == 6){
							type = 2;
						}
						recordEntity.setType(type);
						recordEntity.setOperateId(tmp.getJdeNo());
						recordEntity.setCreateBy(user.getId().intValue()+"");
						recordEntity.setUpdateBy(user.getId().intValue()+"");
						recordEntity.setCreateTime(LocalDateTime.now());
						recordEntity.setUpdateTime(LocalDateTime.now());
						recordEntity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
						recordEntity.setNotes(notes);
						recordMapper.insert(recordEntity);
					}
					if (null == entity1){
						newList.add(tmp.getId());
					} else {

						if (status == 2 || status == 8) {
							entity1.setQty(entity1.getQty().add(tmp.getQty()));
							entity1.setStatus(1);
						} else if ( status == 3 || status == 4 ||status==6){
							if (tmp.getQty().compareTo(entity1.getQty()) > 0) {
								throw new Exception("出库数量大于库存数量！");
							} else if (tmp.getQty().compareTo(entity1.getQty()) == 0) {
								entity1.setQty(entity1.getQty().subtract(tmp.getQty()));
								entity1.setStatus(2);
							} else {
								entity1.setQty(entity1.getQty().subtract(tmp.getQty()));
							}
						}
						stockMapper.updateById(entity1);
					}
				}
			}

			//WmsStockHtEntity newupdatewhere = new WmsStockHtEntity();
			//newupdatewhere.setStatus(status);
			//WmsStockHtEntity updatewhere = new WmsStockHtEntity();
			//QueryWrapper udatewrapper = Wrappers.query(updatewhere);
			//udatewrapper.in("ID", list);
			//stockHtMapper.delete(udatewrapper);

			if (null != newList && newList.size() > 0) {
				Integer[] newArray = newList.toArray(new Integer[newList.size()]);
				stockMapper.insertWmsStockTable(newArray);
			}
			stockMapper.delWmsStockTmpByphysicsTable(array);

		}
	}

	@Override
	public List<Map> getWmsHardwareHisList(JSONObject jsonObject, Integer status) {
		return tmpMapper.getHardwareList(null, null, status);
	}

	@Override
	public void submitOutWmsHardwareInfo(JSONObject jsonObject, Integer status) throws Exception {
		if (null != jsonObject && null != jsonObject.get("data")){
			//JSONArray array = jsonObject.getJSONArray("data");
			List list = jsonObject.getObject("data", List.class);
			if(null ==list || list.size()<=0){
				throw new Exception("扫码数据未空，请先扫码！");
			}
			Integer[] ids = (Integer[]) list.toArray(new Integer[list.size()]);
			baseMapper.insertWmsHardwareTable(ids);

			WmsHardwareEntity hardwareEntity = new WmsHardwareEntity();
			hardwareEntity.setStatus(2);
			WmsHardwareEntity hardwareWhere = new WmsHardwareEntity();
			QueryWrapper hardwarewrapper = Wrappers.query(hardwareWhere);
			hardwarewrapper.in("ID", list);
			baseMapper.update(hardwareEntity, hardwarewrapper);


			WmsHardwareTmpEntity entity = new WmsHardwareTmpEntity();
			entity.setStatus(status);
			WmsHardwareTmpEntity where = new WmsHardwareTmpEntity();
			QueryWrapper wrapper = Wrappers.query(where);
			wrapper.in("ID", list);
			tmpMapper.update(entity, wrapper);
		}
	}

	@Override
	public List<Map> getOperateList(JSONObject jsonObject) {
		return baseMapper.getOperateList();
	}

}