package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.OrderBaseDto;
import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.OrderBaseInfoMapper;
import cn.populartech.popular.mom.mapper.OrderWorkDetailHtMapper;
import cn.populartech.popular.mom.mapper.OrderWorkDetailMapper;
import cn.populartech.popular.mom.service.*;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.mapper.OrderWorkInfoMapper;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 工单记录表
 *
 * @author popular
 * @date 2025-12-22 16:17:34
 */
@Service
public class OrderWorkInfoServiceImpl extends ServiceImpl<OrderWorkInfoMapper, OrderWorkInfoEntity> implements OrderWorkInfoService {

    @Autowired
    private OrderWorkInfoHtService htService;
    @Autowired
    private OrderWorkDetailMapper detailMapper;
    @Autowired
    private OrderWorkDetailHtMapper detailHtMapper;
    @Autowired
    private OrderWorkDetailService detailService;
    @Autowired
    private OrderWorkDetailHtService detailHtService;
    @Autowired
    private OrderWorkDefferentService defferentService;
    @Autowired
    private OrderBaseInfoMapper baseInfoMapper;
    @Autowired
    private OrderBaseInfoMapper orderBaseInfoMapper;


    @Override
    @Transactional
    public R saveInfo(OrderWorkDto orderWorkInfo) {
        PopularUser user = SecurityUtils.getUser();
        OrderWorkInfoEntity queryModel = new OrderWorkInfoEntity();
        String workOrder = createWorkOrder(orderWorkInfo.getMachineId());
        queryModel.setWorkOrder(workOrder);
        queryModel.setWorkId(null);
        queryModel.setTenantId(user.getTenantId());
        QueryWrapper<OrderWorkInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderWorkInfoEntity> list = this.list(nameWrapper);
        if(null != list && list.size()>0){
            Map map = I18Utils.getMessageI18Info("exception_code_002");
            return R.failed(map);
        }
        orderWorkInfo.setWorkOrder(workOrder);
        orderWorkInfo.setWorkId(null);
        orderWorkInfo.setTenantId(user.getTenantId());
        orderWorkInfo.setDeptId(user.getDeptId());
        orderWorkInfo.setCreateBy(user.getUsername());
        orderWorkInfo.setCreateTime(LocalDateTime.now());
        this.save(orderWorkInfo);
        OrderWorkInfoHtEntity htEntity = new OrderWorkInfoHtEntity();
        BeanUtils.copyProperties(orderWorkInfo,htEntity);
        htEntity.setOperation("ADD");
        analyzeDifferent(orderWorkInfo);
        htService.save(htEntity);
//        List<Map> detailList = orderWorkInfo.getDetailList();
//        addDetail(detailList,orderWorkInfo,user);
        return R.ok();
    }

    @Override
    public Map getOrderWorkDetailByMachine(OrderWorkDto orderWorkDetail) {
        LambdaQueryWrapper<OrderWorkInfoEntity> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(orderWorkDetail.getMachineId()!=null,OrderWorkInfoEntity::getMachineId,orderWorkDetail.getMachineId());
        wrapper.eq(orderWorkDetail.getEffectiveDate()!=null,OrderWorkInfoEntity::getEffectiveDate,orderWorkDetail.getEffectiveDate());
        wrapper.eq(orderWorkDetail.getShiftId()!=null,OrderWorkInfoEntity::getShiftId,orderWorkDetail.getShiftId());
        List<OrderWorkInfoEntity> list = list(wrapper);
        Map returnMap = new HashMap();
        returnMap.put("code","0");
        if(null != list && list.size()>0){
            Map numMap = new HashMap();
            for(OrderWorkInfoEntity orderWorkInfoEntity : list){
                if(orderWorkInfoEntity.getWorkId().longValue() == orderWorkDetail.getWorkId().longValue()){
                    continue;
                }
                LambdaQueryWrapper<OrderWorkDetailEntity> detailWrapper = Wrappers.lambdaQuery();
                detailWrapper.eq(true,OrderWorkDetailEntity::getWorkId,orderWorkInfoEntity.getWorkId());
                List<OrderWorkDetailEntity> detailEntities =detailMapper.selectList(detailWrapper);
                if(null != detailEntities && detailEntities.size()>0){
                    for(OrderWorkDetailEntity detailEntity : detailEntities){
                        int insideNo = detailEntity.getInsideNo();
                        int qty = detailEntity.getQty();
                        int total =  null == numMap.get(insideNo)?qty:(int)numMap.get(insideNo)+qty;
                        numMap.put(insideNo,total);
                    }
                    returnMap.put("numMap",numMap);
                    returnMap.put("code","1");
                }
            }
        }
        return returnMap;
    }

