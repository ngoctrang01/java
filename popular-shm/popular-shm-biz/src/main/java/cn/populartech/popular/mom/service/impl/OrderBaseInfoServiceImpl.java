package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.dto.OrderBaseDto;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.mapper.OrderBaseDetailMapper;
import cn.populartech.popular.mom.mapper.OrderDetailHtMapper;
import cn.populartech.popular.mom.service.*;
import cn.populartech.popular.mom.util.I18Utils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.mapper.OrderBaseInfoMapper;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.nio.channels.ScatteringByteChannel;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单信息主表
 *
 * @author popular
 * @date 2025-12-19 10:13:48
 */
@Service
public class OrderBaseInfoServiceImpl extends ServiceImpl<OrderBaseInfoMapper, OrderBaseInfoEntity> implements OrderBaseInfoService {

    @Autowired
    private OrderBaseHtServiceImpl htService;
    @Autowired
    private  ProductArtService productArtService;
    @Autowired
    private  ProductShapeService productShapeService;
    @Autowired
    private  ProductColorService productColorService;
    @Autowired
    private OrderBaseDetailMapper orderBaseDetailMapper;
    @Autowired
    private  ProductSizeService productSizeService;
    @Autowired
    private OrderDetailHtMapper detailHtMapper;
    @Autowired
    private SysPartService partService;
    @Autowired
    private SysUnitService unitService;


