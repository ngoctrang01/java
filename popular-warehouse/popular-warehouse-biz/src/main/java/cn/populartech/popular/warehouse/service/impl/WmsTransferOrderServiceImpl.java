package cn.populartech.popular.warehouse.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.VO.TransferOrderVo;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderEntity;
import cn.populartech.popular.warehouse.entity.WmsTransferOrderdetailEntity;
import cn.populartech.popular.warehouse.entity.WmsWarehouse;
import cn.populartech.popular.warehouse.mapper.WmsDocumentInfoMapper;
import cn.populartech.popular.warehouse.mapper.WmsTransferOrderMapper;
import cn.populartech.popular.warehouse.mapper.WmsTransferOrderdetailMapper;
import cn.populartech.popular.warehouse.mapper.WmsWarehouseMapper;
import cn.populartech.popular.warehouse.service.WmsTransferOrderService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 调拨单
 *
 * @author popular
 * @date 2025-03-14 16:28:55
 */
@Service
public class WmsTransferOrderServiceImpl extends ServiceImpl<WmsTransferOrderMapper, WmsTransferOrderEntity> implements WmsTransferOrderService {
	@Autowired
	private WmsDocumentInfoMapper documentInfoMapper;

	@Autowired
	private WmsWarehouseMapper wmsWarehouseMapper;

	@Autowired
	private WmsTransferOrderdetailMapper orderdetailMapper;

	@Override
	public IPage getWmsTransferOrderPage(Page page, WmsTransferOrderEntity wmsDocumentInfo) {
		Map paramMap = new HashMap();
		PopularUser user = SecurityUtils.getUser();
		paramMap.put("transferNo",wmsDocumentInfo.getTransferNo());
		paramMap.put("status",wmsDocumentInfo.getStatus());
		paramMap.put("tenantId",user.getTenantId().intValue());
		return baseMapper.getWmsTransferOrderPage(page,paramMap);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public R importTrans(List<TransferOrderVo> excelVOList, BindingResult bindingResult) throws Exception {
		// 通用校验获取失败的数据
		List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();

		PopularUser user = SecurityUtils.getUser();
		Map<String,List<TransferOrderVo>> voMap = new HashMap();
		for (TransferOrderVo excel : excelVOList) {
			String transferNo = excel.getTransferNo();
			if(voMap.containsKey(transferNo)){
				((List)voMap.get(transferNo)).add(excel);
			}else{
				List list = new ArrayList();
				list.add(excel);
				voMap.put(transferNo,list);
			}
		}
		// 执行数据插入操作 组装 UserDto
		for (String key : voMap.keySet()) {
			WmsTransferOrderEntity queryModel = new WmsTransferOrderEntity();
			queryModel.setTransferNo(key);
			QueryWrapper<WmsTransferOrderEntity> nameWrapper = Wrappers.query(queryModel);
			List<WmsTransferOrderEntity> documetList= baseMapper.selectList(nameWrapper);
			if(CollUtil.isNotEmpty(documetList)){
				throw new Exception("单据号："+key+"已经导入系统！！");
			}
			List<TransferOrderVo> list = voMap.get(key);

			WmsTransferOrderEntity orderEntity = new WmsTransferOrderEntity();
			orderEntity.setTransferNo(list.get(0).getTransferNo());
			orderEntity.setExamineUser(list.get(0).getExamineUser());
			orderEntity.setTransferDate(list.get(0).getTransferDate());
			orderEntity.setCreateTime(LocalDateTime.now());
			orderEntity.setStatus("0");
			orderEntity.setTenantId(user.getTenantId().intValue());
			orderEntity.setCreateUser(user.getId().intValue());
			baseMapper.insert(orderEntity);
			for (TransferOrderVo excel : list) {
				//写detail表
				WmsTransferOrderdetailEntity detailEntity = new WmsTransferOrderdetailEntity();
				detailEntity.setTransferId(orderEntity.getId());
				Map vendorMap = new HashMap();
				vendorMap.put("partCode",excel.getPartCode());
				vendorMap.put("tenantId",user.getTenantId().intValue());
				List<Map> partList = documentInfoMapper.getPartByCode(vendorMap);

				if(CollUtil.isNotEmpty(partList)){
					detailEntity.setPartId((int)partList.get(0).get("part_id"));
				}else{
					throw new Exception("商品代码："+excel.getPartCode()+"未维护到系统料号中，请核准！！");
				}
				detailEntity.setDescription(excel.getDescription());
				detailEntity.setNum(excel.getNumber());

				String channel = excel.getInName();
				WmsWarehouse warehouse = new WmsWarehouse();
				warehouse.setWarehouseName(channel);
				QueryWrapper<WmsWarehouse> wareWrapper = Wrappers.query(warehouse);
				List<WmsWarehouse> wareList= wmsWarehouseMapper.selectList(wareWrapper);
				if(CollUtil.isNotEmpty(wareList)){
					detailEntity.setInChannal(wareList.get(0).getWarehouseId());
				}else{
					throw  new Exception("库位："+channel+"未维护到系统料号中，请核准！！");
				}
				String outName = excel.getOutName();
				warehouse.setWarehouseName(outName);
				List<WmsWarehouse> wareList1= wmsWarehouseMapper.selectList(wareWrapper);
				if(CollUtil.isNotEmpty(wareList1)){
					detailEntity.setOutChannal(wareList1.get(0).getWarehouseId());
				}else{
					throw new Exception("库位："+outName+"未维护到系统料号中，请核准！！");
				}
				detailEntity.setTenantId(user.getTenantId().intValue());
				detailEntity.setUpdateTime(LocalDateTime.now());
				orderdetailMapper.insert(detailEntity);
			}
		}

		if (CollUtil.isNotEmpty(errorMessageList)) {
			return R.failed(errorMessageList);
		}
		return R.ok();
	}
}