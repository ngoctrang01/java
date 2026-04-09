package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.mom.dto.OrderWorkDto;
import cn.populartech.popular.mom.entity.OrderWorkInfoEntity;
import cn.populartech.popular.mom.service.OrderWorkInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderWorkDetailEntity;
import cn.populartech.popular.mom.mapper.OrderWorkDetailMapper;
import cn.populartech.popular.mom.service.OrderWorkDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 工单详情表
 *
 * @author popular
 * @date 2025-12-23 15:24:39
 */
@Service
public class OrderWorkDetailServiceImpl extends ServiceImpl<OrderWorkDetailMapper, OrderWorkDetailEntity> implements OrderWorkDetailService {


    @Override
    public Map getOrderWorkDetailByWorkId(OrderWorkDetailEntity orderWorkDetail) {
//        LambdaQueryWrapper<OrderWorkDetailEntity> wrapper = Wrappers.lambdaQuery();
//        wrapper.eq(orderWorkDetail.getWorkId()!=null,OrderWorkDetailEntity::getWorkId,orderWorkDetail.getWorkId());
        List<Map> list = baseMapper.getWorkDetail(orderWorkDetail.getWorkId());
        Map map = new HashMap();
        if(null != list && list.size()>0){
                for(Map detailMap : list){
                    int outerLayerNo = (int)detailMap.get("outerLayerNo");
                    List<Map> orderDetailList= baseMapper.getWorkBaseRelation((int)detailMap.get("insideNo"),(long)detailMap.get("workId"));
                    map.put("orderDetailList",orderDetailList);
                    if(map.containsKey(outerLayerNo)){
                        ((List)map.get(outerLayerNo)).add(detailMap);
                    }else{
                        List<Map> list1 = new ArrayList<>();
                        list1.add(detailMap);
                        map.put(outerLayerNo,list1);
                    }
                }
        }
        return map;
    }



    @Override
    public List getMaterialList(OrderWorkDto workDto) {
        Long workId = workDto.getWorkId();
        List<Map> list = baseMapper.getWorkInfoByWorkId(workId);
        List resultList = new ArrayList();
        if(null!=list && list.size()>0){
            Map<Long,List<Map>> tmpMap = new HashMap();
            for(Map map : list){
                long sizeId = (long)map.get("sizeId");
                if(tmpMap.containsKey(sizeId)){
                    tmpMap.get(sizeId).add(map);
                }else{
                    List<Map> list1 = new ArrayList<>();
                    list1.add(map);
                    tmpMap.put(sizeId,list1);
                }
            }

            for(long key :tmpMap.keySet() ){
                List<Map> sizeList = tmpMap.get(key);
                long shapeId = (long)sizeList.get(0).get("shapeId");
                long sizeId =(long) sizeList.get(0).get("sizeId");
                String shapeCode= (String) sizeList.get(0).get("shapeCode");
                String colorCode = (String) sizeList.get(0).get("colorCode");
                double  modelNumber = 0;
                int qty = 0;
                double lossNumber = null == sizeList.get(0).get("lossNumber")?0.07 :
                        Double.parseDouble(String.valueOf(sizeList.get(0).get("lossNumber")));
                for(Map map : sizeList){
                    modelNumber=modelNumber+(double)map.get("modelNumber");
                    qty=qty+(int)map.get("qty");
                }
                Map paramMap = new HashMap();
                paramMap.put("shapeId",shapeId);
                paramMap.put("sizeId",sizeId);
                List<Map> recipeList=  baseMapper.getProductRecipe(paramMap);
                paramMap.put("modelId",sizeList.get(0).get("modelId"));
                paramMap.put("modelNumber",modelNumber);
                paramMap.put("shapeCode",shapeCode);
                paramMap.put("colorCode",colorCode);
                paramMap.put("qty",qty);
                paramMap.put("modelNo",sizeList.get(0).get("modelNo"));
                paramMap.put("sizeCode",sizeList.get(0).get("sizeCode"));
                if(null!=recipeList && recipeList.size()>0){
                    double total = qty*(double)recipeList.get(0).get("amount")*modelNumber*(1+lossNumber);
                    paramMap.put("total",total);
                }
                resultList.add(paramMap);
            }
        }

        return resultList;
    }
}