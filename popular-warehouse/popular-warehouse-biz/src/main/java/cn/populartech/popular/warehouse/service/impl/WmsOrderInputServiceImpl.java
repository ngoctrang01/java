package cn.populartech.popular.warehouse.service.impl;

import cn.hutool.core.date.DateTime;
import cn.populartech.popular.common.core.exception.BusinessException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.api.feign.ShmRemoteService;
import cn.populartech.popular.warehouse.dto.WmsInputDetailPageResp;
import cn.populartech.popular.warehouse.dto.WmsInputDetailScanReq;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.*;
import cn.populartech.popular.warehouse.service.ShmStockLogService;
import cn.populartech.popular.warehouse.service.ShmStockService;
import cn.populartech.popular.warehouse.service.WmsInputDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.warehouse.service.WmsOrderInputService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 原材料入库表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Service
public class WmsOrderInputServiceImpl extends ServiceImpl<WmsOrderInputMapper, WmsOrderInputEntity> implements WmsOrderInputService {

	@Resource
	private WmsOrderInputHtMapper wmsOrderInputHtMapper;
	@Resource
	private WmsInputDetailHtMapper wmsInputDetailHtMapper;
	@Autowired
	private ShmStockService shmStockService;
	@Autowired
	private ShmStockLogService shmStockLogService;
	@Autowired
	private ShmRemoteService shmRemoteService;
	@Autowired
	private WmsInputDetailService wmsInputDetailService;

	@Override
	public void saveHtById(Integer warehouseId) {
		WmsOrderInputEntity wmsOrderInputEntity = getById(warehouseId);
		WmsOrderInputHt wmsOrderInputHt = new WmsOrderInputHt();
		BeanUtils.copyProperties(wmsOrderInputEntity, wmsOrderInputHt);
		wmsOrderInputHt.setOperation("delete");
		wmsOrderInputHtMapper.insert(wmsOrderInputHt);
	}