    @Override
    @Transactional
    public R updateInfo(OrderWorkDto orderWorkInfo) {
        PopularUser user = SecurityUtils.getUser();
      //  baseMapper.deleteFromWorkDetail(orderWorkInfo.getWorkId());
       // baseInfoMapper.deleteWorkLog(orderWorkInfo.getWorkId());
       // addDetail(orderWorkInfo.getDetailList(),orderWorkInfo,user);
        updateById(orderWorkInfo);
        return R.ok();
    }


    public void  addDetail(List<Map> detailList,OrderWorkDto orderWorkInfo,PopularUser user){
        if(null != detailList && detailList.size()>0){
            for(Map map : detailList){
                int outerLayerNo =(int)map.get("outerLayerNo");
                List<Map> outerLayerList =(List<Map>)map.get("outerLayerList");
                for(Map detailMap : outerLayerList){
                    if(StringUtils.isEmpty(String.valueOf(detailMap.get("sizeId")))){
                        continue;
                    }
                    if(StringUtils.isEmpty(String.valueOf(detailMap.get("modelId")))){
                        continue;
                    }
                    OrderWorkDetailEntity detailEntity =new OrderWorkDetailEntity();
                    detailEntity.setWorkOrder(orderWorkInfo.getWorkOrder());
                    detailEntity.setWorkId(orderWorkInfo.getWorkId());
                    detailEntity.setTenantId(user.getTenantId());
                    detailEntity.setDeptId(user.getDeptId());
                    detailEntity.setCreateBy(user.getUsername());
                    detailEntity.setCreateTime(LocalDateTime.now());
                    detailEntity.setOuterLayerNo(outerLayerNo);
                    detailEntity.setInsideNo((int)detailMap.get("insideNo"));
                    detailEntity.setQty((int)detailMap.get("qty"));
                    detailEntity.setSizeId(Long.parseLong((String)detailMap.get("sizeId")));
                    detailEntity.setModelId(Long.parseLong((String)detailMap.get("modelId")));
                    detailMapper.insert(detailEntity);
                    OrderWorkDetailHtEntity detailHtEntity = new OrderWorkDetailHtEntity();
                    BeanUtils.copyProperties(detailEntity,detailHtEntity);
                    detailHtEntity.setOperation("ADD");
                    detailHtMapper.insert(detailHtEntity);
                   // List<Map> orderDetailList = (List<Map>)detailMap.get("orderDetailList");
                    baseInfoMapper.updateOrderRelation(orderWorkInfo.getWorkId());
                   List<Map> relList = baseInfoMapper.getOrderWorkLog(orderWorkInfo.getWorkId());
                   if(null != relList && relList.size()>0){
                       for(Map relMap : relList){
                           long detailId = (long) relMap.get("detailId");
                           int updateQty = baseInfoMapper.getWorkNumByDetailId(detailId,"1");
                           //更新order_info_detai的派工数量
                           baseInfoMapper.updateOrderDetailWorkQty(detailId,updateQty);
                       }
                   }
                }
            }
        }

    }


