package cn.populartech.popular.warehouse.service.impl;

import cn.populartech.popular.common.core.exception.BusinessException;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.warehouse.api.feign.ShmRemoteService;
import cn.populartech.popular.warehouse.entity.*;
import cn.populartech.popular.warehouse.mapper.*;
import cn.populartech.popular.warehouse.service.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * 原材料出库表
 *
 * @author pig
 * @date 2023-10-05 17:24:53
 */
@Service
public class WmsOrderOutServiceImpl extends ServiceImpl<WmsOrderOutMapper, WmsOrderOut> implements WmsOrderOutService {

	@Resource
	private WmsOrderOutHtMapper wmsOrderOutHtMapper;
	@Autowired
	private WmsOutDetailService wmsOutDetailService;
	@Resource
	private WmsOutDetailHtMapper wmsOutDetailHtMapper;
	@Autowired
	private OutOrderScanInfoService outOrderScanInfoService;
	@Autowired
	private ShmRemoteService shmRemoteService;
	@Autowired
	private ShmStockService shmStockService;
	@Autowired
	private ShmStockLogService shmStockLogService;
	@Override
	public void saveHtById(Integer warehouseId) {
		WmsOrderOut wmsOrderOut = getById(warehouseId);
		WmsOrderOutHt wmsOrderOutHt = new WmsOrderOutHt();
		BeanUtils.copyProperties(wmsOrderOut,wmsOrderOutHt);
		wmsOrderOutHt.setOperation("delete");
		wmsOrderOutHtMapper.insert(wmsOrderOutHt);
	}

	@Override
	public List<Map<String, Object>> pullDownInfo() {
		return baseMapper.selectAll();
	}
	@Transactional(rollbackFor = Exception.class)
	@Override
	public void submit() {
		PopularUser user = SecurityUtils.getUser();
		//查出临时表数据
		List<OutOrderScanInfo> outOrderScanInfos = outOrderScanInfoService.lambdaQuery()
				.eq(OutOrderScanInfo::getCreateBy, user.getNickname())
				.list();
		if (outOrderScanInfos==null || outOrderScanInfos.size()==0){
			throw new BusinessException("请先扫描条码添加再出库");
		}
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
//		String formattedDate = currentDate.format(formatter);
		WmsOrderOut wmsOrderOut = new WmsOrderOut();
		wmsOrderOut.setStatus("1");
		long orderCount = baseMapper.getOnthatDayCount();
		wmsOrderOut.setOutOrderNo("OUT"+currentDate.format(formatter)+ String.format("%03d", orderCount + 1));
		wmsOrderOut.setTenantId(user.getTenantId());
		wmsOrderOut.setCreateBy(user.getNickname());
		wmsOrderOut.setDeptId(user.getDeptId());
		baseMapper.insert(wmsOrderOut);
		WmsOrderOutHt wmsOrderOutHt = new WmsOrderOutHt();
		BeanUtils.copyProperties(wmsOrderOut,wmsOrderOutHt);
		wmsOrderOutHt.setOperation("add");
		wmsOrderOutHtMapper.insert(wmsOrderOutHt);
		//修改临时表状态
		//创建出库单详情
		for (OutOrderScanInfo outOrderScanInfo : outOrderScanInfos) {
			OrderRcStatusEntity orderRcStatusEntity = shmRemoteService.getInfoBySerialNumber(outOrderScanInfo.getCartonNo());
			if (orderRcStatusEntity!=null){
				//库存
				WmsStock wmsStock = new WmsStock();
				BeanUtils.copyProperties(orderRcStatusEntity, wmsStock);
				wmsStock.setStatus("3");
//				wmsStock.setWarehouseId(wmsInputDetailScanReq.getWarehouseId());
//				wmsStock.setLocationId(wmsInputDetailScanReq.getLocationId());
				wmsStock.setCartonNo(orderRcStatusEntity.getSerialNumber());//条码
				wmsStock.setOrderNo(wmsOrderOut.getOutOrderNo());//入库单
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
				shmStockLog.setOperation("OUT");
				shmStockLogService.save(shmStockLog);
				//出库详情
				WmsOutDetail wmsOutDetail = new WmsOutDetail();
				BeanUtils.copyProperties(orderRcStatusEntity, wmsOutDetail);
				wmsOutDetail.setOutId(wmsOrderOut.getOutId());
				wmsOutDetail.setOutQty(orderRcStatusEntity.getPackageQty());
				wmsOutDetail.setOutOrderNo(wmsOrderOut.getOutOrderNo());
				wmsOutDetail.setScanNum(orderRcStatusEntity.getPackageQty());
				wmsOutDetail.setTenantId(user.getTenantId());
				wmsOutDetail.setCreateBy(user.getNickname());
				wmsOutDetail.setCreateTime(LocalDateTime.now());
				wmsOutDetail.setUpdateBy(null);
				wmsOutDetail.setUpdateTime(null);
				wmsOutDetail.setDeptId(user.getDeptId());
				wmsOutDetailService.save(wmsOutDetail);
				WmsOutDetailHt wmsOutDetailHt = new WmsOutDetailHt();
				BeanUtils.copyProperties(wmsOutDetail, wmsOutDetailHt);
				wmsOutDetailHt.setOperation("add");
				wmsOutDetailHtMapper.insert(wmsOutDetailHt);
				//临时表状态修改
				outOrderScanInfo.setStatus("2");
				outOrderScanInfo.setOutId(wmsOrderOut.getOutId());
				outOrderScanInfoService.updateById(outOrderScanInfo);
			}
		}
	}
}