    @Override
    @Transactional
    public R importOrderBase(List<OrderBaseInfoVo> excelVOList, BindingResult bindingResult) throws Exception {
        List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();

        PopularUser user = SecurityUtils.getUser();
        Map<String,List<OrderBaseInfoVo>> voMap = new HashMap();
        for (OrderBaseInfoVo excel : excelVOList) {
            String shmNo = excel.getShmNo();
            if(voMap.containsKey(shmNo)){
                ((List)voMap.get(shmNo)).add(excel);
            }else{
                List list = new ArrayList();
                list.add(excel);
                voMap.put(shmNo,list);
            }
        }
        List<OrderBaseInfoEntity> infoEntities = new ArrayList<>();
        List<OrderBaseHtEntity> infoHtEntities = new ArrayList<>();
        List<OrderBaseDetailEntity> detailEntities = new ArrayList<>();
        List<OrderDetailHtEntity> detailHtEntities = new ArrayList<>();
        for (String key : voMap.keySet()) {
            OrderBaseInfoEntity queryModel = new OrderBaseInfoEntity();
            queryModel.setShmNo(key);
            queryModel.setTenantId(user.getTenantId());
            QueryWrapper<OrderBaseInfoEntity> nameWrapper = Wrappers.query(queryModel);
            List<OrderBaseInfoEntity> list = list(nameWrapper);
            if(null != list && list.size()>0){
//                Map map = I18Utils.getMessageI18Info("");
//                map.put("shmNo",key);
                errorMessageList.add(new ErrorMessage("exception_orderBase_001#"+"shmNo:"+key));
                continue;
            }
            List<OrderBaseInfoVo> voList = voMap.get(key);
            OrderBaseInfoVo excelVo = voList.get(0);
            OrderBaseInfoEntity infoEntity = new OrderBaseInfoEntity();
            infoEntity.setCreateBy(user.getUsername());
            infoEntity.setCreateTime(LocalDateTime.now());
            infoEntity.setTenantId(user.getTenantId());
            BeanUtils.copyProperties(excelVo,infoEntity);
            infoEntity.setOrderStatus("START");
            infoEntity.setCustArt(excelVo.getCustArt());
            infoEntity.setPoNo(excelVo.getPoNo());
            infoEntity.setCrd(excelVo.getCrd());
            infoEntity.setSupperName(excelVo.getSupperName());
            infoEntity.setCustPo(excelVo.getCustPo());
            infoEntity.setPurchaseMonetaryUnit(excelVo.getPurchaseMonetaryUnit());
            infoEntity.setCreateDate(excelVo.getCreateDate());
            infoEntity.setEstimatedTime2(excelVo.getEstimatedTime());
            infoEntity.setPoNo2(excelVo.getPoNo2());
            if(StringUtils.isNotEmpty(excelVo.getArtCode())){
                LambdaQueryWrapper<ProductArtEntity> wrapper = Wrappers.lambdaQuery();
                wrapper.like(true,ProductArtEntity::getArtCode, excelVo.getArtCode());
                wrapper.eq(true,ProductArtEntity::getEnabled, "Y");
                wrapper.orderByDesc(ProductArtEntity::getCreateTime);
                List<ProductArtEntity> artList = productArtService.list(wrapper);
                if(null != artList && artList.size()>0){
                    infoEntity.setArtId(artList.get(0).getArtId());
                }else{
                    continue;
                }
            }
            if(StringUtils.isNotEmpty(excelVo.getShapeCode())){
                LambdaQueryWrapper<ProductShapeEntity> wrapper = Wrappers.lambdaQuery();
                wrapper.like(true,ProductShapeEntity::getShapeCode, excelVo.getShapeCode());
                wrapper.eq(true,ProductShapeEntity::getEnabled,"Y");
                List<ProductShapeEntity> shapeList = productShapeService.list( wrapper);
                if(null != shapeList && shapeList.size()>0){
                    infoEntity.setShapeId(shapeList.get(0).getShapeId());
                }else{
                    continue;
                }
            }

            if(StringUtils.isNotEmpty(excelVo.getColorCode())){
                LambdaQueryWrapper<ProductColorEntity> wrapper = Wrappers.lambdaQuery();
                wrapper.like(true,ProductColorEntity::getColorCode, excelVo.getColorCode());
                wrapper.eq(true,ProductColorEntity::getEnabled, "Y");
                List<ProductColorEntity> colorList=productColorService.list(wrapper);
                if(null != colorList && colorList.size()>0){
                    infoEntity.setColorId(colorList.get(0).getColorId());
                }else{
                    continue;
                }
            }

            //htService.save(htEntity);
            int total = 0;
            for(OrderBaseInfoVo vo : voList){
                OrderBaseDetailEntity detailEntity = new OrderBaseDetailEntity();

                LambdaQueryWrapper<SysPart> wrapper = Wrappers.lambdaQuery();
                wrapper.eq(true,SysPart::getEnabled, "Y");
                wrapper.like(true,SysPart::getPartNo, vo.getMatCode());
                List<SysPart> partList = partService.list(wrapper);
                if(null!=partList && partList.size()>0){
                    detailEntity.setPartId(partList.get(0).getPartId());
                }else{
                    continue;
                }

                LambdaQueryWrapper<SysUnitEntity> wrapper3 = Wrappers.lambdaQuery();
                wrapper3.eq(true,SysUnitEntity::getEnabled, "Y");
                wrapper3.like(true,SysUnitEntity::getUnitCode, vo.getUnitCode());
                List<SysUnitEntity> unitList = unitService.list(wrapper3);
                if(null != unitList && unitList.size()>0){
                    detailEntity.setPartId(unitList.get(0).getUnitId());
                }else{
                    continue;
                }

                LambdaQueryWrapper<ProductSizeEntity> wrapper1 = Wrappers.lambdaQuery();
                wrapper1.eq(true,ProductSizeEntity::getEnabled, "Y");
                wrapper1.like(true,ProductSizeEntity::getSizeCode, vo.getSizeCode());
                List<ProductSizeEntity> sizeEntityList = productSizeService.list(wrapper1);
                if(null != sizeEntityList && sizeEntityList.size()>0){
                    detailEntity.setSizeId(sizeEntityList.get(0).getSizeId());
                }else{
                    continue;
                }

                total =total + vo.getQty();
                detailEntity.setShmNo(infoEntity.getShmNo());
                detailEntity.setOrderId(infoEntity.getOrderId());
                detailEntity.setCreateTime(infoEntity.getCreateTime());
                detailEntity.setCreateBy(infoEntity.getCreateBy());
                detailEntity.setDeptId(infoEntity.getDeptId());
                detailEntity.setQty(vo.getQty());

                detailEntities.add(detailEntity);
                //orderBaseDetailMapper.insert(detailEntity);
                OrderDetailHtEntity detailHtEntity = new OrderDetailHtEntity();
                BeanUtils.copyProperties(detailEntity,detailHtEntity);
                detailHtEntity.setOperation("IMPORT");
                detailHtEntities.add(detailHtEntity);
                //detailHtMapper.insert(detailHtEntity);
            }
            infoEntity.setQty(total);
            infoEntities.add(infoEntity);
            // save(infoEntity);
            OrderBaseHtEntity htEntity = new OrderBaseHtEntity();
            BeanUtils.copyProperties(infoEntity,htEntity);
            htEntity.setOperation("IMPORT");
            infoHtEntities.add(htEntity);
           // this.updateById(infoEntity);
        }
        if (CollUtil.isNotEmpty(errorMessageList)) {
            return R.failed(errorMessageList);
        }
        batchInsertOrderBaseInfo(infoEntities);
        batchInsertOrderBaseHt(infoHtEntities);
        batchInserOrderBaseDetail(detailEntities);
        batchInsertOrderDetailHt(detailHtEntities);
        baseMapper.updateDetailOrderId();
        return R.ok();
    }