    public void analyzeDifferent(OrderWorkDto orderWorkInfo){
        long machineId = orderWorkInfo.getMachineId();
        List<OrderWorkInfoEntity> entitieList = baseMapper.getLastOrderByMachineId(machineId);
        if(null != entitieList && entitieList.size()>0){
            OrderWorkInfoEntity laseEntity = entitieList.get(0);
            long workId = laseEntity.getWorkId();

            //对比模具
            List<OrderWorkDetailEntity> detailEntityList = baseMapper.getorderDetailByWorkId(workId);
            List<Map> detailList =orderWorkInfo.getDetailList();
            if(null != detailList && detailList.size()>0){
                    for(Map map : detailList){

                        List<Map> outerLayerList =(List<Map>)map.get("outerLayerList");
                        int outerLayNo = (int)map.get("outerLayerNo");
                        for(Map detailMap : outerLayerList){
                            if(StringUtils.isEmpty((String)detailMap.get("sizeId"))){
                                continue;
                            }
                            if(StringUtils.isEmpty((String)detailMap.get("modelId"))){
                                continue;
                            }
                            int insideNo  = (int)detailMap.get("insideNo");
                            OrderWorkDetailEntity copyEntity = null;
                            for(OrderWorkDetailEntity detailEntity : detailEntityList){
                                int detailInSideNo = (int)detailEntity.getInsideNo();
                                if(insideNo ==detailInSideNo){
                                    copyEntity =detailEntity;
                                    break;
                                }
                            }
                            if(null != copyEntity){
                                long modelId = copyEntity.getModelId();
                                long newModelId = Long.parseLong((String)detailMap.get("modelId"));
                                if(modelId != newModelId){
                                    OrderWorkDefferentEntity defferentEntity = new OrderWorkDefferentEntity();
                                    defferentEntity.setClassId(orderWorkInfo.getClassId());
                                    defferentEntity.setShiftId(orderWorkInfo.getShiftId());
                                    defferentEntity.setType("MODEL");
                                    defferentEntity.setNewValue(String.valueOf(newModelId));
                                    defferentEntity.setEffectiveDate(orderWorkInfo.getEffectiveDate());
                                    defferentEntity.setOldValue(String.valueOf(modelId));
                                    defferentEntity.setOldSizeId(Long.parseLong((String)detailMap.get("sizeId")));
                                    defferentEntity.setSizeId(copyEntity.getSizeId());
                                    defferentEntity.setCreateTime(LocalDateTime.now());
                                    defferentEntity.setCreateBy(orderWorkInfo.getCreateBy());
                                    defferentEntity.setWorkId(orderWorkInfo.getWorkId());
                                    defferentEntity.setWorkOrder(orderWorkInfo.getWorkOrder());
                                    defferentEntity.setRemarks(orderWorkInfo.getRemarks());
                                    defferentEntity.setOperation("UPDATE");
                                    defferentEntity.setInsideNo((int)detailMap.get("insideNo"));
                                    defferentEntity.setOuterLayerNo(outerLayNo);
                                    defferentEntity.setShapeId(copyEntity.getShapeId());
                                    defferentEntity.setMachineId(orderWorkInfo.getMachineId());
                                    defferentService.save(defferentEntity);
                                }

                                long colorId = copyEntity.getColorId();
                                long orderColorId = Long.parseLong((String)detailMap.get("colorId"));;

                                if(colorId != orderColorId){
                                    OrderWorkDefferentEntity defferentEntity = new OrderWorkDefferentEntity();
                                    defferentEntity.setClassId(orderWorkInfo.getClassId());
                                    defferentEntity.setShiftId(orderWorkInfo.getShiftId());
                                    defferentEntity.setType("COLOR");
                                    defferentEntity.setNewValue(String.valueOf(colorId));
                                    defferentEntity.setOldValue(String.valueOf(orderColorId));
                                    defferentEntity.setCreateTime(LocalDateTime.now());
                                    defferentEntity.setEffectiveDate(orderWorkInfo.getEffectiveDate());
                                    defferentEntity.setCreateBy(orderWorkInfo.getCreateBy());
                                    defferentEntity.setWorkId(orderWorkInfo.getWorkId());
                                    defferentEntity.setWorkOrder(orderWorkInfo.getWorkOrder());
                                    defferentEntity.setRemarks(orderWorkInfo.getRemarks());
                                    defferentEntity.setShapeId(copyEntity.getShapeId());
                                    defferentEntity.setMachineId(orderWorkInfo.getMachineId());
                                    defferentService.save(defferentEntity);
                                }


                            }else{
                                OrderWorkDefferentEntity defferentEntity = new OrderWorkDefferentEntity();
                                defferentEntity.setClassId(orderWorkInfo.getClassId());
                                defferentEntity.setShiftId(orderWorkInfo.getShiftId());
                                defferentEntity.setType("MODEL");
                                defferentEntity.setNewValue(detailMap.get("modelId").toString());
                                defferentEntity.setOldValue("");
                                defferentEntity.setOldSizeId(Long.parseLong((String)detailMap.get("sizeId")));
                                defferentEntity.setSizeId(Long.parseLong((String)detailMap.get("sizeId")));
                                defferentEntity.setCreateTime(LocalDateTime.now());
                                defferentEntity.setEffectiveDate(orderWorkInfo.getEffectiveDate());
                                defferentEntity.setCreateBy(orderWorkInfo.getCreateBy());
                                defferentEntity.setWorkId(orderWorkInfo.getWorkId());
                                defferentEntity.setWorkOrder(orderWorkInfo.getWorkOrder());
                                defferentEntity.setRemarks(orderWorkInfo.getRemarks());
                                defferentEntity.setOperation("ADD");
                                defferentEntity.setInsideNo((int)detailMap.get("insideNo"));
                                defferentEntity.setOuterLayerNo(outerLayNo);
                                defferentEntity.setShapeId(Long.parseLong(detailMap.get("shapeId").toString()));
                                defferentEntity.setMachineId(orderWorkInfo.getMachineId());
                                defferentService.save(defferentEntity);
                            }

                        }
                }
            }
        }
    }