	@Override
	public List<Map<String, Object>> pullDownInfo() {
		return baseMapper.selectAll();
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public void handleInput(OrderRcStatusEntity orderRcStatusEntity, WmsInputDetailScanReq wmsInputDetailScanReq) {
		WmsOrderInputEntity wmsOrderInput = getById(wmsInputDetailScanReq.getInputId());
		if (!Objects.equals(wmsOrderInput.getWorkOrder(), orderRcStatusEntity.getWorkOrder())){
			throw new BusinessException("派单工号不一致");
		}
		Integer packageQty = orderRcStatusEntity.getPackageQty();
		int ifEffective=0;
		List<WmsInputDetailPageResp> inputDetailLists = wmsInputDetailService.getDetailByInputId(wmsInputDetailScanReq.getInputId());
		for (WmsInputDetailPageResp inputDetail : inputDetailLists) {
			if (!Objects.equals(inputDetail.getColorId(), orderRcStatusEntity.getColorId())
					|| !Objects.equals(inputDetail.getSizeId(), orderRcStatusEntity.getSizeId())
					|| !Objects.equals(inputDetail.getShapeId(), orderRcStatusEntity.getShapeId())) {
				continue;
			}
			ifEffective++;
			Integer inputQty = inputDetail.getInputQty() - inputDetail.getScanNum();
			if (inputQty==0){
				continue;
			}
			WmsInputDetail wmsInputDetail = new WmsInputDetail();
			wmsInputDetail.setInputDetailId(inputDetail.getInputDetailId());
			if (packageQty > inputQty) {
				packageQty -= inputQty;
				wmsInputDetail.setScanNum(inputDetail.getInputQty());
				wmsInputDetailService.updateById(wmsInputDetail);
				WmsInputDetailHt wmsInputDetailHt = new WmsInputDetailHt();
				BeanUtils.copyProperties(inputDetail, wmsInputDetailHt);
				wmsInputDetailHt.setOperation("update");
				wmsInputDetailHtMapper.insert(wmsInputDetailHt);
				orderBaseDetailInput(inputQty);
			} else {
				wmsInputDetail.setScanNum(inputDetail.getScanNum()+packageQty);
				wmsInputDetailService.updateById(wmsInputDetail);
				WmsInputDetailHt wmsInputDetailHt = new WmsInputDetailHt();
				BeanUtils.copyProperties(inputDetail, wmsInputDetailHt);
				wmsInputDetailHt.setOperation("update");
				wmsInputDetailHtMapper.insert(wmsInputDetailHt);
				orderBaseDetailInput(packageQty);
				packageQty = 0;
				break;
			}
		}
		if (packageQty > 0) {
			throw new BusinessException("扫描数量大于入库数量");
		}
		if (ifEffective==0){
			throw new BusinessException("扫描条码与入库条码数据不一致");
		}
		WmsStock wmsStock = new WmsStock();
		BeanUtils.copyProperties(orderRcStatusEntity, wmsStock);
		PopularUser user = SecurityUtils.getUser();
		wmsStock.setStatus("0");
		wmsStock.setWarehouseId(wmsInputDetailScanReq.getWarehouseId());
		wmsStock.setLocationId(wmsInputDetailScanReq.getLocationId());
		wmsStock.setCartonNo(orderRcStatusEntity.getSerialNumber());//条码
		wmsStock.setOrderNo(wmsOrderInput.getInputOrderNo());//入库单
		wmsStock.setQty(orderRcStatusEntity.getPackageQty());
		wmsStock.setCreateBy(user.getNickname());
		wmsStock.setCreateTime(LocalDateTime.now());
		wmsStock.setUpdateBy(null);
		wmsStock.setUpdateTime(null);
		wmsStock.setDeptId(user.getDeptId());
		wmsStock.setTenantId(user.getTenantId());
		shmStockService.save(wmsStock);
		WmsStockLog shmStockLog = new WmsStockLog();
		BeanUtils.copyProperties(wmsStock, shmStockLog);
		shmStockLog.setOperation("IN");
		shmStockLogService.save(shmStockLog);
	}

	public void orderBaseDetailInput(int inputQty){
		PopularUser user = SecurityUtils.getUser();
		R<List<OrderBaseDetailEntity>> orderBaseNotYet = shmRemoteService.getOrderBaseNotYet();
		for (OrderBaseDetailEntity orderBaseDetail : orderBaseNotYet.getData()) {
			int number = orderBaseDetail.getQty() - orderBaseDetail.getInStockQty();
			if(inputQty>0){
				OrderInStockLog orderInStockLog = new OrderInStockLog();
				orderInStockLog.setOrderId(orderBaseDetail.getOrderId());
				orderInStockLog.setDetailId(orderBaseDetail.getDetailId());
				orderInStockLog.setInstockTime(DateTime.now().toString("yyyy-MM-dd"));
				orderInStockLog.setCreateBy(user.getNickname());
				orderInStockLog.setCreateTime(LocalDateTime.now());
				orderInStockLog.setDeptId(user.getDeptId());
				orderInStockLog.setTenantId(user.getTenantId());
				if (number>=inputQty){
					orderBaseDetail.setInStockQty(orderBaseDetail.getInStockQty()+inputQty);
					shmRemoteService.updateOrderBaseDetailById(orderBaseDetail);
					orderInStockLog.setInstcokQty(inputQty);
					inputQty = 0;
				}else {
					orderBaseDetail.setInStockQty(orderBaseDetail.getQty());
					shmRemoteService.updateOrderBaseDetailById(orderBaseDetail);
					orderInStockLog.setInstcokQty(number);
					inputQty -= number;
				}
				shmRemoteService.saveInStockLog(orderInStockLog);
			}else {
				break;
			}
		}
	}

	@Override
	public void submit(Long inputId) {
		PopularUser user = SecurityUtils.getUser();
		WmsOrderInputEntity wmsOrderInputEntity = getById(inputId);
		wmsOrderInputEntity.setStatus("1");
		wmsOrderInputEntity.setUpdateBy(user.getNickname());
		updateById(wmsOrderInputEntity);
		WmsOrderInputHt wmsOrderInputHt = new WmsOrderInputHt();
		BeanUtils.copyProperties(wmsOrderInputEntity, wmsOrderInputHt);
		wmsOrderInputHt.setOperation("update");
		wmsOrderInputHtMapper.insert(wmsOrderInputHt);
		List<WmsStock> wmsStocks = shmStockService.lambdaQuery()
				.eq(WmsStock::getOrderNo, wmsOrderInputEntity.getInputOrderNo())
				.list();
		wmsStocks.forEach(wmsStock -> {
			wmsStock.setStatus("1");
			shmStockService.updateById(wmsStock);
			WmsStockLog wmsStockLog = new WmsStockLog();
			BeanUtils.copyProperties(wmsStock, wmsStockLog);
			wmsStockLog.setInstockTime(LocalDateTime.now());
			wmsStockLog.setOperation("IN");
			shmStockLogService.save(wmsStockLog);
		});
	}
}