    private void batchInsertOrderBaseInfo(List<OrderBaseInfoEntity> orderBaseInfoList){
        if(CollUtil.isNotEmpty(orderBaseInfoList) && orderBaseInfoList.size()>50){
            baseMapper.batchInsertOrderBaseInfo(orderBaseInfoList.subList(0,50));
            batchInsertOrderBaseInfo(orderBaseInfoList.subList(50,orderBaseInfoList.size()));
        }else{
            baseMapper.batchInsertOrderBaseInfo(orderBaseInfoList);
        }
    }

    private void batchInsertOrderBaseHt( List<OrderBaseHtEntity> orderBaseHtEntities){
        if(CollUtil.isNotEmpty(orderBaseHtEntities) && orderBaseHtEntities.size()>50){
            baseMapper.batchInsertOrderBaseHt(orderBaseHtEntities.subList(0,50));
            batchInsertOrderBaseHt(orderBaseHtEntities.subList(50,orderBaseHtEntities.size()));
        }else{
            baseMapper.batchInsertOrderBaseHt(orderBaseHtEntities);
        }
    }

    private void batchInserOrderBaseDetail(List<OrderBaseDetailEntity> orderDetailList){
        if(CollUtil.isNotEmpty(orderDetailList) && orderDetailList.size()>50){
            baseMapper.batchInserOrderBaseDetail(orderDetailList.subList(0,50));
            batchInserOrderBaseDetail(orderDetailList.subList(50,orderDetailList.size()));
        }else{
            baseMapper.batchInserOrderBaseDetail(orderDetailList);
        }
    }

    private void batchInsertOrderDetailHt(List<OrderDetailHtEntity> orderDetailList){
        if(CollUtil.isNotEmpty(orderDetailList) && orderDetailList.size()>50){
            baseMapper.batchInsertOrderDetailHt(orderDetailList.subList(0,50));
            batchInsertOrderDetailHt(orderDetailList.subList(50,orderDetailList.size()));
        }else{
            baseMapper.batchInsertOrderDetailHt(orderDetailList);
        }
    }




    @Override
    public IPage getOrderBaseListPage(Page page, OrderBaseDto orderBaseInfo) {
        return baseMapper.getOrderBaseListPage(page,orderBaseInfo);
    }

	@Override
	public List<OrderBaseDetailEntity> getOrderBaseNotYet() {
		return baseMapper.getOrderBaseNotYet();
	}

    @Override
    public IPage getOrderBaseInfoPage(Page page, OrderBaseInfoEntity orderBaseInfo) {
        PopularUser user = SecurityUtils.getUser();
        orderBaseInfo.setTenantId(user.getTenantId());
        return baseMapper.getOrderBaseInfoPage(page,orderBaseInfo);
    }
}