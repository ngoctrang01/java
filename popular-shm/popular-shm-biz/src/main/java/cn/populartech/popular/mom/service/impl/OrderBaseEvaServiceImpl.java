package cn.populartech.popular.mom.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.excel.vo.ErrorMessage;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.OrderBaseInfoVo;
import cn.populartech.popular.mom.VO.OrderEvaVo;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.service.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.mapper.OrderBaseEvaMapper;
import org.springframework.beans.BeanUtils;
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
 * eva订单信息
 *
 * @author popular
 * @date 2026-01-26 11:03:40
 */
@Service
public class OrderBaseEvaServiceImpl extends ServiceImpl<OrderBaseEvaMapper, OrderBaseEvaEntity> implements OrderBaseEvaService {

    @Autowired
    private SysCustomerService customerService;
    @Autowired
    private ProductArtService productArtService;

    @Autowired
    private ProductShapeService productShapeService;

    @Autowired
    private ProductColorService productColorService;

    @Autowired
    private SysPartService partService;

    @Autowired
    private SysUnitService unitService;

    @Autowired
    private  ProductSizeService productSizeService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public R importOrderBase(List<OrderEvaVo> excelVOList, BindingResult bindingResult) throws Exception {
        List<ErrorMessage> errorMessageList = (List<ErrorMessage>) bindingResult.getTarget();

        PopularUser user = SecurityUtils.getUser();
        Map<String,List<OrderEvaVo>> voMap = new HashMap();
        for (OrderEvaVo excel : excelVOList) {
            String shmNo = excel.getShmNo();
            if(voMap.containsKey(shmNo)){
                ((List)voMap.get(shmNo)).add(excel);
            }else{
                List list = new ArrayList();
                list.add(excel);
                voMap.put(shmNo,list);
            }
        }
        List<OrderBaseEvaEntity> infoEntities = new ArrayList<>();
        List<OrderBaseEvaHtEntity> infoHtEntities = new ArrayList<>();
        List<OrderDetailEvaEntity> detailEntities = new ArrayList<>();
        List<OrderDetailHtEntity> detailHtEntities = new ArrayList<>();
        for (String key : voMap.keySet()) {
            OrderBaseEvaEntity queryModel = new OrderBaseEvaEntity();
            queryModel.setShmNo(key);
            queryModel.setTenantId(user.getTenantId());
            QueryWrapper<OrderBaseEvaEntity> nameWrapper = Wrappers.query(queryModel);
            List<OrderBaseEvaEntity> list = list(nameWrapper);
            if(null != list && list.size()>0){
                errorMessageList.add(new ErrorMessage("exception_orderBase_001#"+"shmNo:"+key));
                continue;
            }
            List<OrderEvaVo> voList = voMap.get(key);
            OrderEvaVo excelVo = voList.get(0);
            OrderBaseEvaEntity infoEntity = new OrderBaseEvaEntity();
            infoEntity.setCreateBy(user.getUsername());
            infoEntity.setCreateTime(LocalDateTime.now());
            infoEntity.setTenantId(user.getTenantId());
            BeanUtils.copyProperties(excelVo,infoEntity);
            infoEntity.setOrderStatus("START");
            infoEntity.setEtd(excelVo.getEtd());
            infoEntity.setMatPantone(excelVo.getMatPantone());
            infoEntity.setPoNo(excelVo.getPoNo());
            infoEntity.setCrd(excelVo.getCrd());
            infoEntity.setSupperName(excelVo.getSupperName());

            infoEntity.setCustomPo(excelVo.getCustomPo());
            infoEntity.setPoNo2(excelVo.getPoNo2());
            infoEntity.setPurchaseMonetaryUnit(excelVo.getPurchaseMonetaryUnit());
            infoEntity.setCreateDate(excelVo.getCreateDate());

            if(StringUtils.isNotEmpty(excelVo.getCustmoerCode())) {
                infoEntity.setCustArt(excelVo.getCustmoerCode());
                LambdaQueryWrapper<SysCustomer> wrapper = Wrappers.lambdaQuery();
                wrapper.like(true,SysCustomer::getCustomerCode, excelVo.getCustmoerCode());
                wrapper.eq(true,SysCustomer::getEnabled, "Y");
                wrapper.orderByDesc(SysCustomer::getCreateTime);
                List<SysCustomer> customerList = customerService.list(wrapper);
                if(null != customerList && customerList.size()>0){
                    infoEntity.setCustomerId(customerList.get(0).getCustomerId().longValue());
                }else{
                   // errorMessageList.add(new ErrorMessage("exception_import_001#"+"shmNo:"+key));
                    continue;
                }
            }



            if(StringUtils.isNotEmpty(excelVo.getArtCode())){
                LambdaQueryWrapper<ProductArtEntity> wrapper = Wrappers.lambdaQuery();
                wrapper.like(true,ProductArtEntity::getArtName, excelVo.getArtCode());
                wrapper.eq(true,ProductArtEntity::getEnabled, "Y");
                wrapper.orderByDesc(ProductArtEntity::getCreateTime);
                List<ProductArtEntity> artList = productArtService.list(wrapper);
                if(null != artList && artList.size()>0){
                    infoEntity.setArtId(artList.get(0).getArtId());
                }else{
                    errorMessageList.add(new ErrorMessage("exception_import_001#"+"shmNo:"+excelVo.getArtCode()));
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
                    errorMessageList.add(new ErrorMessage("exception_import_002#"+"shmNo:"+key));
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
                    errorMessageList.add(new ErrorMessage("exception_import_003#"+"shmNo:"+key));
                    continue;
                }
            }

            //htService.save(htEntity);
            double total = 0;
            for(OrderEvaVo vo : voList){
                OrderDetailEvaEntity detailEntity = new OrderDetailEvaEntity();

                LambdaQueryWrapper<SysPart> wrapper = Wrappers.lambdaQuery();
                wrapper.eq(true,SysPart::getEnabled, "Y");
                wrapper.like(true,SysPart::getPartNo, vo.getMatCode());
                List<SysPart> partList = partService.list(wrapper);
                if(null!=partList && partList.size()>0){
                    detailEntity.setPartId(partList.get(0).getPartId());
                }else{
//                    errorMessageList.add(new ErrorMessage("exception_import_004#"+"sizeCode:"+vo.getMatCode()));
//                    continue;
                }

                LambdaQueryWrapper<SysUnitEntity> wrapper3 = Wrappers.lambdaQuery();
                wrapper3.eq(true,SysUnitEntity::getEnabled, "Y");
                wrapper3.like(true,SysUnitEntity::getUnitCode, vo.getUnitCode());
                List<SysUnitEntity> unitList = unitService.list(wrapper3);
                if(null != unitList && unitList.size()>0){
                    detailEntity.setPartId(unitList.get(0).getUnitId());
                }else{
                    errorMessageList.add(new ErrorMessage("exception_import_005#"+"sizeCode:"+vo.getUnitCode()));
                    continue;
                }

                LambdaQueryWrapper<ProductSizeEntity> wrapper1 = Wrappers.lambdaQuery();
                wrapper1.eq(true,ProductSizeEntity::getEnabled, "Y");
                wrapper1.like(true,ProductSizeEntity::getSizeCode, vo.getSizeCode());
                List<ProductSizeEntity> sizeEntityList = productSizeService.list(wrapper1);
                if(null != sizeEntityList && sizeEntityList.size()>0){
                    detailEntity.setSizeId(sizeEntityList.get(0).getSizeId());
                }else{
                    errorMessageList.add(new ErrorMessage("exception_import_004#"+"sizeCode:"+vo.getMatCode()));
                    continue;
                }

                total =total + vo.getQty();
                detailEntity.setShmNo(infoEntity.getShmNo());
                detailEntity.setEvaOrderId(infoEntity.getEvaOrderId());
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
            OrderBaseEvaHtEntity htEntity = new OrderBaseEvaHtEntity();
            BeanUtils.copyProperties(infoEntity,htEntity);
            htEntity.setOperation("IMPORT");
            infoHtEntities.add(htEntity);
            // this.updateById(infoEntity);
        }
        if (CollUtil.isNotEmpty(errorMessageList)) {
            return R.failed(errorMessageList);
        }
        batchInsertOrderEvaInfo(infoEntities);
       // batchInsertOrderBaseHt(infoHtEntities);
        batchInserOrderDetailEva(detailEntities);
       // batchInsertOrderDetailHt(detailHtEntities);
        baseMapper.updateDetailEvaOrderId();
        return R.ok();
    }

    @Override
    public IPage getOrderBaseEvaPage(Page page, OrderBaseEvaEntity orderBaseEva) {
        return baseMapper.getOrderBaseEvaPage(page,orderBaseEva);
    }

    private void batchInsertOrderEvaInfo(List<OrderBaseEvaEntity> orderBaseInfoList){
        if(CollUtil.isNotEmpty(orderBaseInfoList) && orderBaseInfoList.size()>50){
            baseMapper.batchInsertOrderEvaInfo(orderBaseInfoList.subList(0,50));
            batchInsertOrderEvaInfo(orderBaseInfoList.subList(50,orderBaseInfoList.size()));
        }else{
            baseMapper.batchInsertOrderEvaInfo(orderBaseInfoList);
        }
    }

    private void batchInserOrderDetailEva(List<OrderDetailEvaEntity> orderBaseInfoList){
        if(CollUtil.isNotEmpty(orderBaseInfoList) && orderBaseInfoList.size()>50){
            baseMapper.batchInserOrderDetailEva(orderBaseInfoList.subList(0,50));
            batchInserOrderDetailEva(orderBaseInfoList.subList(50,orderBaseInfoList.size()));
        }else{
            baseMapper.batchInserOrderDetailEva(orderBaseInfoList);
        }
    }
}