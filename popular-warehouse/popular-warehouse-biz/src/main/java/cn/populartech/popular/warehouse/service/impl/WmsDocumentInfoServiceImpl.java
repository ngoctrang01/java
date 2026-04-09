package cn.populartech.popular.warehouse.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.VO.WmsDocumentInfoVo;
import cn.populartech.popular.warehouse.entity.WmsDocumentDetailEntity;
import cn.populartech.popular.warehouse.entity.WmsDocumentInfoEntity;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.mapper.WmsDocumentDetailMapper;
import cn.populartech.popular.warehouse.mapper.WmsDocumentInfoMapper;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseMapper;
import cn.populartech.popular.warehouse.service.WmsDocumentInfoService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 单据管理
 *
 * @author popular
 * @date 2025-02-23 17:46:59
 */
@Service
public class WmsDocumentInfoServiceImpl extends ServiceImpl<WmsDocumentInfoMapper, WmsDocumentInfoEntity> implements WmsDocumentInfoService {
	@Autowired
	private WmsDocumentDetailMapper documentDetailMapper;
	@Autowired
	private WmsWarehouseMapper wmsWarehouseMapper;
	@Override
	public IPage getWmsDocumentInfoPage(Page page, WmsDocumentInfoEntity wmsDocumentInfo) {
		Map paramMap = new HashMap();
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("documentNo",wmsDocumentInfo.getDocumentNo());
		paramMap.put("documentType",wmsDocumentInfo.getDocumentType());
		paramMap.put("year",wmsDocumentInfo.getYear());
		paramMap.put("month",wmsDocumentInfo.getMonth());
		paramMap.put("closeFlag",wmsDocumentInfo.getCloseFlag());
		paramMap.put("vendorId",wmsDocumentInfo.getVendorId());
		paramMap.put("purchCode",wmsDocumentInfo.getPurchCode());
		paramMap.put("tenantId",user.getTenantId().intValue());
		paramMap.put("creator",wmsDocumentInfo.getCreator());
		paramMap.put("customerId",wmsDocumentInfo.getCustomerId());
		paramMap.put("documentData",wmsDocumentInfo.getDocumentData());
		return baseMapper.getWmsDocumentInfoPage(page,paramMap);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public R importDocument(List<WmsDocumentInfoVo> excelVOList, BindingResult bindingResult,String documentType) throws Exception {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();

		PopularUser user = SecurityUtils.getUser();
		Map<String,List<WmsDocumentInfoVo>> voMap = new HashMap();
		for (WmsDocumentInfoVo excel : excelVOList) {
			String documentNo = excel.getDocumentNo();
			if(voMap.containsKey(documentNo)){
				((List)voMap.get(documentNo)).add(excel);
			}else{
				List list = new ArrayList();
				list.add(excel);
				voMap.put(documentNo,list);
			}
		}
		// 执行数据插入操作 组装 UserDto
		for (String key : voMap.keySet()) {
			WmsDocumentInfoEntity queryModel = new WmsDocumentInfoEntity();
			queryModel.setDocumentNo(key);
			QueryWrapper<WmsDocumentInfoEntity> nameWrapper = Wrappers.query(queryModel);
			List<WmsDocumentInfoEntity> documetList= baseMapper.selectList(nameWrapper);
			if(CollUtil.isNotEmpty(documetList)){
				throw new Exception("单据号："+key+"已经导入系统！！");
			}
			List<WmsDocumentInfoVo> list = voMap.get(key);

			WmsDocumentInfoEntity documentInfoEntity = new WmsDocumentInfoEntity();
			documentInfoEntity.setDocumentNo(list.get(0).getDocumentNo());
			documentInfoEntity.setDocumentType(documentType);
			//documentInfoEntity.set
			documentInfoEntity.setLogisticsMethod(list.get(0).getLogisticsMethod());
			documentInfoEntity.setYear(list.get(0).getYear());
			documentInfoEntity.setMonth(list.get(0).getMonth());
			documentInfoEntity.setDescription(list.get(0).getDescription());
			documentInfoEntity.setDocumentData(list.get(0).getDocumentData());
			if("1".equals(documentType)){
				Map vendorMap = new HashMap();
				vendorMap.put("vendorCode",list.get(0).getVendorCode());
				vendorMap.put("tenantId",user.getTenantId().intValue());
				List<Map> vendorList = baseMapper.getVendorByCode(vendorMap);
				if(CollUtil.isNotEmpty(vendorList)){
					documentInfoEntity.setVendorId((int)vendorList.get(0).get("vendor_id"));
				}
			}else{
				//customerCode
				Map vendorMap = new HashMap();
				vendorMap.put("customerCode",list.get(0).getCustomerCode());
				vendorMap.put("tenantId",user.getTenantId().intValue());
				List<Map> custList = baseMapper.getCustomerByCode(vendorMap);
				if(CollUtil.isNotEmpty(custList)){
					documentInfoEntity.setCustomerId((int)custList.get(0).get("customer_id"));
				}
			}
			documentInfoEntity.setPurchCode(list.get(0).getDeptName());
			documentInfoEntity.setSalespersonName(list.get(0).getSalespersonName());
			documentInfoEntity.setCreator(list.get(0).getCreator());
			documentInfoEntity.setDeliveryDate(list.get(0).getDeliveryDate());
			documentInfoEntity.setDeliveryPlace(list.get(0).getDeliveryPlace());
			documentInfoEntity.setCloseFlag("0");
			documentInfoEntity.setCreateUser(user.getId().intValue());
			documentInfoEntity.setCreateTime(LocalDateTime.now());
			documentInfoEntity.setTenantId(user.getTenantId().intValue());
			documentInfoEntity.setDeliveryNumber(list.get(0).getDeliveryNumber());
			documentInfoEntity.setStockType(list.get(0).getStockType());
			baseMapper.insert(documentInfoEntity);
			for (WmsDocumentInfoVo excel : list) {
				//写detail表
				WmsDocumentDetailEntity detailEntity = new WmsDocumentDetailEntity();
				detailEntity.setDocumentId(documentInfoEntity.getId());
				Map vendorMap = new HashMap();
				vendorMap.put("partCode",excel.getPartCode());
				vendorMap.put("tenantId",user.getTenantId().intValue());
				List<Map> partList = baseMapper.getPartByCode(vendorMap);
				if(CollUtil.isNotEmpty(partList)){
					detailEntity.setPartId((int)partList.get(0).get("part_id"));
				}else{
					throw new  Exception("商品代码："+excel.getPartCode()+"未维护到系统料号中，请核准！！");
				}
				detailEntity.setNotes(excel.getNotes());
				detailEntity.setNumber(excel.getNumber());
				detailEntity.setUnit(excel.getUnit());
				detailEntity.setFreeItem5(excel.getFreeItem5());
				detailEntity.setFreeItem6(excel.getFreeItem6());
				String channel = excel.getDaptCode();
				WmsWarehouse warehouse = new WmsWarehouse();
				warehouse.setWarehouseName(channel);
				QueryWrapper<WmsWarehouse> wareWrapper = Wrappers.query(warehouse);
				List<WmsWarehouse> wareList= wmsWarehouseMapper.selectList(wareWrapper);
				if(CollUtil.isNotEmpty(wareList)){
					detailEntity.setChannelCode(String.valueOf(wareList.get(0).getWarehouseId())  );
				}else{
					throw  new  Exception("库位："+excel.getDaptCode()+"未维护到系统料号中，请核准！！");
				}
				detailEntity.setTenantId(user.getTenantId().intValue());
				detailEntity.setUpdateTime(LocalDateTime.now());
				detailEntity.setCreateId(user.getId().intValue());
				if("2".equals(documentType)) {
					Map parMap = new HashMap();
					parMap.put("warehouseId",detailEntity.getChannelCode());
					parMap.put("partId",detailEntity.getPartId());
					List<Map> nuberList = baseMapper.getPartNumberByCode(parMap);
					if(null ==nuberList ||nuberList.size()==0){
						throw  new  Exception("库位："+excel.getDaptCode()+"中商品"+excel.getPartCode()+"库存不足！");
					}else {
						long num= (long)nuberList.get(0).get("num");
						long outQty =0;
						if(null != nuberList.get(0).get("outQty")){
							 outQty=((BigDecimal)nuberList.get(0).get("outQty")).longValue();
						}
						if((outQty+detailEntity.getNumber())>num){
							throw  new  Exception("库位："+excel.getDaptCode()+"中商品"+excel.getPartCode()+"库存不足！");
						}
					}
				}
				documentDetailMapper.insert(detailEntity);
			}

		}

		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		return R.ok();
	}
}