    @Override
    public List<Map> getShapeColeList(OrderWorkDto orderWorkInfo) {
        return baseMapper.getShapeColeList(orderWorkInfo);
    }

    @Override
    @Transactional
    public R analysisWorkDetail(OrderWorkDto orderWorkDetail) {
        Map map =   getOrderWorkDetailByMachine(orderWorkDetail);
        String code = map.get("code").toString();
        int  rotateQty = orderWorkDetail.getRotateQty();
        int workQty =0;
        int insideNo = orderWorkDetail.getInsideNo();
        if("1".equals(code)){
            Map numMap = (Map)map.get("numMap");
            int alreadyQty =null == numMap.get(insideNo) ?0: (int)numMap.get(insideNo);
            workQty = rotateQty - alreadyQty;
        }else{
            workQty =rotateQty;
        }
        if(workQty <=0){
            Map excepMap = I18Utils.getMessageI18Info("exception_work_001");
            return R.failed(excepMap);
        }
        int num = 0;
        PopularUser user = SecurityUtils.getUser();
        List inserList = new ArrayList();
        List<Map> orderDetailList = orderWorkDetail.getOrderDetailList();
        for(Map orderDetailMap : orderDetailList){
            long orderId = Long.parseLong(orderDetailMap.get("orderId").toString());
            long detailId = Long.parseLong(orderDetailMap.get("detailId").toString());
            Map param = new HashMap();
            param.put("workId", orderWorkDetail.getWorkId());
            param.put("detailId", detailId);
            int qrt3 = baseInfoMapper.getWorkNumByDetailIdAndWorkId(param);
            //int qty2 = baseInfoMapper.getWorkNumByDetailId(detailId,"0");
            int qty2 = null == orderDetailMap.get("workQty") ?0:(int)orderDetailMap.get("workQty");
            int qty = (int)orderDetailMap.get("orderQty")-(qty2 -qrt3);
            if(qty<=0){
                continue;
            }
            Map paramMap = new HashMap();
            if(workQty>qty){
                num=num+qty;
                paramMap.put("qty", qty);
            }else{
                num=num+workQty;
                paramMap.put("qty", workQty);
            }
            paramMap.put("insideNo", insideNo);
            if(null !=orderWorkDetail.getWorkId()) {
                paramMap.put("workId", orderWorkDetail.getWorkId());
            }
            paramMap.put("machineId", orderWorkDetail.getMachineId());
            paramMap.put("shiftId", orderWorkDetail.getShiftId());
            paramMap.put("effectiveDate", orderWorkDetail.getEffectiveDate());
            paramMap.put("status", "1");
            paramMap.put("orderId", orderId);
            paramMap.put("detailId", detailId);
            paramMap.put("createTime", LocalDateTime.now());
            paramMap.put("createBy", user.getUsername());
            paramMap.put("tenantId", user.getTenantId());
            paramMap.put("deptId", user.getDeptId());
            inserList.add(paramMap);
           // baseInfoMapper.insertWorkLog(paramMap);
            workQty =workQty-qty;
            if(workQty<=0){
                break;
            }
        }

        baseInfoMapper.deleteWorkLog(orderWorkDetail);
        baseInfoMapper.insertWorkLog(inserList);

        Map deleMap = new HashMap();
        deleMap.put("work_id", orderWorkDetail.getWorkId());
        deleMap.put("inside_no", orderWorkDetail.getInsideNo());
        detailMapper.deleteByMap(deleMap);
        OrderWorkDetailEntity detailEntity =new OrderWorkDetailEntity();
        detailEntity.setWorkId(orderWorkDetail.getWorkId());
        detailEntity.setTenantId(user.getTenantId());
        detailEntity.setColorId(orderWorkDetail.getColorId());
        detailEntity.setShapeId(orderWorkDetail.getShapeId());
        detailEntity.setDeptId(user.getDeptId());
        detailEntity.setCreateBy(user.getUsername());
        detailEntity.setCreateTime(LocalDateTime.now());
        detailEntity.setOuterLayerNo(orderWorkDetail.getOuterLayerNo());
        detailEntity.setInsideNo(insideNo);
        detailEntity.setQty(num);
        detailEntity.setSizeId(orderWorkDetail.getSizeId());
        detailEntity.setModelId(orderWorkDetail.getModelId());
        detailMapper.insert(detailEntity);
        return R.ok(num);
    }

