package cn.populartech.popular.mom.service.impl;


import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.SysPartMapper;
import cn.populartech.popular.mom.mapper.SysProcessMapper;
import cn.populartech.popular.mom.mapper.WmsSplitRecordMapper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.mapper.WmsMaterialRecordMapper;
import cn.populartech.popular.mom.service.WmsMaterialRecordService;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 排产表
 *
 * @author pig
 * @date 2023-10-27 10:35:50
 */
@Service
public class WmsMaterialRecordServiceImpl extends ServiceImpl<WmsMaterialRecordMapper, WmsMaterialRecordEntity> implements WmsMaterialRecordService {

	private static Logger logger = LoggerFactory.getLogger(WmsMaterialRecordServiceImpl.class);

	@Autowired
	private WmsSplitRecordMapper splitMapper;

	@Autowired
	private SysProcessMapper sysProcessMapper;

	@Autowired
	private SysPartMapper sysPartMapper;



	@Override
	public List<Map> getMaterialProcessList() {
		//String[] array = new String[]{"WIP"};
		return baseMapper.getProcessList(null);
	}

	@DSTransactional
	@Override
	public List<Map> getMaterialByCode(JSONObject jsonObject) throws Exception{
		//String bomCode = jsonObject.getString("bomCode");
		String machineCode = jsonObject.getString("machineCode");
		String bomType = jsonObject.getString("bomType");
		Map partId = baseMapper.getMachineIdByCode(machineCode);
		PopularUser user = SecurityUtils.getUser();

		if (null == partId || null == partId.get("modelCode") || StringUtils.isBlank((CharSequence) partId.get("modelCode"))){
			throw new Exception("当前机台未排产生产的料号，请检查！");
		}

		List<Map> bomList = baseMapper.getBomInfoList(Integer.valueOf((String) partId.get("modelCode")), bomType);

		if (null != bomList && bomList.size() > 0){
			WmsMaterialRecordEntity where  = new WmsMaterialRecordEntity();
			where.setStatus(1);
			where.setTenantId(Long.valueOf(user.getTenantId().intValue()));
			where.setMachineCode(machineCode);
			where.setBomId((Integer) bomList.get(0).get("bomId"));
			QueryWrapper<WmsMaterialRecordEntity> wrapper = Wrappers.query(where);
			List<WmsMaterialRecordEntity> recordEntityList = baseMapper.selectList(wrapper);

			for (int i = 0; i < bomList.size(); i++) {

				List<Map> bomInfo = baseMapper.getSysBomInfo((Integer) ((Map)bomList.get(i)).get("bomId"));
				((Map)bomList.get(i)).put("mainCode", partId.get("mainCode"));
				((Map)bomList.get(i)).put("infoList", bomInfo);
				List<Integer> records = new ArrayList<>();
				if (null != bomInfo && bomInfo.size() > 0) {
					for (int j = 0; j < bomInfo.size(); j++) {
						BigDecimal total = new BigDecimal(0);
						if (recordEntityList != null && recordEntityList.size() > 0){
							for (WmsMaterialRecordEntity entity: recordEntityList) {
								if ((((Map) bomInfo.get(j)).get("part_id")+"").equals(entity.getPartId())) {
									records.add(entity.getId());
									total = total.add(entity.getNum());
								}
							}
						}

							((Map)bomInfo.get(j)).put("total", total);
					}
				}
				Integer[] ids = records.toArray(new Integer[]{records.size()});
				((Map)bomList.get(i)).put("recordIds", ids);
			}
		}
		return bomList;
	}

