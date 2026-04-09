package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.date.DateTime;
import cn.populartech.popular.mom.dto.ReportQueryDto;
import cn.populartech.popular.mom.mapper.SHMReportMapper;
import cn.populartech.popular.mom.service.SHMReportService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SHMReportServiceImpl implements SHMReportService {

    @Autowired
    private SHMReportMapper shmReportMapper;

    @Override
    public Map getInStockReport(Page page,ReportQueryDto queryDto) {
        List<String> headerList =new ArrayList<>(Arrays.asList("jhvNo","shmNo","itemCode","art","qty","etd","planWeek","instockTime"));
       //查询订单表信息
       IPage<Map> orderPage =  shmReportMapper.getOrderInfoList(page,queryDto);
       String queySizeCode = queryDto.getSizeCode();
       Map<String,Integer> sizeMap = new HashMap<>();
        List<Map> records = orderPage.getRecords();
        for (Map record : records) {
            long orderId = (long) record.get("orderId");
            List<Map>  detailList =  shmReportMapper.getOrderDetailByOrderId(orderId);
            List<Map> insertTimeList = shmReportMapper.getInsertTimeByOrderId(orderId);
            List<Map> childList = new ArrayList<>();
            Map orderMap = new HashMap();
            for(Map detail : detailList){
                orderMap.put("instockTime","订单数");
                String sizeCode = (String) detail.get("sizeCode");
                if(StringUtils.isEmpty(sizeCode)){
                    continue;
                }
                if(StringUtils.isNotEmpty(queySizeCode)&&(!sizeCode.equals(queySizeCode))){
                    continue;
                }
                int inStockQty = (Integer) detail.get("qty");
                orderMap.put(sizeCode,inStockQty);

                if(!sizeMap.containsKey(sizeCode)){
                    sizeMap.put(sizeCode,(int)detail.get("sort"));
                }
            }
            childList.add(orderMap);
            for(Map insertTimeBean : insertTimeList){
                String insertTime = (String) insertTimeBean.get("instock_time");
                Map  instockMap = new HashMap();
                instockMap.put("instockTime",insertTime);
                for(Map detail : detailList){
                    String sizeCode = (String) detail.get("sizeCode");
                    long detailId = (long) detail.get("detailId");
                    Map paramMap = new HashMap();
                    paramMap.put("insertTime",insertTime);
                    paramMap.put("detailId",detailId);
                   int toal =  shmReportMapper.getinstockNumByDate(paramMap);
                    instockMap.put(sizeCode,toal);
                }
                childList.add(instockMap);
            }
            record.put("childList",childList);
        }
        List<Map.Entry<String, Integer>> sortedByValue = sizeMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        for(Map.Entry<String, Integer> entry : sortedByValue){
            headerList.add(entry.getKey());
        }
        Map retrunMap = new HashMap();
        retrunMap.put("headerList",headerList);
        retrunMap.put("records",records);
        retrunMap.put("total",orderPage.getTotal());
        return retrunMap;
    }

    @Override
    public Map getInStockArrearReport(Page page, ReportQueryDto queryDto) {

        List<String> headerList =new ArrayList<>(Arrays.asList("jhvNo","shmNo","itemCode","art","qty","etd","planWeek","status"));
        //查询订单表信息
        IPage<Map> orderPage =  shmReportMapper.getOrderInfoList(page,queryDto);
        String queySizeCode = queryDto.getSizeCode();
        Map<String,Integer> sizeMap = new HashMap<>();
        List<Map> records = orderPage.getRecords();
        for (Map record : records) {
            long orderId = (long) record.get("orderId");
            int qty = null ==record.get("qty")? 0 :(Integer) record.get("qty");
            if(qty ==0){
                records.remove(record);
                continue;
            }
            List<Map>  detailList =  shmReportMapper.getOrderDetailByOrderId(orderId);
            List<Map> childList = new ArrayList<>();
            Map orderMap = new HashMap();
            Map inStockMap = new HashMap();
            Map arrerMap = new HashMap();
            for(Map detail : detailList){
                orderMap.put("status","订单数");
                inStockMap.put("status","入库数量");
                arrerMap.put("status","欠数");
                String sizeCode = (String) detail.get("sizeCode");
                if(StringUtils.isEmpty(sizeCode)){
                    continue;
                }
                if(StringUtils.isNotEmpty(queySizeCode)&&(!sizeCode.equals(queySizeCode))){
                    continue;
                }
                int inStockQty = (Integer) detail.get("qty");
                int inQty = (Integer) detail.get("inStockQty");
                orderMap.put(sizeCode,inStockQty);
                inStockMap.put(sizeCode,inQty);
                arrerMap.put(sizeCode,inStockQty -inQty);
                if(!sizeMap.containsKey(sizeCode)){
                    sizeMap.put(sizeCode,(int)detail.get("sort"));
                }
            }
            childList.add(orderMap);
            childList.add(inStockMap);
            childList.add(arrerMap);
            record.put("childList",childList);

        }
        List<Map.Entry<String, Integer>> sortedByValue = sizeMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        for(Map.Entry<String, Integer> entry : sortedByValue){
            headerList.add(entry.getKey());
        }
        Map retrunMap = new HashMap();
        retrunMap.put("headerList",headerList);
        retrunMap.put("records",records);
        retrunMap.put("total",orderPage.getTotal());
        return retrunMap;
    }

    @Override
    public Map getDefectReport(Page page, ReportQueryDto queryDto) {
        IPage<Map>  workPage =  shmReportMapper.getOrderWork(page,queryDto);
        List<Map> records = workPage.getRecords();
        long total = 0;

        if(null != records && records.size()>0){
            total = workPage.getTotal();
        }
        return  new HashMap();
    }
}