    @Override
    public R removeWorkInfo(Long[] ids) {
        Map deleteMap = new HashMap();
        deleteMap.put("work_id", ids[0]);
        detailMapper.deleteByMap(deleteMap);
        OrderWorkDto dto = new OrderWorkDto();
        dto.setWorkId(ids[0]);
        orderBaseInfoMapper.deleteWorkLog(dto);
        removeBatchByIds(CollUtil.toList(ids));
        return R.ok();
    }

    @Override
    @Transactional
    public R copy(OrderWorkDto orderWorkInfo) {
        OrderWorkInfoEntity queryModel = new OrderWorkInfoEntity();
        queryModel.setWorkId(orderWorkInfo.getWorkId());
        QueryWrapper<OrderWorkInfoEntity> nameWrapper = Wrappers.query(queryModel);
        List<OrderWorkInfoEntity> list = this.list(nameWrapper);
        String workOrder = createWorkOrder(list.get(0).getMachineId());
        OrderWorkInfoEntity workInfoEntity =list.get(0);
        workInfoEntity.setWorkOrder(workOrder);
        workInfoEntity.setWorkId(null);
        save(workInfoEntity);
        OrderWorkInfoHtEntity htEntity = new OrderWorkInfoHtEntity();
        BeanUtils.copyProperties(workInfoEntity,htEntity);
        htEntity.setOperation("COPY");
        htService.save(htEntity);

        OrderWorkDetailEntity detailQuery = new OrderWorkDetailEntity();
        detailQuery.setWorkId(orderWorkInfo.getWorkId());
        detailQuery.setOuterLayerNo(null);
        detailQuery.setInsideNo(null);
        QueryWrapper<OrderWorkDetailEntity> detailWrapper = Wrappers.query(detailQuery);
        List<OrderWorkDetailEntity> detailList = detailService.list(detailWrapper);
        if(null != detailList && detailList.size()>0){
            for(OrderWorkDetailEntity detailEntity : detailList){
                detailEntity.setDetailId(null);
                detailEntity.setWorkOrder(workOrder);
                detailEntity.setWorkId(workInfoEntity.getWorkId());
                detailService.save(detailEntity);
                OrderWorkDetailHtEntity detailHtEntity = new OrderWorkDetailHtEntity();
                BeanUtils.copyProperties(detailEntity,detailHtEntity);
                detailHtEntity.setOperation("COPY");
                detailHtService.save(detailHtEntity);
            }
        }
        return R.ok();
    }

    private String createWorkOrder(Long machineId) {
        LocalDate today = LocalDate.now(); // 获取当前日期
        LocalDateTime midnight = today.atStartOfDay();
        List<Map> machineList = baseMapper.getMachineCodeById(machineId);
        Map paramMap = new HashMap();
        paramMap.put("machineId", machineId);
        paramMap.put("startTime", midnight);
        int num = baseMapper.getOrderNumber(paramMap)+1;
        String machineCode = machineList.get(0).get("machineCode").toString();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String formattedDate = midnight.format(formatter);
        return machineCode+"-"+formattedDate+"-00"+num;
    }

    @Override
    public IPage getOrderWorkInfoPage(Page page, OrderWorkInfoEntity orderWorkInfo) {
        PopularUser user = SecurityUtils.getUser();
        orderWorkInfo.setTenantId(user.getTenantId());
        return  baseMapper.getOrderWorkInfoPage(page,orderWorkInfo);
    }
}