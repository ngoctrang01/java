package cn.populartech.popular.mom.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderWorkDefferentEntity;
import cn.populartech.popular.mom.mapper.OrderWorkDefferentMapper;
import cn.populartech.popular.mom.service.OrderWorkDefferentService;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 调换单信息
 *
 * @author popular
 * @date 2025-12-26 19:55:06
 */
@Service
public class OrderWorkDefferentServiceImpl extends ServiceImpl<OrderWorkDefferentMapper, OrderWorkDefferentEntity>
        implements OrderWorkDefferentService {


    @Override
    public List getOrderColorDerrerent(OrderWorkDefferentEntity orderWorkDefferent) {
        return baseMapper.getOrderColorDerrerent(orderWorkDefferent);
    }

    @Override
    public List getOrderModelDerrerent(OrderWorkDefferentEntity orderWorkDefferent) {
        List<Map> list  = baseMapper.getOrderModelDerrerent(orderWorkDefferent);
        List resultList = new ArrayList();
        Map<String,List<Map>> machineMap = new HashMap();
        for(Map map : list){
            String machineCode = (String)map.get("machineCode");
            if (machineMap.containsKey(machineCode)){
                machineMap.get(machineCode).add(map);
            }else{
                List machineList = new ArrayList();
                machineList.add(map);
                machineMap.put(machineCode,machineList);
            }
        }

        for(String key : machineMap.keySet()){
            String machineCode = key;
            List<Map> machineList = machineMap.get(key);
            Map machienResult = new HashMap();
            Map<Integer,List<Map>> insideNoMap = new HashMap();
            for(Map map : machineList){
                int insideNo = (int)map.get("inSideNo");
                if(insideNoMap.containsKey(insideNo)){
                    insideNoMap.get(insideNo).add(map);
                }else{
                    List<Map> insideList = new ArrayList();
                    insideList.add(map);
                    insideNoMap.put(insideNo,insideList);
                }
            }

           String remarks= "";
            String shiftCode = "";
            String shapeCode = "";
            String classCode = "";
            String effectiveDate= "";
            List modelList = new ArrayList();
            for(int insideNo : insideNoMap.keySet()){
                List<Map> insideList = insideNoMap.get(insideNo);
                if(insideList.size() ==1){
                    Map inside  = insideList.get(0);
                    shiftCode =(String)inside.get("shiftCode");
                    remarks =(String)inside.get("remarks");
                    shapeCode =(String)inside.get("shapeCode");
                    classCode =(String)inside.get("classCode");
                    effectiveDate =(String)inside.get("effectiveDate");
                    Map modelMap = new HashMap();
                    modelMap.put("insideNo",insideNo);
                    modelMap.put("outLayerNo",inside.get("outLayerNo"));
                    String oldValue =(String)inside.get("oldSizeCode")+(String)inside.get("oldModelNo")+"";
                    modelMap.put("oldValue",oldValue);
                    String newValue =(String)inside.get("newSizeCode")+(String)inside.get("newModelCode")+"";
                    modelMap.put("newValue",newValue);
                    modelList.add(modelMap);
                }else if(insideList.size() >1){
                    Map inside  = insideList.get(0);
                    Map lastMap = insideList.get(insideList.size()-1);
                    shiftCode =(String)inside.get("shiftCode");
                    remarks =(String)inside.get("remarks");
                    shapeCode =(String)inside.get("shapeCode");
                    classCode =(String)inside.get("classCode");
                    effectiveDate =(String)inside.get("effectiveDate");
                    Map modelMap = new HashMap();
                    modelMap.put("insideNo",insideNo);
                    modelMap.put("outLayerNo",inside.get("outLayerNo"));
                    String oldValue =(String)inside.get("oldSizeCode")+(String)inside.get("oldModelNo")+"";
                    modelMap.put("oldValue",oldValue);
                    String newValue =(String)lastMap.get("newSizeCode")+(String)lastMap.get("newModelCode")+"";
                    modelMap.put("newValue",newValue);
                    modelList.add(modelMap);
                }
            }
            machienResult.put("modelList",modelList);
            machienResult.put("effectiveDate",effectiveDate);
            machienResult.put("machineCode",machineCode);
            machienResult.put("shiftCode",shiftCode);
            machienResult.put("classCode",classCode);
            machienResult.put("shapeCode",shapeCode);
            machienResult.put("remarks",remarks);
            resultList.add(machienResult);
        }
        return resultList;
    }
}