	@DSTransactional
	@Override
	public int saveMaterialInfo(JSONObject jsonObject) throws Exception {

		PopularUser user = SecurityUtils.getUser();
		String partNo = jsonObject.getString("partNo");
		int index = jsonObject.getInteger("index");
		//int partId = 0;
		//List<Map> partList = baseMapper.selectPartByPartNo(partNo);
		//if (null != partList && partList.size() > 0){
		//	partId = (Integer) partList.get(0).get("part_id");
		//}

		String vendorNo = jsonObject.getString("vendorNo");
		//List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);

		String lotNo = jsonObject.getString("lotNo");
		String serialNumber = jsonObject.getString("serialNumber");
		BigDecimal num = jsonObject.getBigDecimal("num");

		Integer warehouseId = jsonObject.getInteger("warehouseId");
		if(null ==warehouseId||warehouseId==0){
			throw new Exception("工序仓库未配置，请配置！");
		}

		String orderNo = jsonObject.getString("orderNo");
		String machineCode = jsonObject.getString("machineCode");
		String bomType = jsonObject.getString("bomType");

		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		List<Map> excludeStatusList = baseMapper.getSysDictListByDictType("exclude_feeding_status",user.getTenantId().intValue());
		List statusList = new ArrayList();
		if(null!=excludeStatusList && excludeStatusList.size()>0){
			for(int i = 0;i<excludeStatusList.size();i++){
				statusList.add(excludeStatusList.get(i).get("item_value"));
			}
		}
		List<WmsStockEntity> list = baseMapper.selectStockByReelNo(relNo);
		if (null != list && list.size() > 0){
			if(statusList.contains(list.get(0).getLockStatus())){
				throw new Exception("物料为锁定状态或者过期状态不能进行投料操作！");
			}
			if (list.get(0).getStatus() == 2){
				throw new Exception("该物料已出库，请检查！");
			}
			if (list.get(0).getStatus() == 0){
				throw new Exception("该物料未入库，请检查！");
			}
			if (list.get(0).getWarehouseId() != warehouseId){
			//	Map map = baseMapper.getWarehouseById(warehouseId);
				throw new Exception("该物料不在此工序对应仓库，请检查！");
			}
			if (list.get(0).getQty().compareTo(num) < 0){
				throw new Exception("投料数量大于库存数量，请检查！");
			}
		} else {
			throw new Exception("库存中无此物料，请检查！");
		}

		Map partId = baseMapper.getMachineIdByCode(machineCode);
		List<Map> bomList = baseMapper.getBomInfoList(Integer.valueOf((String)partId.get("modelCode")), bomType);
		boolean isPart = false;
		for (int i = 0; i < bomList.size(); i++){
			if (((Integer)bomList.get(i).get("partId")).intValue() == (list.get(0).getPartId()).intValue()){
				isPart = true;
			}
			List<Map> bomInfo = baseMapper.getSysBomInfo((Integer) ((Map)bomList.get(i)).get("bomId"));
			for (int j = 0; j < bomInfo.size(); j++){
				if (((Integer)bomInfo.get(j).get("part_id")).intValue() == (list.get(0).getPartId()).intValue()){
					isPart = true;
				}
			}
		}

		if (!isPart){
			throw new Exception("该物料不是该机器生产，请检查！");
		}
		//List<Map> checkList = baseMapper.getFifoByProduceDate(list.get(0).getPartId(), list.get(0).getWarehouseId());
		//int total = 0;
		//for (int i = 0; i < checkList.size(); i++) {
		//	total = total + ((Long) checkList.get(i).get("num")).intValue();
		//	String pdDate = (String) checkList.get(i).get("produceDate");
		//	if (pdDate.compareTo(list.get(0).getProduceDate()) >= 0){
		//		if (total < index){
		//			throw new Exception("该材料不是最先入库的，请选择最先入库材料");
		//		}
		//	} else {
		//		throw new Exception("该材料不是最先入库的，请选择最先入库材料");
		//	}
		//}

		String bomId = jsonObject.getString("bomId");
		String pPartId = jsonObject.getString("pPartId");
		String mPartId = jsonObject.getString("mPartId");
		//String productLotNo = jsonObject.getString("productLotNo");

		Integer processId = jsonObject.getInteger("processId");

		WmsMaterialRecordEntity where = new WmsMaterialRecordEntity();
		where.setReelNo(relNo);
		where.setStatus(1);
		QueryWrapper<WmsMaterialRecordEntity> wrapper = Wrappers.query(where);
		List<WmsMaterialRecordEntity> entities = baseMapper.selectList(wrapper);
		if (null != entities && entities.size() > 0){
			throw new Exception("该料号已经扫描过，请勿重复扫描！");
		} else {
			WmsMaterialRecordEntity entity = new WmsMaterialRecordEntity();
			entity.setBomId(Integer.valueOf(bomId));
			entity.setProductId(pPartId);
			entity.setPartId(mPartId);
			//entity.setLotNo(lotNoStr);
			entity.setPartLotNo(list.get(0).getSysLotNo());
			entity.setNum(num);
			entity.setCreateBy(user.getId().intValue() + "");
			entity.setUpdateBy(user.getId().intValue() + "");
			entity.setCreateTime(LocalDateTime.now());
			entity.setUpdateTime(LocalDateTime.now());
			entity.setStatus(1);
			entity.setReelNo(relNo);
			entity.setTenantId(Long.valueOf(user.getTenantId().intValue()));
			entity.setProcessId(processId);
			entity.setOrderNo(orderNo);
			entity.setMachineCode(machineCode);
			baseMapper.insert(entity);
			return entity.getId();
		}
	}

