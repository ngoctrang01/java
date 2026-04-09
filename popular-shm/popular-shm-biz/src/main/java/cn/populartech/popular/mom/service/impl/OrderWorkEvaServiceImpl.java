package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.WorkEvaDto;
import cn.populartech.popular.mom.entity.SysShapeConfigEntity;
import cn.populartech.popular.mom.service.SysShapeConfigService;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.OrderWorkEvaEntity;
import cn.populartech.popular.mom.mapper.OrderWorkEvaMapper;
import cn.populartech.popular.mom.service.OrderWorkEvaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Security;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * eva派工
 *
 * @author popular
 * @date 2026-01-30 11:05:35
 */
@Service
public class OrderWorkEvaServiceImpl extends ServiceImpl<OrderWorkEvaMapper, OrderWorkEvaEntity> implements OrderWorkEvaService {
    @Autowired
    private  SysShapeConfigService sysShapeConfigService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R dispatchWork(WorkEvaDto orderWorkEva) {
        List<Map> workList = orderWorkEva.getWorkList();
        List<String> noList = new ArrayList<>();
        if(null != workList && workList.size() > 0){
            for(Map map : workList){
                noList.add(map.get("shmNo").toString());
                LambdaQueryWrapper<SysShapeConfigEntity> wrapper = Wrappers.lambdaQuery();
                wrapper.eq(null !=map.get("shapeId"),SysShapeConfigEntity::getShapeId,map.get("shapeId"));
                wrapper.eq(null !=map.get("colorId"),SysShapeConfigEntity::getColorId,map.get("colorId"));
                wrapper.eq(null !=map.get("artId"),SysShapeConfigEntity::getArtId,map.get("artId"));
                wrapper.orderByDesc(SysShapeConfigEntity::getCreateTime);
                List<SysShapeConfigEntity> configList =  sysShapeConfigService.list(wrapper);
                if(null != configList&&configList.size()>0){
                    Long routeId = configList.get(0).getRouteId();
                    Long lastProcessId = baseMapper.getLastProcessByRouteId(routeId);
                    if(null == lastProcessId||lastProcessId==0) {
                        Map map1 = I18Utils.getMessageI18Info("exception_wordEva_002");
                        return R.failed(map1);
                    }
                    iterationByRoute(routeId,0, Long.parseLong(String.valueOf(map.get("shapeId"))), map,Float.parseFloat(String.valueOf(map.get("qty")))
                            );
                }else{
                    Map map1 = I18Utils.getMessageI18Info("exception_wordEva_001");
                    return R.failed(map1);
                }
            }
            baseMapper.updateOrderEvaStatus(noList);
        }
        return R.ok();
    }

    @Override
    public IPage getOrderWorkEvaPage(Page page, OrderWorkEvaEntity orderWorkEva) {
        PopularUser user = SecurityUtils.getUser();
        orderWorkEva.setTenantId(user.getTenantId());
        return baseMapper.getOrderWorkEvaPage(page,orderWorkEva);
    }

    private void iterationByRoute(long routeId,long processId,long shapeId,Map orderWorkEva,float qty) {
        long lastProcessId = 0;
        PopularUser user = SecurityUtils.getUser();
        if(0 ==processId){
            lastProcessId = baseMapper.getLastProcessByRouteId(routeId);
        }else{
            lastProcessId = baseMapper.getPreviousProcessByRouteId(routeId,processId);
        }
        if(0 ==lastProcessId){
            return;
        }
        //获取bom
        List<Map> bomList =baseMapper.getBomByShapeId(shapeId);
        if(null != bomList&&bomList.size()>0){
            for(Map map:bomList){
                long itemPartId = Long.parseLong(String.valueOf(map.get("itemPartId")));
                float amount = Float.parseFloat(String.valueOf(map.get("amount")));
                OrderWorkEvaEntity orderWorkEvaEntity = new OrderWorkEvaEntity();
                orderWorkEvaEntity.setPartId(itemPartId);
                orderWorkEvaEntity.setQty(amount* qty);
                orderWorkEvaEntity.setShmNo(orderWorkEva.get("shmNo").toString());
                orderWorkEvaEntity.setTenantId(user.getTenantId());
                orderWorkEvaEntity.setCreateBy(user.getUsername());
                orderWorkEvaEntity.setProcessId(lastProcessId);
                orderWorkEvaEntity.setJhvNo(orderWorkEva.get("jhvNo").toString());
                orderWorkEvaEntity.setCreateTime(LocalDateTime.now());
                baseMapper.insert(orderWorkEvaEntity);
                List<Map> partList = baseMapper.getShapeIdByPartId(itemPartId);
                if(null != partList&&partList.size()>0){
                    if(null == partList.get(0).get("shape_id")){
                        continue;
                    }
                    long nextShapeId =Long.parseLong(String.valueOf(partList.get(0).get("shape_id"))) ;
                    iterationByRoute(routeId,lastProcessId,nextShapeId,orderWorkEva,orderWorkEvaEntity.getQty());
                }
            }
        }
    }

}