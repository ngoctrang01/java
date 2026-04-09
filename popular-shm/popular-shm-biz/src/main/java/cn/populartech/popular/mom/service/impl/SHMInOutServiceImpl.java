package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.InOutDto;
import cn.populartech.popular.mom.dto.WmsInputDetailDto;
import cn.populartech.popular.mom.dto.WmsOrderInputDto;
import cn.populartech.popular.mom.entity.OrderRcStatusEntity;
import cn.populartech.popular.mom.mapper.OrderRcStatusMapper;
import cn.populartech.popular.mom.service.SHMInOutService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class SHMInOutServiceImpl implements SHMInOutService {

    @Autowired
    private OrderRcStatusMapper orderRcStatusMapper;

    @Override
    @Transactional
    public R createInOrder(InOutDto inOutDto) {
        OrderRcStatusEntity where = new OrderRcStatusEntity();
        where.setShiftId(Long.parseLong(inOutDto.getShiftId()));
        where.setEffectiveDate(inOutDto.getEffectiveDate());
        where .setMachineId(Long.parseLong(inOutDto.getMachineId()));
        where.setStatus("1");
        QueryWrapper<OrderRcStatusEntity> queryWrapper = Wrappers.query(where);
        String workOrder = inOutDto.getMachineCode()+inOutDto.getShiftCode()+inOutDto.getEffectiveDate();
        List<OrderRcStatusEntity> statusEntityList = orderRcStatusMapper.selectList(queryWrapper);
        PopularUser user = SecurityUtils.getUser();
        List<Map> serialNumberList = new ArrayList<>();
        if(null != statusEntityList && !statusEntityList.isEmpty()) {
            long shapeId = statusEntityList.get(0).getShapeId();
            long colorId = statusEntityList.get(0).getColorId();
            Map<Long,List<OrderRcStatusEntity>> sizeMap = new HashMap();
            for(OrderRcStatusEntity statusEntity : statusEntityList) {
                long sizeId = statusEntity.getSizeId();
                if(sizeMap.containsKey(sizeId)) {
                    sizeMap.get(sizeId).add(statusEntity);
                    Map serMap = new HashMap();
                    serMap.put("serialNumber", statusEntity.getSerialNumber());
                    serialNumberList.add(serMap);
                }else{
                    Map serMap = new HashMap();
                    serMap.put("serialNumber", statusEntity.getSerialNumber());
                    serialNumberList.add(serMap);
                    List<OrderRcStatusEntity> newSizeList = new ArrayList();
                    newSizeList.add(statusEntity);
                    sizeMap.put(sizeId,newSizeList);
                }
            }
            //根据订单查询入库单 有在里面加 没有新建
          List<Map> inputOrder =  orderRcStatusMapper.getWmsInputOrderByWorkOrder(workOrder);
            String inputOrderNo = "";
            if(null == inputOrder || inputOrder.size()==0) {
                inputOrderNo =workOrder+"_"+"001";
            }else{
                inputOrderNo =workOrder+"_00"+(inputOrder.size()+1);
            }
            WmsOrderInputDto wmsOrderInputDto = new WmsOrderInputDto();
            wmsOrderInputDto.setInputOrderNo(inputOrderNo);
            wmsOrderInputDto.setCreateBy(user.getUsername());
            wmsOrderInputDto.setWorkOrder(workOrder);
            wmsOrderInputDto.setCreateTime(LocalDateTime.now());
            wmsOrderInputDto.setTenantId(user.getTenantId());
            wmsOrderInputDto.setDeptId(user.getDeptId());
            wmsOrderInputDto.setStatus("0");
            wmsOrderInputDto.setEnabled("Y");
            orderRcStatusMapper.insertInputOrder(wmsOrderInputDto);
            for(Long key : sizeMap.keySet()) {
                WmsInputDetailDto detailDto = new WmsInputDetailDto();
                detailDto.setInputOrderNo(inputOrderNo);
                detailDto.setInputId(wmsOrderInputDto.getInputId());
                detailDto.setCreateTime(LocalDateTime.now());
                detailDto.setShapeId(shapeId);
                detailDto.setColorId(colorId);
                detailDto.setSizeId(key);
                detailDto.setCreateBy(user.getUsername());
                detailDto.setTenantId(user.getTenantId());
                detailDto.setDeptId(user.getDeptId());
                detailDto.setEnabled("Y");
                detailDto.setStatus("0");
                List<OrderRcStatusEntity> rcList = sizeMap.get(key);
                int qty = 0;
                for(OrderRcStatusEntity rcStatusEntity : rcList) {
                    qty = qty + rcStatusEntity.getPackageQty();
                }
                detailDto.setInputQty(qty);
                orderRcStatusMapper.insertOrderDetail(detailDto);
            }

        }
        if(null != serialNumberList&& serialNumberList.size()>0){
            orderRcStatusMapper.updateRcStatus(serialNumberList,"2");
        }
        return R.ok();
    }
}