	@Override
	public int delMaterialInfo(JSONObject jsonObject) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		String partNo = jsonObject.getString("partNo");
		//int partId = 0;
		//List<Map> partList = baseMapper.selectPartByPartNo(partNo);
		//if (null != partList && partList.size() > 0){
		//	partId = (Integer) partList.get(0).get("part_id");
		//}

		String vendorNo = jsonObject.getString("vendorNo");
		//List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);

		String lotNo = jsonObject.getString("lotNo");
		String serialNumber = jsonObject.getString("serialNumber");

		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}
		WmsMaterialRecordEntity where = new WmsMaterialRecordEntity();
		where.setReelNo(relNo);
		where.setStatus(1);
		QueryWrapper<WmsMaterialRecordEntity> wrapper = Wrappers.query(where);
		List<WmsMaterialRecordEntity> entities = baseMapper.selectList(wrapper);
		baseMapper.delete(wrapper);
		if (entities != null && entities.size() > 0) {
			return entities.get(0).getId();
		} else {
			return 0;
		}
	}

	@DSTransactional
	@Override
	public void submitMaterialInfo(JSONObject jsonObject) throws Exception {
		List<Integer> recordIds = jsonObject.getObject("recordIds", List.class);
		PopularUser user = SecurityUtils.getUser();
		String lotNo = jsonObject.getString("productLotNo");
		Integer warehouseId = jsonObject.getInteger("warehouseId");
		Map<String, JSONObject> map = new HashMap<>();

		for (Integer ids : recordIds) {
			WmsMaterialRecordEntity entity = baseMapper.selectById(ids);
			if (entity == null){
				continue;
			}
			if (map.get(entity.getPartId()) == null){
				List<Integer> list = new ArrayList<>();
				list.add(entity.getId());
				JSONObject object = new JSONObject();
				object.put("list", list);
				object.put("size", 1);
				object.put("partId", entity.getPartId());
				map.put(entity.getPartId(), object);
			} else {
				JSONObject object = map.get(entity.getPartId());
				((List)object.get("list")).add(entity.getId());
				object.put("size", object.getInteger("size") + 1);
				map.put(entity.getPartId(), object);
			}
		}
		//获取字段配置的投料排除状态
		List<Map> excludeStatusList = baseMapper.getSysDictListByDictType("exclude_feeding_status",user.getTenantId().intValue());
		List statusList = new ArrayList();
		if(null!=excludeStatusList && excludeStatusList.size()>0){
			for(int i = 0;i<excludeStatusList.size();i++){
				statusList.add(excludeStatusList.get(i).get("item_value"));
			}
		}

		//获取字段配置的投料排除仓库
		List<Map> excludeWarehouseList = baseMapper.getSysDictListByDictType("exclude_feeding_warehouse",user.getTenantId().intValue());
		List warehouseList = new ArrayList();
		if(null !=excludeWarehouseList&& excludeWarehouseList.size()>0){
			for(int i=0;i<excludeWarehouseList.size();i++){
				warehouseList.add(excludeWarehouseList.get(i).get("item_value"));
			}
		}
		List<Map> warehouser= baseMapper.getWarehouseBean(warehouseId);

		Set<Map.Entry<String, JSONObject>> set = map.entrySet();
		StringBuffer sb = new StringBuffer();
		for(Map.Entry<String, JSONObject> items : set) {
			JSONObject obj = items.getValue();
			List<Map> maxDate = baseMapper.selectMaxDate((List) obj.get("list"));
			List<Map> stockMaxDate = baseMapper.selectMaxDateByStock(obj.getInteger("partId"), obj.getInteger("size"), warehouseId,statusList);

			String failDate ="";
			Map faileMap = null;
			if(warehouseList.contains(warehouser.get(0).get("WAREHOUSE_NO"))){

			}else{
				for (int i = 0; i < maxDate.size(); i++) {
					if (!((String)maxDate.get(i).get("produce_Date")).equals(((String)stockMaxDate.get(i).get("produce_Date")))){
						//获取到失败的日期
						failDate =(String )stockMaxDate.get(i).get("produce_Date");
						faileMap =maxDate.get(i);
						break;
					}
				}
				//循环 获取提交日期为失败的日期
				if(!StringUtils.isEmpty(failDate)){
					Map subMap = new HashMap();
					for(int i =0 ;i<maxDate.size();i++){
						String subDate= (String)maxDate.get(i).get("produce_Date");
						if(failDate.equals(subDate)){
							//subList.add(maxDate.get(i));
							subMap.put(maxDate.get(i).get("REEL_NO"),maxDate.get(i));
						}
					}
					List<Map> dataList = new ArrayList();
					//循环获取数据库日期为失败日期的记录
					for(int i = 0 ;i<stockMaxDate.size();i++){
						String dbDate= (String)stockMaxDate.get(i).get("produce_Date");
						if(failDate.equals(dbDate)){
							dataList.add(stockMaxDate.get(i));
						}
					}
					//比较获取数据库内日期未提交的数据
					String jdeNo = faileMap.get("sys_lot_no").toString();
					sb.append("物料：").append(jdeNo).append("/").append(faileMap.get("serial_number")).append("有更早的替代料：");
					for(int i = 0;i<dataList.size();i++){
						String reelNo =(String) dataList.get(i).get("REEL_NO");
						if(subMap.containsKey(reelNo)){
							continue;
						}else{
							//不包括 为未提交数据
							String jdeNo1 = dataList.get(i).get("sys_lot_no").toString();
							sb.append(jdeNo1).append("/").append(dataList.get(i).get("serial_number"))
									.append("储位：").append(dataList.get(i).get("LOCATION_NO")).append("&&");
						}
					}
				}
			}
		}

		if (sb.length() > 0){
			throw new Exception(sb.toString());
		}

		for (Integer ids : recordIds) {
			WmsMaterialRecordEntity entity = baseMapper.selectById(ids);
			if (entity == null){
				continue;
			}
			entity.setStatus(2);
			entity.setLotNo(lotNo);
			entity.setUpdateBy(user.getId().intValue()+"");
			entity.setUpdateTime(LocalDateTime.now());

			List<WmsStockEntity> list = baseMapper.selectStockByReelNo(entity.getReelNo());
			Integer status = 1;
			BigDecimal qty = list.get(0).getQty();
			if (list.get(0).getQty().intValue() == entity.getNum().intValue()){
				status = 2;
			} else {
				qty = qty.subtract(entity.getNum());
			}
			baseMapper.updateById(entity);
			baseMapper.updateByRelNo(entity.getReelNo(), status, qty);
		}
	}

	@Override
	public List<Map> getMaterialRecordHis(JSONObject jsonObject) {
		PopularUser user = SecurityUtils.getUser();
		return baseMapper.getRecordHisList(user.getTenantId().intValue());
	}


	@DSTransactional
	@Override
	public List<Map> getPackageProcessList() {
		//String[] array = new String[]{"QC"};
		return baseMapper.getProcessList(null);
	}

	@DSTransactional
	@Override
	public List<Map> savePackageInfo(JSONObject object) throws Exception {
		List<Map> list = new ArrayList<>();
		if (null != object && null != object.getJSONArray("data") && object.getJSONArray("data").size() > 0){
			PopularUser user = SecurityUtils.getUser();
			JSONArray array = object.getJSONArray("data");
			for (int i = 0; i < array.size(); i++) {
				WmsStockEntity entity = new WmsStockEntity();
				entity.setSerialNumber(array.getJSONObject(i).getString("serialNumber"));

				String partNo = array.getJSONObject(i).getString("partNo");
				List<Map> partList = baseMapper.selectPartByPartNo(partNo);
				if (null != partList && partList.size() > 0){
					entity.setPartId((Integer) partList.get(0).get("part_id"));
				}

				entity.setQty(array.getJSONObject(i).getBigDecimal("qty"));
				entity.setUnit(array.getJSONObject(i).getString("unit"));
				entity.setLotNo(array.getJSONObject(i).getString("lotNo"));
				String produceDate = array.getJSONObject(i).getString("produceDate");
				produceDate =produceDate.replaceAll("/","-");
				entity.setProduceDate(produceDate);
				entity.setDatecode(array.getJSONObject(i).getString("datecode"));
				entity.setStockType(array.getJSONObject(i).getString("stockType"));
				entity.setStationNo(array.getJSONObject(i).getString("weight"));
				entity.setStatus(1);

				String vendorNo = array.getJSONObject(i).getString("vendorNo");
				List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);
				if (null != vendorList && vendorList.size() > 0){
					entity.setVendorId((Integer) vendorList.get(0).get("vendor_id"));
				}

				entity.setSendDate(array.getJSONObject(i).getString("sendDate"));
				entity.setWarehouseId(array.getJSONObject(i).getInteger("warehouseId"));
				entity.setLocationId(array.getJSONObject(i).getInteger("locationId"));
				entity.setRemark(array.getJSONObject(i).getString("remark"));
				entity.setTenantId(user.getTenantId().intValue());
				entity.setProductName(array.getJSONObject(i).getString("productName"));
				entity.setInstockTime(LocalDateTime.now());
				entity.setUpdateUserid(user.getId().intValue());
				entity.setUpdateTime(LocalDateTime.now());

				String relNo = "";

				if (StringUtils.isNotEmpty(vendorNo)) {
					relNo = partNo + "-" + vendorNo + "-" + entity.getLotNo() + "-" + entity.getSerialNumber();
				} else {
					relNo = partNo + "-" + (StringUtils.isEmpty(entity.getLotNo()) ?"null":entity.getLotNo()) + "-" + entity.getSerialNumber();
				}
				entity.setReelNo(relNo);
				List<Map> htList = baseMapper.selectStockTmp(entity.getReelNo());
				List<WmsStockEntity> stockEntities = baseMapper.selectStockByReelNo(relNo);

				if ((null != htList && htList.size() > 0) || (null != stockEntities && stockEntities.size() > 0)){
					throw new Exception("该材料已扫描过，请勿重复扫描！");
				}

				entity.setStatus(0);
				baseMapper.insertStockInfo(entity);
				Map map = new HashMap();
				map.put(entity.getSerialNumber(), entity.getId());
				list.add(map);
			}
		}
		return list;
	}

	@DSTransactional
	@Override
	public WmsStockEntity getWmsStockInfo(JSONObject jsonObject) {
		String partNo = jsonObject.getString("partNo");
		int partId = 0;
		List<Map> partList = baseMapper.selectPartByPartNo(partNo);
		if (null != partList && partList.size() > 0){
			partId = (Integer) partList.get(0).get("part_id");
		}

		String vendorNo = jsonObject.getString("vendorNo");
		//List<Map> vendorList = baseMapper.selectVendorByVendorNo(vendorNo);

		String lotNo = jsonObject.getString("lotNo");
		String serialNumber = jsonObject.getString("serialNumber");

		String relNo = "";
		if (StringUtils.isNotEmpty(vendorNo)){
			relNo = partNo + "-" + vendorNo + "-" + lotNo + "-" + serialNumber;
		} else {
			relNo = partNo + "-" + (StringUtils.isEmpty(lotNo) ?"null":lotNo) + "-" + serialNumber;
		}

		List<WmsStockEntity> list = baseMapper.selectStockByReelNo(relNo);
		if (null != list && list.size() > 0){
			if (list.get(0).getStatus() == 1) {
				return list.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	@DSTransactional
	@Override
	public JSONArray splitWmsStockInfo(JSONObject jsonObject) throws Exception {
		JSONArray array = new JSONArray();
		Integer stockId = jsonObject.getInteger("stockId");
		BigDecimal num = jsonObject.getBigDecimal("num");
		PopularUser user = SecurityUtils.getUser();

		WmsStockEntity oldEntity = baseMapper.selectStockById(stockId);
		BigDecimal oldQty = oldEntity.getQty();

		if (num.compareTo(oldEntity.getQty()) >= 0){
			throw new Exception("拆分数量大于或等于库存数据，请检查!");
		}

		if (StringUtils.isNotEmpty(oldEntity.getLockStatus())){
			throw new Exception("该物料存在其他操作中，请勿拆分!");
		}

		List<Map> list = baseMapper.selectPartByPartId(oldEntity.getPartId());
		String partDesc = "";
		if (null != list && list.size() > 0){
			partDesc = (String) list.get(0).get("part_desc");
		}

		String oldSerialNumber = oldEntity.getSerialNumber();
		String oldReelNo = oldEntity.getReelNo();

		oldEntity.setQty(num);
		oldEntity.setSerialNumber(oldSerialNumber+"-1");
		oldEntity.setReelNo(oldReelNo+"-1");
		oldEntity.setUpdateTime(LocalDateTime.now());
		oldEntity.setUpdateUserid(user.getId().intValue());
		oldEntity.setStatus(1);
		oldEntity.setProductName(partDesc);
		baseMapper.insertSplitStockInfo(oldEntity);
		WmsStockEntity oneEntity = new WmsStockEntity();
		BeanUtils.copyProperties(oldEntity, oneEntity);
		array.add(oneEntity);

		oldEntity.setQty(oldQty.subtract(num));
		oldEntity.setSerialNumber(oldSerialNumber+"-2");
		oldEntity.setReelNo(oldReelNo+"-2");
		oldEntity.setUpdateTime(LocalDateTime.now());
		oldEntity.setUpdateUserid(user.getId().intValue());
		oldEntity.setStatus(1);
		baseMapper.insertSplitStockInfo(oldEntity);
		array.add(oldEntity);

		baseMapper.updateSplitStockInfo(stockId);
		WmsSplitRecordEntity entity = new WmsSplitRecordEntity();
		entity.setOldReelNo(oldReelNo);
		entity.setNewReelNo(oldReelNo+"-1");
		entity.setOldNum(oldQty);
		entity.setNewNum(num);
		entity.setOprType(1);
		entity.setPartId(oldEntity.getPartId());
		entity.setCreateBy(user.getId().intValue()+"");
		entity.setCreateTime(LocalDateTime.now());
		splitMapper.insert(entity);
		entity.setId(null);
		entity.setNewNum(oldQty.subtract(num));
		entity.setNewReelNo(oldReelNo+"-2");
		splitMapper.insert(entity);

		return array;
	}

	@DSTransactional
	@Override
	public WmsStockEntity mergeWmsStockInfo(JSONObject jsonObject) throws Exception {
		JSONArray stockIds = jsonObject.getJSONArray("stockIds");
		BigDecimal num = jsonObject.getBigDecimal("num");

		PopularUser user = SecurityUtils.getUser();
		WmsStockEntity newEntity = baseMapper.selectStockById(stockIds.getInteger(0));
		newEntity.setId(null);
		newEntity.setQty(num);
		newEntity.setUpdateUserid(user.getId().intValue());
		newEntity.setUpdateTime(LocalDateTime.now());
		newEntity.setSerialNumber(newEntity.getSerialNumber() +"-add");
		newEntity.setReelNo(newEntity.getReelNo() +"-add");
		newEntity.setStatus(1);
		baseMapper.insertSplitStockInfo(newEntity);

		for (int i = 0; i < stockIds.size(); i++) {
			WmsStockEntity oldEntity = baseMapper.selectStockById(stockIds.getInteger(i));
			WmsSplitRecordEntity entity = new WmsSplitRecordEntity();

			if (StringUtils.isNotEmpty(oldEntity.getLockStatus())){
				throw new Exception("该物料存在其他操作中，请勿拆分!");
			}

			entity.setOldReelNo(oldEntity.getReelNo());
			entity.setNewReelNo(newEntity.getReelNo() +"-add");
			entity.setOldNum(oldEntity.getQty());
			entity.setNewNum(num);
			entity.setOprType(2);
			entity.setPartId(oldEntity.getPartId());
			entity.setCreateBy(user.getId().intValue()+"");
			entity.setCreateTime(LocalDateTime.now());
			splitMapper.insert(entity);
			baseMapper.updateSplitStockInfo(stockIds.getInteger(i));
		}

		return newEntity;
	}

	@Override
	public JSONObject getRecordList(String lotNo) {
		List<Object> links = new ArrayList<>();
		List<Object> data = new ArrayList<>();
		HashSet<String> node = new HashSet<>();
		int x = 1000;
		int y = 1000;
		recursionRecord(lotNo, links, data, x, y, node);

		JSONObject object = new JSONObject();
		object.put("links", links);
		object.put("data", data);
		return object;
	}

	@Override
	public String getLotNo(JSONObject jsonObject) throws Exception {
		PopularUser user = SecurityUtils.getUser();
		Integer processId = jsonObject.getInteger("processId");
		String machineCode= jsonObject.getString("machineCode");
		String dateStr = jsonObject.getString("dateStr");
		String mainCode = jsonObject.getString("mainCode");
		String num = jsonObject.getString("num");
		LocalDateTime time1 = LocalDateTime.now();

		if (null == num){
			throw new Exception("未选择流水号，请检查！");
		}

		if (StringUtils.isBlank(dateStr)){
			dateStr = time1.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
		}

		Map processMap = baseMapper.getProcessById(processId);
		//Map machineMap = baseMapper.getMachineByCode(machineCode);

		if (StringUtils.isBlank(mainCode)){
			throw new Exception("报工机台编码未配置，请检查！");
		}

		//Integer count = baseMapper.selectRecordCount(user.getTenantId().intValue());
		String lotNoStr = (String)processMap.get("process_code") + dateStr + mainCode + num;
		return lotNoStr;
	}

	public void recursionRecord(String lotNo, List<Object> links, List<Object> data, int x, int y, HashSet<String> node){
		if (StringUtils.isBlank(lotNo)){
			return;
		}
		WmsMaterialRecordEntity where = new WmsMaterialRecordEntity();
		where.setLotNo(lotNo);
		QueryWrapper<WmsMaterialRecordEntity> wrapper = Wrappers.query(where);
		List<WmsMaterialRecordEntity> list = baseMapper.selectList(wrapper);
		if (null != list && list.size() > 0){
			x = x - 50;
			y = y - 50;
			for (WmsMaterialRecordEntity e: list) {
				boolean isAdd = false;

				//链路
				JSONObject object = new JSONObject();
				object.put("source", e.getPartLotNo());
				object.put("target", lotNo);
				links.add(object);

				SysProcess process = sysProcessMapper.selectById(e.getProcessId());

				SysPart part = sysPartMapper.selectById(e.getPartId());

				if (!node.contains(lotNo)) {
					//数据
					JSONObject obj = new JSONObject();
					obj.put("name", lotNo);
					obj.put("x", x);
					obj.put("y", y);
					obj.put("tooltip", part.getPartDesc()+"、"+part.getPartNo()+"、制程名称："+process.getProcessName()+"  机台编码："+e.getMachineCode());
					data.add(obj);
					node.add(lotNo);
					isAdd = true;
				}

				if (!node.contains(e.getPartLotNo())) {
					//数据
					JSONObject obj = new JSONObject();
					obj.put("name", e.getPartLotNo());
					obj.put("x", isAdd ? (x-30) : x);
					obj.put("y", isAdd ? (y-30) : y);
					obj.put("tooltip", part.getPartDesc()+"、"+part.getPartNo()+"、制程名称："+process.getProcessName()+"  机台编码："+e.getMachineCode());
					data.add(obj);
					node.add(e.getPartLotNo());
				}
				recursionRecord(e.getPartLotNo(), links, data, x, y, node);
				//x = x + 30;
				y = y - 30;
			}
		}

	}
}