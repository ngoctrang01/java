package cn.populartech.popular.warehouse.service.impl;


import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.controller.huaqi.HuaQiRemoteController;
import cn.populartech.popular.warehouse.entity.WmsChannelDetailsEntity;
import cn.populartech.popular.warehouse.entity.WmsOutStockEntity;
import cn.populartech.popular.warehouse.entity.WmsStockEntity;
import cn.populartech.popular.warehouse.entity.WmsStockHtEntity;
import cn.populartech.popular.warehouse.mapper.*;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.apache.ibatis.annotations.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class HuaQiRemoteServiceImpl {
	private static Logger logger = LoggerFactory.getLogger(HuaQiRemoteServiceImpl.class);

	@Autowired
	private HuaQiRemoteMapper remoteMapper;

	@Autowired
	private WmsOutStockMapper outStockMapper;
	@Autowired
	private WmsStockMapper stockMapper;

	@Autowired
	WmsStockHtMapper stockHtMapper;
	@Autowired
	private WmsChannelDetailsMapper channelDetailsMapper;

	@DSTransactional
	public R getPartInfoByCode(@RequestBody JSONObject jsonParam){
		String serialNumber  = jsonParam.getString("serialNumber");
		//序列号 半岛铁盒前六位   爱国者前七位为料号编码

		int tenantId = jsonParam.getInteger("tenantId");
		List<Map> partList =getPartInfoByCode(serialNumber,tenantId);
		if(null !=partList && partList.size()>0){
			return R.ok(partList.get(0));
		}else{
			return R.failed("序列号"+serialNumber+"对应的产品未在系统维护！");
		}
	}

	private List  getPartInfoByCode(String serialNumber,int tenantId){
		//序列号 半岛铁盒前六位   爱国者前七位为料号编码
		String partCode = serialNumber.substring(0,6);
		//先根据前六位查询 查出有则返回 否则再根据前七位查询 都没有返回报错 没有该料号
		Map paramMap = new HashMap();
		paramMap.put("partNo",partCode);
		paramMap.put("tenantId",tenantId);
		List<Map> partList = remoteMapper.getPartInfoByCode(paramMap);
		if(null !=partList && partList.size()>0){
			return partList;
		}
		partCode = serialNumber.substring(0,7);
		paramMap.put("partNo",partCode);
		partList = remoteMapper.getPartInfoByCode(paramMap);
		return partList;
	}
	@DSTransactional
	public R submitEntryWarehouser(@RequestBody JSONObject jsonParam){
		//仓库ID 储位ID  :list<Map> :[{料号ID1 ，[序列号 数量]} ,{料号ID2 ，[序列号 数量]}]
		int warehouserId = jsonParam.getInteger("warehouserId");
		int loccationId = jsonParam.getInteger("loccationId");
		JSONArray infoList = jsonParam.getJSONArray("infoList");
		List<Map> stockList = new ArrayList();
		for(int i = 0; i < infoList.size(); i++){
			JSONObject obj = 	infoList.getJSONObject(i);
			int partId = obj.getInteger("partId");
			JSONArray partArray = obj.getJSONArray("partList");
			for(int k= 0 ;k<partArray.size();k++){
				JSONObject partObj = 	infoList.getJSONObject(k);
				String serialNumber =partObj.getString("serialNumber");
				int number = partObj.getInteger("number");
				if(number == 1){
					//插入当前
				}else{
					//循环组装
				}
			}
		}
		return null;
	}

	@DSTransactional
	public R getDocumentList(@RequestBody JSONObject jsonParam){
		String documentType  = jsonParam.getString("documentType");
		String documentNo  = jsonParam.getString("documentNo");
		int tenantId  = jsonParam.getInteger("tenantId");
		Map paramMap = new HashMap();
		paramMap.put("documentType",documentType);
		paramMap.put("tenantId",tenantId);
		paramMap.put("documentNo",documentNo);
		List partList = remoteMapper.getDocumentListByType(paramMap);
		return R.ok(partList);
	}
	@DSTransactional
	public R getDocumentDetailList(@RequestBody JSONObject jsonParam){
		String documentId  = jsonParam.getString("documentId");
		Map paramMap = new HashMap();
		paramMap.put("documentId",documentId);
		List<Map> detailList = remoteMapper.getDocumentDetailList(paramMap);
		if(null !=detailList && detailList.size()>0){
			 for(Map map : detailList ){
			 	int partId = (int)map.get("part_id");
			 	int warehouseId =(int)map.get("warehouseId");
				 Map paramMap2 = new HashMap();
				 paramMap2.put("documentId",documentId);
				 paramMap2.put("partId",partId);
				 paramMap2.put("warehouseId",warehouseId);
				int partCount =remoteMapper.getStrockCountByPartAndDocunetId(paramMap2);
				 map.put("partCount",partCount);
			 }
		}
		return R.ok(detailList);
	}


	@DSTransactional
	public R getOutDetailList(@RequestBody JSONObject jsonParam){
		String documentId  = jsonParam.getString("documentId");
		Map paramMap = new HashMap();
		paramMap.put("documentId",documentId);
		List<Map> detailList = remoteMapper.getDocumentDetailList(paramMap);
		if(null !=detailList && detailList.size()>0){
			for(Map map : detailList ){
				int partId = (int)map.get("part_id");
				int warehouseId = (int)map.get("warehouseId");
				Map paramMap2 = new HashMap();
				paramMap2.put("documentId",documentId);
				paramMap2.put("partId",partId);
				paramMap2.put("warehouseId",warehouseId);
				int partCount =remoteMapper.getOutCountByPartAndDocunetId(paramMap2);
				map.put("partCount",partCount);
			}
		}
		return R.ok(detailList);
	}

	@DSTransactional
	public R submitStockHtIn(@RequestBody JSONObject jsonParam){
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int tenantId  = jsonParam.getInteger("tenantId");
		long warehouserId = jsonParam.getLong("warehouserId");
		int vendorId = jsonParam.getInteger("vendorId");
		String stockType =jsonParam.getString("stockType");
		int locationId =0;
		locationId = jsonParam.getInteger("locationId");
		List<Map> locationList = remoteMapper.getLocationIdByWarehouse(warehouserId);
		if(null !=locationList  && locationList.size()>0){
			 if(locationId==0){
				 locationId =(int)locationList.get(0).get("LOCATION_ID");
			 }
		}else{
			return R.failed("仓库未配置储位信息！");
		}

		int documentId = jsonParam.getInteger("documentId");
//		R r=getDocumentDetailList(jsonParam);
//		List<Map> partList = (List)r.getData();
//		List<Map> partS
		R r =getDocumentDetailList(jsonParam);
		List<Map> detailList = (List<Map>)r.getData();


		List<WmsStockHtEntity> entityList =new ArrayList<>();
		BigDecimal cout = new BigDecimal(0);
		for(int i = 0 ;i<codeList.size();i++){
			JSONObject obj = codeList.getJSONObject(i);
			WmsStockHtEntity entity = new WmsStockHtEntity();
			String reelNo = obj.getString("serialNumber");
			entity.setReelNo(reelNo);
			List htList = remoteMapper.getStockByReelNo(obj.getString("serialNumber"));
			if(null!=htList&& htList.size()>0){
				return R.failed("序列号："+obj.getString("serialNumber") +"重复入库");
			}



			List<Map> partList = null;


			//华旗
//			 partList =getPartInfoByCode(obj.getString("serialNumber"),tenantId);
//			if(null ==partList || partList.size()<=0){
//				continue;
//			}


			//层远
			if("Y".equals(stockType)){
				partList = remoteMapper.getGmaterialByReelNo(reelNo);
			}

			if("C".equals(stockType)){
				partList = remoteMapper.getGSnStatusByReelNo(reelNo);
				if(null == partList || partList.size()==0){
					return R.failed("序列号："+obj.getString("serialNumber") +"不存在！");
				}
				String qcNo= (String)partList.get(0).get("qcNo");
				if(StringUtils.isEmpty(qcNo)||"N/A".equals(qcNo)){
					return R.failed("序列号："+obj.getString("serialNumber") +"未做OQC检查！");
				}
				List<Map> qcResultList = remoteMapper.getQcResultByQcNo(qcNo);
				if(null !=qcResultList && qcResultList.size()>0){
					String qcResult = (String)qcResultList.get(0).get("qcResult");
					if("1".equals(qcResult)){
						return R.failed("序列号："+obj.getString("serialNumber") +"OQC检查不合格，批退处理！");
					}
				}else{
					return R.failed("序列号："+obj.getString("serialNumber") +"未做OQC检查！");
				}
			}
			if(null ==partList || partList.size()==0){
				return R.failed("序列号："+obj.getString("serialNumber") +"未取号！");
			}



			logger.error("submitStockHtIn partList :"+partList.toString());
			int partId = (int)partList.get(0).get("partId");

			boolean flag = true;
			for(Map map : detailList){
				int detaliPartId =(int)map.get("part_id");
				int warehouseId = (int)map.get("warehouseId");
				if(partId ==detaliPartId && warehouserId ==warehouseId){
					flag =false;
					int partCount= (int)map.get("partCount");
					int number =(int)map.get("number");
					String partDesc =(String)map.get("part_desc");
					if (partCount-number>=0){
						return R.failed("商品："+partDesc +"在仓库入库数量已满！！");
					}
					break;
				}
			}
			if(flag){
				return R.failed("序列号："+obj.getString("serialNumber") +"不在订单入库范围！！");
			}
			entity.setOrderNo(String.valueOf(documentId));
			entity.setStatus(0);
			entity.setPartId(partId);
			entity.setTenantId(tenantId);
			entity.setWarehouseId(warehouserId);
			entity.setVendorId(vendorId);
			entity.setLocationId(locationId);
			entity.setStockType(stockType);
			entity.setLotNo(String.valueOf(partList.get(0).get("lot")));
			entity.setQty(BigDecimal.valueOf(Long.valueOf(String.valueOf(partList.get(0).get("qty")))));
			//entity.setQty(new BigDecimal(1)); //华旗
			entity.setInstockTime(LocalDateTime.now());
			entityList.add(entity);
			cout =cout.add(entity.getQty());
		}
		if(null !=entityList && entityList.size()>0){
			remoteMapper.insertStockHtList(entityList);
		}

		return R.ok(cout);
	}

	@DSTransactional
	public R submitStockIn(@RequestBody JSONObject jsonParam){
		int documentId = jsonParam.getInteger("documentId");
		PopularUser user = SecurityUtils.getUser();
		//数据写入 正式表
		remoteMapper.insertStockByDocumentId(String.valueOf(documentId));
		//更新ht表状态
		remoteMapper.updateStockHtByDocumentId(String.valueOf(documentId));
//		R r =getDocumentDetailList(jsonParam);
//		List<Map> detailList = (List<Map>)r.getData();
//		if(null !=detailList && detailList.size()>0 ){
//			for(Map map : detailList){
//				int channelId =0;
//				if(null == map.get("channelId")){
//					continue;
//				}
//				channelId = (int)map.get("channelId");
//				if(channelId>0){
//					int  partId = (int)mavp.get("part_id");
//					int partCount = (int)map.get("partCount");
//					WmsChannelDetailsEntity inquery = new WmsChannelDetailsEntity();
//					inquery.setChannelId(channelId);
//					inquery.setPartId(partId);
//					QueryWrapper<WmsChannelDetailsEntity> intswrapper = Wrappers.query(inquery);
//					List<WmsChannelDetailsEntity> inList= channelDetailsMapper.selectList(intswrapper);
//					if(null != inList && inList.size()>0){
//						WmsChannelDetailsEntity inEntity = inList.get(0);
//						int num = inEntity.getAmount();
//						inEntity.setAmount(num+partCount);
//						channelDetailsMapper.updateById(inEntity);
//					}else{
//						WmsChannelDetailsEntity entity = new  WmsChannelDetailsEntity();
//						entity.setAmount(partCount);
//						entity.setChannelId(channelId);
//						entity.setPartId(partId);
//						entity.setCreateTime(LocalDateTime.now());
//						entity.setCreateUser(user.getId().intValue());
//						channelDetailsMapper.insert(entity);
//					}
//				}
//
//			}
//		}
		return R.ok();
	}

	@DSTransactional
	public R submitOutStockLast(@RequestBody JSONObject jsonParam) throws Exception {
		int documentId = jsonParam.getInteger("documentId");
		//查询wms_out_stock出库状态的数据
		List<Map> outList = remoteMapper.getWmsOutStockByOrderId(documentId);
		if(null !=outList&& outList.size()>0){
			for(Map map : outList){
				String reelNo = (String)map.get("serial_number");
				//根据reelNo
				remoteMapper.updateStockByReelNo(reelNo);
				//更新wms_out_stock 表状态未2
				Map paramMap = new HashMap();
				paramMap.put("reelNo",reelNo);
				paramMap.put("documentId",String.valueOf(documentId));
				remoteMapper.updatOutStockByReenNo(paramMap);
			}
			//getOutDetailList
//			R r=getOutDetailList(jsonParam);
//			List<Map> detailList =(List<Map>) r.getData();
//			if(null !=detailList && detailList.size()>0){
//				for(Map map : detailList){
//					int channelId =0;
//					if(null == map.get("channelId")){
//						continue;
//					}
//					channelId = (int)map.get("channelId");
//					if(channelId>0){
//						int  partId = (int)map.get("part_id");
//						int partCount = (int)map.get("partCount");
//						WmsChannelDetailsEntity inquery = new WmsChannelDetailsEntity();
//						inquery.setChannelId(channelId);
//						inquery.setPartId(partId);
//						QueryWrapper<WmsChannelDetailsEntity> intswrapper = Wrappers.query(inquery);
//						List<WmsChannelDetailsEntity> inList= channelDetailsMapper.selectList(intswrapper);
//						if(null != inList && inList.size()>0){
//							WmsChannelDetailsEntity entity =inList.get(0);
//							int  amout = entity.getAmount();
//							if(amout<partCount){
//								throw  new Exception("渠道商品数量少于出库数量！");
//							}
//							entity.setAmount(amout-partCount);
//							channelDetailsMapper.updateById(entity);
//						}else{
//								throw  new Exception("渠道商品数量少于出库数量！");
//						}
//					}
//				}
//			}

			return R.ok();
		}else{
			return  R.failed("未执行扫码新的操作！");
		}

	}

	@DSTransactional
	public R deleStockHtIn(@RequestBody JSONObject jsonParam){
		int documentId = jsonParam.getInteger("documentId");
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		for(int i = 0 ;i<codeList.size();i++){
			JSONObject obj = codeList.getJSONObject(i);
			String serialNumber = obj.getString("serialNumber");
			Map paramMap = new HashMap();
			paramMap.put("documentId",String.valueOf(documentId));
			paramMap.put("serialNumber",serialNumber);
			remoteMapper.deleStockHtIn(paramMap);
		}
		return R.ok();
	}
	@DSTransactional
	public R deleStockOut(@RequestBody JSONObject jsonParam){
		int documentId = jsonParam.getInteger("documentId");
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		for(int i = 0 ;i<codeList.size();i++){
			JSONObject obj = codeList.getJSONObject(i);
			String serialNumber = obj.getString("serialNumber");
			Map paramMap = new HashMap();
			paramMap.put("documentId",String.valueOf(documentId));
			paramMap.put("serialNumber",serialNumber);
			remoteMapper.deleStockOut(paramMap);
		}
		return R.ok();
	}


	@DSTransactional
	public R submitStockOut(@RequestBody JSONObject jsonParam){
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int tenantId  = jsonParam.getInteger("tenantId");
		int warehouserId = jsonParam.getInteger("warehouserId");
		//查询仓库下的储位
		int customerId = jsonParam.getInteger("customerId");
		int documentId = jsonParam.getInteger("documentId");

		R r=getOutDetailList(jsonParam);
		List<Map> detailList =(List<Map>) r.getData();
		BigDecimal count  = new BigDecimal(0);
		for(int i = 0 ;i<codeList.size();i++){

			JSONObject obj = codeList.getJSONObject(i);

//			List<Map> partList =getPartInfoByCode(obj.getString("serialNumber"),tenantId);
//			if(null ==partList || partList.size()<=0){
//				//return R.failed("序列号："+obj.getString("serialNumber") +"错误");
//				continue;
//			}

			String reelNo = obj.getString("serialNumber");
			WmsStockEntity wmsStockEntity = new WmsStockEntity();
			wmsStockEntity.setReelNo(reelNo);
			QueryWrapper<WmsStockEntity> swrapper = Wrappers.query(wmsStockEntity);
			List<WmsStockEntity> stockEntityList= stockMapper.selectList(swrapper);
			if(null == stockEntityList || stockEntityList.size() <=0){
				return R.failed("序列号："+reelNo +"未做入库操作");
			}

			if(warehouserId != stockEntityList.get(0).getWarehouseId()){
				return R.failed("序列号："+reelNo +"不在对应的出库仓！！");
			}
			WmsOutStockEntity where = new WmsOutStockEntity();
			where.setSerialNumber(reelNo);
			where.setStatus(1);
			QueryWrapper<WmsOutStockEntity> wrapper = Wrappers.query(where);
			List<WmsOutStockEntity> list = outStockMapper.selectList(wrapper);
			if (null != list && list.size() > 0){
				return R.failed("序列号："+reelNo +"重复扫码");
			}

			int partId = stockEntityList.get(0).getPartId();
			boolean flag = true;
			for(Map map : detailList){
				int detaliPartId =(int)map.get("part_id");
				int warehouseId = (int)map.get("warehouseId");
				if(partId ==detaliPartId && warehouserId ==warehouseId){
					flag =false;
					int partCount= (int)map.get("partCount");
					int number =(int)map.get("number");
					String partDesc =(String)map.get("part_desc");
					if (partCount-number>=0){
						return R.failed("商品："+partDesc +"在仓库出库数量已满！！");
					}
					break;
				}
			}
			if(flag){
				return R.failed("序列号："+obj.getString("serialNumber") +"不在订单出库范围！！");
			}

			WmsOutStockEntity inEntity = new WmsOutStockEntity();
			inEntity.setOrderId(documentId+"");
			inEntity.setCustomerId(customerId+"");
			inEntity.setPartId(String.valueOf(partId));
			inEntity.setInputNum(BigDecimal.valueOf(1));
			inEntity.setSerialNumber(reelNo);
			inEntity.setTenantId(Long.valueOf(tenantId));
			inEntity.setCreateTime(LocalDateTime.now());
			inEntity.setUpdateTime(LocalDateTime.now());
			inEntity.setStatus(1);
			inEntity.setEnabled(1);
			inEntity.setType(1);
			count = count.add(stockEntityList.get(0).getQty());
			outStockMapper.insert(inEntity);
		}
		return R.ok(count);
	}

	@DSTransactional
	public R accessoryIn(@RequestBody JSONObject jsonParam){
				PopularUser user = SecurityUtils.getUser();
				long warehouserId = jsonParam.getLong("warehouserId");
				int locationId = jsonParam.getInteger("locationId");
				int vendorId = jsonParam.getInteger("vendorId");
				String stockType = jsonParam.getString("stockType");
				String serialNumber = jsonParam.getString("serialNumber");
				String remark = jsonParam.getString("remark");
				String custmoerId = jsonParam.getString("custmoerId");
				BigDecimal qty = jsonParam.getBigDecimal("qty");
				List<Map> locationList = remoteMapper.getLocationIdByWarehouse(warehouserId);
				if(null !=locationList  && locationList.size()>0){
					if(locationId==0){
						locationId =(int)locationList.get(0).get("LOCATION_ID");
					}
				}else{
					return R.failed("仓库未配置储位信息！");
				}
				List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
				if(null ==partList || partList.size()<=0){
					return R.failed("序列号"+serialNumber +"错误:未维护入系统的商品！");
				}

				WmsStockHtEntity where = new WmsStockHtEntity();
				where.setPartId((Integer) partList.get(0).get("partId"));
				where.setStockType(stockType);
				where.setStatus(0);
				if("ACC".equals(stockType)){
					where.setVendorId(vendorId);
				}
				QueryWrapper<WmsStockHtEntity> wrapper = Wrappers.query(where);
				WmsStockHtEntity hardwareTmpEntity = stockHtMapper.selectOne(wrapper);
				BigDecimal stockNumber = new BigDecimal(0);
				if("ACCOUT".equals(stockType)){
					//出库校验总数量  stockMapper
					WmsStockEntity stockEntity = new WmsStockEntity();
					stockEntity.setPartId((Integer) partList.get(0).get("partId"));
					stockEntity.setStatus(1);
					QueryWrapper<WmsStockEntity> entyWrapper = Wrappers.query(stockEntity);
					List<WmsStockEntity> entityList = stockMapper.selectList(entyWrapper);
					if(null != entityList && entityList.size()>0){
						for(WmsStockEntity entity :entityList ){
							stockNumber=stockNumber.add(entity.getQty());
						}
						if(stockNumber.compareTo(qty) < 0){
							return R.failed("错误:商品"+partList.get(0).get("partName")+"出库数量"+qty+"大于库存数量"+stockNumber);
						}
					}else{
						return R.failed("错误:商品"+partList.get(0).get("partName")+"出库数量大于库存数量");
					}

				}

				if(null != hardwareTmpEntity){
					BigDecimal total =hardwareTmpEntity.getQty().add(qty);
					if(stockNumber.compareTo(total) < 0){
						return R.failed("错误:商品"+partList.get(0).get("partName")+"出库数量"+total+"大于库存数量"+stockNumber);
					}
					hardwareTmpEntity.setQty(total);
					stockHtMapper.updateById(hardwareTmpEntity);
				}else{
					WmsStockHtEntity entity = new WmsStockHtEntity();
					entity.setStatus(0);
					entity.setTenantId(user.getTenantId().intValue());
					entity.setUpdateUserid(user.getId().intValue());
					entity.setUpdateTime(LocalDateTime.now());
					entity.setReelNo(serialNumber);
					entity.setStockType(stockType);
					entity.setQty(qty);
					entity.setVendorId(vendorId);
					entity.setWarehouseId(warehouserId);
					entity.setLocationId(locationId);
					entity.setPartId((Integer)partList.get(0).get("partId"));
					if("ACCOUT".equals(stockType)) {
						entity.setRemark(remark);
						entity.setJdeNo(custmoerId);
					}
					stockHtMapper.insert(entity);
				}
			return R.ok();
	}

	@DSTransactional
	public R getAccessoryDetail(@RequestBody JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		String stockType = jsonParam.getString("stockType");
		Map paramMap = new HashMap();
		paramMap.put("stockType",stockType);
		paramMap.put("tenantId",user.getTenantId().intValue());
		List<Map> hardwareTmpEntity = remoteMapper.getAccessoryDetail(paramMap);
		return R.ok(hardwareTmpEntity);
	}
	@DSTransactional
	public R deleteAccessoryHt(@RequestBody JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		int vendorId = jsonParam.getInteger("vendorId");
		String serialNumber = jsonParam.getString("serialNumber");
		BigDecimal qty = jsonParam.getBigDecimal("qty");
		String stockType = jsonParam.getString("stockType");

		List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
		if(null ==partList || partList.size()<=0){
			return R.failed("序列号"+serialNumber +"错误:未维护入系统的商品！");
		}

		WmsStockHtEntity where = new WmsStockHtEntity();
		where.setPartId((Integer) partList.get(0).get("partId"));
		where.setStockType(stockType);
		where.setStatus(0);
		where.setTenantId(user.getTenantId().intValue());
		if("ACC".equals(stockType) ){
			where.setVendorId(vendorId);
		}
		QueryWrapper<WmsStockHtEntity> wrapper = Wrappers.query(where);
		WmsStockHtEntity hardwareTmpEntity = stockHtMapper.selectOne(wrapper);
		if(null ==hardwareTmpEntity ){
			return R.failed("错误:商品"+partList.get(0).get("partName")+"未做扫码操作！");
		}
		if (hardwareTmpEntity.getQty().compareTo(qty) < 0) {
			return R.failed("错误:商品"+partList.get(0).get("partName")+"删除数量大于已扫码数量！");
		}
		BigDecimal total = hardwareTmpEntity.getQty().subtract(qty);
		hardwareTmpEntity.setQty(total);
		stockHtMapper.updateById(hardwareTmpEntity);
		return R.ok();
	}

	@DSTransactional
	public R submitAccessoryDetail(@RequestBody JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		String stockType = jsonParam.getString("stockType");
		Map paramMap = new HashMap();
		paramMap.put("stockType",stockType);
		paramMap.put("tenantId",user.getTenantId().intValue());
		List<Map> entityList = remoteMapper.getAccessoryDetail(paramMap);
		if(null!=entityList && entityList.size()>0){
			if("ACC".equals(stockType)){
				for(Map map :entityList ){
					WmsStockEntity queryEntity = new WmsStockEntity();
					queryEntity.setPartId((Integer)map.get("part_id"));
					queryEntity.setStatus(1);
					queryEntity.setVendorId((Integer)map.get("vendor_id"));
					queryEntity.setWarehouseId((long)map.get("warehouse_id"));
					queryEntity.setLocationId((Integer)map.get("location_id"));
					QueryWrapper<WmsStockEntity> entyWrapper = Wrappers.query(queryEntity);
					WmsStockEntity stockEntity = stockMapper.selectOne(entyWrapper);
					if(null != stockEntity){
						BigDecimal total =stockEntity.getQty().add((BigDecimal)map.get("qty"));
						stockEntity.setQty(total);
						stockMapper.updateById(stockEntity);
					}else{
						WmsStockEntity entity = new WmsStockEntity();
						entity.setStatus(1);
						entity.setTenantId(user.getTenantId().intValue());
						entity.setUpdateUserid(user.getId().intValue());
						entity.setUpdateTime(LocalDateTime.now());
						entity.setReelNo((String)map.get("reel_no"));
						entity.setStockType(stockType);
						entity.setQty((BigDecimal)map.get("qty"));
						entity.setVendorId((Integer)map.get("vendor_id"));
						entity.setWarehouseId((long)map.get("warehouse_id"));
						entity.setLocationId((Integer)map.get("location_id"));
						entity.setPartId((Integer)map.get("part_id"));
						stockMapper.insert(entity);
					}
					remoteMapper.updateWmsStockHtById((int)map.get("id"));
				}
			}else{
				for(Map map :entityList ){
					WmsStockEntity queryEntity = new WmsStockEntity();
					queryEntity.setPartId((Integer)map.get("part_id"));
					queryEntity.setStatus(1);
					QueryWrapper<WmsStockEntity> entyWrapper = Wrappers.query(queryEntity);
					List<WmsStockEntity> stockList = stockMapper.selectList(entyWrapper);
					BigDecimal totalOut =(BigDecimal)map.get("qty");
					for(WmsStockEntity stockEntity : stockList){
						BigDecimal qty =stockEntity.getQty();
						if(totalOut.compareTo(qty) <= 0){
							//直接出库 跳出循环
							qty =qty.subtract(totalOut);
							stockEntity.setQty(qty);
							stockMapper.updateById(stockEntity);
							break;
						}else{
							stockEntity.setQty(BigDecimal.valueOf(0));
							stockMapper.updateById(stockEntity);
							totalOut =totalOut.subtract(qty);
						}
					}
					remoteMapper.updateWmsStockHtById((int)map.get("id"));
				}
			}


		}else{
			return R.failed("没有扫码数据，请扫码之后再提交！");
		}
		return R.ok();
	}
	@DSTransactional
	public R afterSalesToStockHt(@RequestBody JSONObject jsonParam){
		PopularUser user = SecurityUtils.getUser();
		long warehouserId = jsonParam.getLong("warehouserId");
		int locationId = jsonParam.getInteger("locationId");

		List<Map> locationList = remoteMapper.getLocationIdByWarehouse(warehouserId);
		if(null !=locationList  && locationList.size()>0){
			if(locationId==0){
				locationId =(int)locationList.get(0).get("LOCATION_ID");
			}
		}else{
			return R.failed("仓库未配置储位信息！");
		}


		int vendorId = jsonParam.getInteger("vendorId");
		String stockType = jsonParam.getString("stockType");
		String palletNo = jsonParam.getString("palletNo");//栈板码

		WmsStockEntity where = new WmsStockEntity();
		where.setLockStatus("1");
		where.setOrderNo(palletNo);
		QueryWrapper<WmsStockEntity> wrapper = Wrappers.query(where);
		List<WmsStockEntity> entityList = stockMapper.selectList(wrapper);
		if(null != entityList &&entityList.size()>0){
			return  R.failed("栈板已关闭，不能再进行扫码操作！");
		}

		String deliveryNO = jsonParam.getString("deliveryNO"); //快递单号
		int num = jsonParam.getInteger("num");
		int customerId = jsonParam.getInteger("customerId");
		int deptId = jsonParam.getInteger("deptId");
		String remark =jsonParam.getString("remark");
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		if(null != codeList && codeList.size()>0){
			for(int i = 0;i<codeList.size();i++){
				JSONObject obj = codeList.getJSONObject(i);
				String serialNumber = obj.getString("serialNumber");
				List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
				if(null ==partList || partList.size()<=0){
					continue;
				}
				//AFTERIN
				List htList = remoteMapper.getAfterStockByReelNo(obj.getString("serialNumber"));
				if(null!=htList&& htList.size()>0){
					return R.failed("序列号："+obj.getString("serialNumber") +"重复入库");
				}
				WmsStockHtEntity entity = new WmsStockHtEntity();
				entity.setReelNo(serialNumber);
				entity.setOrderNo(palletNo);
				entity.setStatus(0);
				entity.setPartId((int)partList.get(0).get("partId"));
				entity.setTenantId(user.getTenantId().intValue());
				entity.setWarehouseId(warehouserId);
				entity.setVendorId(vendorId);
				entity.setLocationId(locationId);
				entity.setStockType(stockType);
				entity.setQty(BigDecimal.valueOf(1));
				entity.setInstockTime(LocalDateTime.now());
				entity.setRemark(remark);
				entity.setPdlineId(deptId); //所属部门
				entity.setJdeNo(String.valueOf(customerId));
				entity.setWorkOrder(deliveryNO); //快递单号
				stockHtMapper.insert(entity);
			}
		}else{
			// 格式化时间
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
			for(int i = 0;i<num;i++){
				//JSONObject obj = codeList.getJSONObject(i);
				String serialNumber = jsonParam.getString("serialNumber");
				List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
				if(null ==partList || partList.size()<=0){
					continue;
				}
				Date date = new Date();
				String formattedDate = sdf.format(date);
				String partNo = (String)partList.get(0).get("partNo");
				WmsStockHtEntity entity = new WmsStockHtEntity();
				serialNumber =partNo+formattedDate+"0000"+i;
				entity.setReelNo(serialNumber);
				entity.setOrderNo(palletNo);
				entity.setStatus(0);
				entity.setPartId((int)partList.get(0).get("partId"));
				entity.setTenantId(user.getTenantId().intValue());
				entity.setWarehouseId(warehouserId);
				entity.setVendorId(vendorId);
				entity.setLocationId(locationId);
				entity.setStockType(stockType);
				entity.setQty(BigDecimal.valueOf(1));
				entity.setInstockTime(LocalDateTime.now());
				entity.setRemark(remark);
				entity.setPdlineId(deptId); //所属部门
				entity.setJdeNo(String.valueOf(customerId));
				entity.setWorkOrder(deliveryNO); //快递单号
				stockHtMapper.insert(entity);
			}
		}
		return R.ok();
	}

	@DSTransactional
	public R getSalesStockHtList(@RequestBody JSONObject jsonParam){
		String palletNo = jsonParam.getString("palletNo");//栈板码
		return R.ok(remoteMapper.getSalesStockHtList(palletNo));
	}

	@DSTransactional
	public R subminSalesStockHtTo(@RequestBody JSONObject jsonParam){
		String palletNo = jsonParam.getString("palletNo");//栈板码
		WmsStockHtEntity queryEntity = new WmsStockHtEntity();
		queryEntity.setStatus(0);
		queryEntity.setOrderNo(palletNo);
		QueryWrapper<WmsStockHtEntity> entyWrapper = Wrappers.query(queryEntity);
		List<WmsStockHtEntity> entityList = stockHtMapper.selectList(entyWrapper);
		if(null != entityList&& entityList.size()>0){
			for(WmsStockHtEntity htEntity :  entityList){
				WmsStockEntity entity = new WmsStockEntity();
				entity.setReelNo(htEntity.getReelNo());
				entity.setOrderNo(htEntity.getOrderNo());
				entity.setStatus(1);
				entity.setPartId(htEntity.getPartId());
				entity.setTenantId(htEntity.getTenantId());
				entity.setWarehouseId(htEntity.getWarehouseId());
				entity.setVendorId(htEntity.getVendorId());
				entity.setLocationId(htEntity.getLocationId());
				entity.setStockType(htEntity.getStockType());
				entity.setQty(BigDecimal.valueOf(1));
				entity.setInstockTime(LocalDateTime.now());
				entity.setRemark(htEntity.getRemark());
				entity.setJdeNo(htEntity.getJdeNo());
				entity.setPdlineId(htEntity.getPdlineId());
				entity.setWorkOrder(htEntity.getWorkOrder()); //快递单号
				entity.setLockStatus("0");
				stockMapper.insert(entity);
				htEntity.setStatus(1);
				stockHtMapper.updateById(htEntity);
			}
		}else{
			return R.failed("栈板下未绑定扫码操作！！");
		}
		return R.ok();
	}

	@DSTransactional
	public R getAfterSalesStock(@RequestBody JSONObject jsonParam){
		String palletNo = jsonParam.getString("palletNo");//栈板码
		List<Map> list = remoteMapper.getAfterSalesStock(palletNo);
		if(null != list && list.size()>0){
			Map map = new HashMap();
			map.put("list",list);
			map.put("vendorName",list.get(0).get("vendor_name"));
			return R.ok(map);
		}else{
			return R.failed("栈板未做绑定扫码操作或者栈板未关闭！");
		}
	}

	@DSTransactional
	public R submitAfterSalesStock(@RequestBody JSONObject jsonParam){
		String palletNo = jsonParam.getString("palletNo");//栈板码
		WmsStockEntity stockEntity = new WmsStockEntity();
		stockEntity.setOrderNo(palletNo);
		stockEntity.setStatus(1);
		stockEntity.setLockStatus("1");
		QueryWrapper<WmsStockEntity> entyWrapper = Wrappers.query(stockEntity);
		List<WmsStockEntity> entityList = stockMapper.selectList(entyWrapper);
		if(null != entityList && entityList.size()>0){
			remoteMapper.updateStockByOrderNo(palletNo);
			return R.ok();
		}else{
			return R.failed("栈板未做绑定扫码操作或者栈板未关闭！");
		}
	}

	@DSTransactional
	public R clonePallet(@RequestBody JSONObject jsonParam){
		String palletNo = jsonParam.getString("palletNo");//栈板码
		remoteMapper.clonePallet(palletNo);
		return  R.ok();
	}


	@DSTransactional
	public R getTransferInfo(@RequestBody JSONObject jsonParam){
		int transferId = jsonParam.getInteger("transferId");//栈板码
		List<Map> transList = remoteMapper.getTransferInfo(transferId);
		if(null !=transList && transList.size()>0){
			for(Map map :transList ){
				int partId = (int)map.get("part_id");
				int detailId = (int)map.get("id");
				Map partamMap = new HashMap();
				partamMap.put("partId",partId);
				partamMap.put("transferId",transferId);
				partamMap.put("detailId",detailId);
				int count = remoteMapper.getTransfeCountByPartId(partamMap);
				map.put("transCount",count);
			}
		}
		return  R.ok(transList);
	}


	@DSTransactional
	public R confirmTransfer(@RequestBody JSONObject jsonParam) throws Exception {
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int transferId = jsonParam.getInteger("transferId");
		int inWarehouseId =jsonParam.getInteger("inWarehouseId");
		int outWarehouseId =jsonParam.getInteger("outWarehouseId");
		PopularUser user = SecurityUtils.getUser();

		if(null !=codeList && codeList.size()>0){

			for(int i=0;i<codeList.size();i++){
				JSONObject obj =codeList.getJSONObject(i);
				String serialNumber= obj.getString("serialNumber");

				List<Map> partList =getPartInfoByCode(obj.getString("serialNumber"),user.getTenantId().intValue());
				if(null ==partList || partList.size()<=0){
					//return R.failed("序列号："+obj.getString("serialNumber") +"错误");
					continue;
				}
				//int detailId =obj.getInteger("detailId");
				WmsStockEntity wmsStockEntity = new WmsStockEntity();
				wmsStockEntity.setReelNo(serialNumber);
				wmsStockEntity.setStatus(1);
				QueryWrapper<WmsStockEntity> swrapper = Wrappers.query(wmsStockEntity);
				List<WmsStockEntity> stockEntityList= stockMapper.selectList(swrapper);
				if(null == stockEntityList || stockEntityList.size() <=0){
					return R.failed("序列号："+serialNumber +"未做入库操作");
				}
				if(stockEntityList.get(0).getStatus() ==2){
					return R.failed("序列号："+serialNumber +"已经出库");
				}
				if(outWarehouseId !=stockEntityList.get(0).getWarehouseId()){
					return R.failed("序列号："+serialNumber +"不在调出仓库！");
				}
				Map tMap = new HashMap();
				tMap.put("transferId",transferId);
				tMap.put("reelNo",serialNumber);
				List<Map> tlist = remoteMapper.getTransferByReelNo(tMap);
				if(null !=tlist&&tlist.size()>0){
					return R.failed("序列号："+serialNumber +"重复操作！");
				}
				//List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
				if(null !=partList && partList.size()>0){
					Map map = new HashMap();
					map.put("transfer_id",transferId);
					map.put("in_channal",inWarehouseId);
					map.put("out_channal",outWarehouseId);
					map.put("partId",partList.get(0).get("partId"));
					List<Map> detailList = remoteMapper.getTransferDetailByWarehouse(map);
					if(null ==detailList ||detailList.size()<=0){
						throw new  Exception("序列号："+serialNumber +"不在调拨范围！");
					}
					int num = (int)detailList.get(0).get("num");
					long transferNum = (long)detailList.get(0).get("transferNum");
					if(transferNum >=num){
						throw new  Exception("超过仓库调拨数量："+num +"！") ;
					}
					Map insetMap = new HashMap();
					insetMap.put("transfer_id",transferId);
					insetMap.put("reel_no",serialNumber);
					insetMap.put("status","0");
					insetMap.put("part_id",(int)partList.get(0).get("partId"));
					insetMap.put("oper_id",user.getId().intValue());
					insetMap.put("detail_id",detailList.get(0).get("id"));
					insetMap.put("create_time",LocalDateTime.now());
					insetMap.put("out_order_id",0);

					remoteMapper.insertTransfStock(insetMap);
				}
			}
		}
		return  R.ok();
	}

	@DSTransactional
	public R deleteTransfer(@RequestBody JSONObject jsonParam){
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int transferId = jsonParam.getInteger("transferId");
		if(null !=codeList && codeList.size()>0){
			for(int i=0;i<codeList.size();i++){
				JSONObject obj =codeList.getJSONObject(i);
				String serialNumber= obj.getString("serialNumber");
					Map insetMap = new HashMap();
					insetMap.put("transfer_id",transferId);
					insetMap.put("reel_no",serialNumber);
					remoteMapper.deleteTransfer(insetMap);
			}
		}
		return  R.ok();
	}

	@DSTransactional
	public R submitTransfer(@RequestBody JSONObject jsonParam){
		int transferId = jsonParam.getInteger("transferId");
	//	int warehouserId = jsonParam.getInteger("warehouserId");
		int locationId = jsonParam.getInteger("locationId");
		JSONArray detaliList = jsonParam.getJSONArray("detaliList");

		if(detaliList !=null && detaliList.size()>0){
			for(int i = 0;i<detaliList.size();i++){
				JSONObject obj =detaliList.getJSONObject(i);
				int partId = obj.getInteger("partId");
				int  inChannal =obj.getInteger("inChannal");
				int detailId =obj.getInteger("detailId");
				int  outChannal =obj.getInteger("outChannal");
//				int  transCount =obj.getInteger("transCount");
				List<Map> locationList = remoteMapper.getLocationIdByWarehouse(inChannal);
				if(null !=locationList  && locationList.size()>0){
					if(locationId==0){
						locationId =(int)locationList.get(0).get("LOCATION_ID");
					}
				}
					Map map = new HashMap();
					map.put("transferId",transferId);
					map.put("detailId",detailId);
					map.put("warehouserId",inChannal);
					map.put("locationId",locationId);
					map.put("orderNo",transferId);
					if(outChannal==90){
						map.put("stockType","C");
					}
					if(inChannal==90){
						map.put("stockType","AFTERIN");
					}
					map.put("partId",partId);
					remoteMapper.updateTransfStock(map);
			}
			remoteMapper.updateTransOrderStaus(transferId);
		}
		return  R.ok();
	}


	@DSTransactional
	public R getOtherOutInfo(@RequestBody JSONObject jsonParam){
		int orderId = jsonParam.getInteger("orderId");
		List<Map> transList = remoteMapper.getOtherOutInfo(orderId);
		if(null !=transList && transList.size()>0){
			for(Map map :transList ){
				int partId = (int)map.get("partId");
				long warehouseId =(long)map.get("warehouseId");
				Map partamMap = new HashMap();
				partamMap.put("partId",partId);
				partamMap.put("outOrderId",orderId);
				partamMap.put("warehouseId",warehouseId);
				int count = remoteMapper.getTransfeCountByPartId(partamMap);
				map.put("outCount",count);
			}
		}
		return  R.ok(transList);
	}

	@DSTransactional
	public R confirmOtherOut(@RequestBody JSONObject jsonParam) throws Exception {
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int orderId = jsonParam.getInteger("orderId");
		PopularUser user = SecurityUtils.getUser();
		R r =getOtherOutInfo(jsonParam);
		List<Map> list = (List<Map>)r.getData();
		List warehouseList = new ArrayList();
		for(Map mao : list){
			warehouseList.add(mao.get("warehouseId"));
		}
		if(null !=codeList && codeList.size()>0){

			for(int i=0;i<codeList.size();i++){
				JSONObject obj =codeList.getJSONObject(i);
				String serialNumber= obj.getString("serialNumber");
				int warehouserId = obj.getInteger("warehouseId");
				WmsStockEntity wmsStockEntity = new WmsStockEntity();
				wmsStockEntity.setReelNo(serialNumber);
				QueryWrapper<WmsStockEntity> swrapper = Wrappers.query(wmsStockEntity);
				List<WmsStockEntity> stockEntityList= stockMapper.selectList(swrapper);
				if(!warehouseList.contains(warehouserId)){
					throw  new Exception("出库仓库不在订单范围！");
				}
				if(null == stockEntityList || stockEntityList.size() <=0){
					//return R.failed("序列号："+serialNumber +"未做入库操作");
					throw  new Exception("序列号："+serialNumber +"未做入库操作");
				}
				if(stockEntityList.get(0).getWarehouseId() != warehouserId){
					throw  new Exception("序列号："+serialNumber +"不在出库仓库！");
				}

				List<Map> partList =getPartInfoByCode(serialNumber,user.getTenantId().intValue());
				if(null !=partList && partList.size()>0){
					Map insetMap = new HashMap();
					insetMap.put("out_order_id",orderId);
					insetMap.put("reel_no",serialNumber);
					insetMap.put("status","0");
					insetMap.put("part_id",(int)partList.get(0).get("partId"));
					insetMap.put("oper_id",user.getId().intValue());
					insetMap.put("create_time",LocalDateTime.now());
					insetMap.put("transfer_id",0);
					insetMap.put("detail_id",warehouserId);
					remoteMapper.insertTransfStock(insetMap);
				}
			}
		}
		return  R.ok();
	}

	@DSTransactional
	public R deleteOtherOut(@RequestBody JSONObject jsonParam){
		JSONArray codeList = jsonParam.getJSONArray("codeList");
		int orderId = jsonParam.getInteger("orderId");
		if(null !=codeList && codeList.size()>0){
			for(int i=0;i<codeList.size();i++){
				JSONObject obj =codeList.getJSONObject(i);
				String serialNumber= obj.getString("serialNumber");
				Map insetMap = new HashMap();
				insetMap.put("out_order_id",orderId);
				insetMap.put("reel_no",serialNumber);
				remoteMapper.deleteTransfer(insetMap);
			}
		}
		return  R.ok();
	}

	@DSTransactional
	public R submitOtherOut(@RequestBody JSONObject jsonParam){
		int orderId = jsonParam.getInteger("orderId");
		remoteMapper.updateStockStaus(orderId);
		remoteMapper.updateWmsOrderStatus(orderId);
		return  R.ok();
	}

	@DSTransactional
	public R submitReplaceCode(@RequestBody JSONObject jsonParam){
		String oldSerialNumber = jsonParam.getString("oldSerialNumber");

		WmsStockEntity oldQuery = new WmsStockEntity();
		oldQuery.setReelNo(oldSerialNumber);
		oldQuery.setStatus(1);
		QueryWrapper<WmsStockEntity> oldSwrapper = Wrappers.query(oldQuery);
		List<WmsStockEntity> stockEntityList= stockMapper.selectList(oldSwrapper);
		if(null == stockEntityList || stockEntityList.size() <=0){
			return R.failed("旧条码："+oldSerialNumber +"未做入库操作");
		}

		String newSerialNumber = jsonParam.getString("newSerialNumber");

		WmsStockEntity newQuery = new WmsStockEntity();
		newQuery.setReelNo(newSerialNumber);
		QueryWrapper<WmsStockEntity> newSwrapper = Wrappers.query(newQuery);
		List<WmsStockEntity> newList= stockMapper.selectList(newSwrapper);
		if(null != newList && newList.size() >0){
			return R.failed("新条码："+newSerialNumber +"已使用");
		}
		WmsStockEntity entity  = stockEntityList.get(0);
		entity.setReelNo(newSerialNumber);
		stockMapper.updateById(entity);
		return  R.ok();
	}


	public R queryPartNumber(@RequestBody JSONObject jsonParam){
		int partId = jsonParam.getInteger("partId");
		int warehouserId = jsonParam.getInteger("warehouserId");
		Map map = new HashMap();
		map.put("partId",partId);
		map.put("warehouserId",warehouserId);
		return  R.ok(remoteMapper.queryPartNumber(map));
	}




	public static void main(String args []){
		int i = 1;
		long l = 0l;
		if(i>=l){
			System.out.print("111");
		}else{
			System.out.print("2222");
		}
	}
}
