package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.exception.BusinessException;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemReqVo;
import cn.populartech.popular.mom.VO.gQcLot.TypeAndItemSaveReqVo;
import cn.populartech.popular.mom.VO.gQcLot.*;
import cn.populartech.popular.mom.entity.*;
import cn.populartech.popular.mom.enums.inspect.DefectLevelEnum;
import cn.populartech.popular.mom.enums.inspect.InspectEnum;
import cn.populartech.popular.mom.enums.inspect.InspectLevel;
import cn.populartech.popular.mom.mapper.*;
import cn.populartech.popular.mom.service.*;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author yzf
 * @since 2025-07-21
 */
@Service
public class GQcLotServiceImpl extends ServiceImpl<GQcLotMapper, GQcLot> implements GQcLotService {

    @Autowired
    private GQcLotMapper gQcLotMapper;

    @Autowired
    private SysPartMapper sysPartMapper;

    @Autowired
    private GQcSnService gQcSnService;

    @Autowired
    private GSnStatusService gSnStatusService;

    @Autowired
    private SysPartIqcTesttypeMapper typeMapper;

    @Autowired
    private SysTestItemTypeMapper sysTestItemTypeMapper;

    @Autowired
    private SysPartIqcTestitemMapper itemMapper;

    @Autowired
    private SysTestItemMapper sysTestItemMapper;

    @Autowired
    private SysPartIqcVendorRuleService sysPartIqcVendorRuleService;

    @Autowired
    private GSnTestitemDetailService itemDetailService;

    @Autowired
    private SysPartIqcVendorRuleMapper vendorRuleMapper;

    @Autowired
    private SysQcSamplingPlanDetailMapper planDetailMapper;

    @Autowired
    private GQcSnDefectRelMapper gqcSnDefectRelMapper;

    @Autowired
    private GSnDefectMapper gSnDefectMapper;

    @Autowired
    private RemoteServiceImpl remoteService;

    @Autowired
    private SysQcSamplingRuleDetailMapper qcSamplingRuleDetailMapper;

    @Autowired
    private SysDefectInfoService sysDefectInfoService;

    @Autowired
    private SysQcSamplingPlanDetailService planDetailService;

    @Override

    public Page<GQcLotPageRespVo> pageList(GQcLotPageReqVo req) {
        //料号、制程去拿对应的检验规则，检验计划
        List<GQcLotPageRespVo> pageRespVoList =
                gQcLotMapper.pageList((req.getCurrentPage() - 1) * req.getPageSize(), req);
        Page<GQcLotPageRespVo> page = new Page<>(req.getCurrentPage(), req.getPageSize());
        page.setTotal(pageRespVoList.size());
        page.setRecords(pageRespVoList);
        return page;
    }

    @Override
    public QualityInspectRespVo qualityInspect(String lotNo) {
        GQcLot gQcLot = this.baseMapper.
                selectOne(Wrappers.<GQcLot>lambdaQuery()
                        .eq(GQcLot::getQcLotno, lotNo)
                        .last("limit 1"));
        QualityInspectRespVo res = new QualityInspectRespVo();
        if (gQcLot == null) {
            return res;
        }
        res.setWorkOrder(gQcLot.getWorkOrder());
        //拿料号
        SysPart sysPart = sysPartMapper.selectById(gQcLot.getPartId());
        if (sysPart == null) {
            return res;
        }
        res.setPartNo(sysPart.getPartNo());
        res.setQcLotno(gQcLot.getQcLotno());
        res.setLotSize(gQcLot.getLotSize());
        res.setSamplingSize(gQcLot.getSamplingSize());
        //拿已抽数量

		QueryWrapper<GQcSn> wrapper = new QueryWrapper<>();
		wrapper.select("DISTINCT serial_number")
				.lambda()
				.eq(GQcSn::getQcLotno, lotNo);
		Long count = gQcSnService.count(wrapper);


		//Long count = gQcSnService.lambdaQuery().select(GQcSn::getSerialNumber).eq(GQcSn::getQcLotno, lotNo).list().stream().distinct().count();
        res.setQuantityDrawn(count.intValue());
        //拿大小项
        SysPartIqcVendorRuleEntity ruleServiceOne = sysPartIqcVendorRuleService.getOne(
                Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                        .eq(SysPartIqcVendorRuleEntity::getPartId, gQcLot.getPartId())
        );
        if (ruleServiceOne == null) {
            throw new BusinessException("该料号未配置检验计划大项");
        }
        // 一次性获取所有大项
        List<SysPartIqcTesttypeEntity> testtypeEntities = typeMapper.selectList(
                Wrappers.<SysPartIqcTesttypeEntity>lambdaQuery()
                        .eq(SysPartIqcTesttypeEntity::getRecid, ruleServiceOne.getRecid())
        );
        if (CollectionUtils.isEmpty(testtypeEntities)) {
            throw new BusinessException("该料号未配置检验计划大项");
        }
        List<Integer> itemTypeIds = testtypeEntities.stream()
                .map(SysPartIqcTesttypeEntity::getItemTypeId)
                .collect(Collectors.toList());
        // 批量查询大项名称
        Map<Integer, String> itemTypeMap = sysTestItemTypeMapper.selectByIds(itemTypeIds).stream()
                .collect(Collectors.toMap(SysTestItemType::getItemTypeId, SysTestItemType::getItemTypeName));

        // 一次性获取所有小项
        List<SysPartIqcTestitemEntity> sysPartIqcTestitemEntities = itemMapper.selectList(
                Wrappers.<SysPartIqcTestitemEntity>lambdaQuery()
                        .eq(SysPartIqcTestitemEntity::getRecid, ruleServiceOne.getRecid())
        );
        if (CollectionUtils.isEmpty(sysPartIqcTestitemEntities)) {
            throw new BusinessException("该料号未配置检验计划小项");
        }
        List<Integer> itemIds = sysPartIqcTestitemEntities.stream()
                .map(SysPartIqcTestitemEntity::getItemId)
                .collect(Collectors.toList());

        // 批量查询小项名称
        Map<Integer, String> itemMap = sysTestItemMapper.selectByIds(itemIds).stream()
                .collect(Collectors.toMap(SysTestItem::getItemId, SysTestItem::getItemName));

		Map<Integer, String> valueTypeMap = sysTestItemMapper.selectByIds(itemIds).stream()
				.collect(Collectors.toMap(SysTestItem::getItemId, SysTestItem::getHasValue));

        // 构建大项->小项映射
        Map<Integer, List<SysPartIqcTestitemEntity>> typeItemRelateMap = sysPartIqcTestitemEntities.stream()
                .collect(Collectors.groupingBy(SysPartIqcTestitemEntity::getItemTypeId));
        // 3. 组装返回结构（保留所有配置项）
        List<ItemTypeNameRespVo> typeVos = testtypeEntities.stream().map(e -> {
            ItemTypeNameRespVo typeVo = new ItemTypeNameRespVo();
            typeVo.setTypeName(itemTypeMap.get(e.getItemTypeId()));
            typeVo.setTypeId(e.getItemTypeId());
            // 初始化所有小项
            List<ItemNameRespVo> itemVos = Optional.ofNullable(typeItemRelateMap.get(e.getItemTypeId()))
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(item -> {
                        ItemNameRespVo itemVo = new ItemNameRespVo();
                        itemVo.setItemId(item.getItemId());
						itemVo.setUpperLimit(item.getUpperLimit());
						itemVo.setLowerLimit(item.getLowerLimit());
						itemVo.setStandard(item.getStandard());
                        itemVo.setItemName(itemMap.get(item.getItemId()));
						itemVo.setHasValue(valueTypeMap.get(item.getItemId()));
                        return itemVo; // 默认无值
                    })
                    .collect(Collectors.toList());
            typeVo.setItemVoList(itemVos);
            return typeVo;
        }).collect(Collectors.toList());
        res.setItemTypeList(typeVos);
        return res;
    }

    @Override
    public TypeAndItemRespVo getTypeItemBySn(TypeAndItemReqVo req) {
        // 1. 校验SN和检验批号
        GSnStatus gSnStatus = gSnStatusService.getById(req.getSerialNumber());
        if (gSnStatus == null) {
            throw new BusinessException("该sn码不存在");
        }

        GQcLot one = this.lambdaQuery().eq(GQcLot::getQcLotno, req.getQcLotno()).one();
        if (one == null) {
            throw new BusinessException("该检验批号不存在");
        }
        if (!gSnStatus.getQcNo().equals(one.getQcLotno())) {
            throw new BusinessException("该sn码不在当前检验批号下");
        }

        // 2. 获取检验计划配置（合并大项小项查询）
        SysPartIqcVendorRuleEntity ruleServiceOne = sysPartIqcVendorRuleService.getOne(
                Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                        .eq(SysPartIqcVendorRuleEntity::getPartId, gSnStatus.getPartId())
        );
        if (ruleServiceOne == null) {
            throw new BusinessException("该料号未配置检验计划大项");
        }
        // 一次性获取所有大项
        List<SysPartIqcTesttypeEntity> testtypeEntities = typeMapper.selectList(
                Wrappers.<SysPartIqcTesttypeEntity>lambdaQuery()
                        .eq(SysPartIqcTesttypeEntity::getRecid, ruleServiceOne.getRecid())
        );
        if (CollectionUtils.isEmpty(testtypeEntities)) {
            throw new BusinessException("该料号未配置检验计划大项");
        }
        List<Integer> itemTypeIds = testtypeEntities.stream()
                .map(SysPartIqcTesttypeEntity::getItemTypeId)
                .collect(Collectors.toList());

//        // 批量查询大项名称
        Map<Integer, String> itemTypeMap = sysTestItemTypeMapper.selectByIds(itemTypeIds).stream()
                .collect(Collectors.toMap(SysTestItemType::getItemTypeId, SysTestItemType::getItemTypeName));

        // 一次性获取所有小项
        List<SysPartIqcTestitemEntity> sysPartIqcTestitemEntities = itemMapper.selectList(
                Wrappers.<SysPartIqcTestitemEntity>lambdaQuery()
                        .eq(SysPartIqcTestitemEntity::getRecid, ruleServiceOne.getRecid())
        );
        if (CollectionUtils.isEmpty(sysPartIqcTestitemEntities)) {
            throw new BusinessException("该料号未配置检验计划小项");
        }
        List<Integer> itemIds = sysPartIqcTestitemEntities.stream()
                .map(SysPartIqcTestitemEntity::getItemId)
                .collect(Collectors.toList());

//        // 批量查询小项名称
        Map<Integer, String> itemMap = sysTestItemMapper.selectByIds(itemIds).stream()
                .collect(Collectors.toMap(SysTestItem::getItemId, SysTestItem::getItemName));

		Map<Integer, String> valueTypeMap = sysTestItemMapper.selectByIds(itemIds).stream()
				.collect(Collectors.toMap(SysTestItem::getItemId, SysTestItem::getHasValue));

        // 构建大项->小项映射
        Map<Integer, List<SysPartIqcTestitemEntity>> typeItemRelateMap = sysPartIqcTestitemEntities.stream()
                .collect(Collectors.groupingBy(SysPartIqcTestitemEntity::getItemTypeId));

        // 3. 组装返回结构（保留所有配置项）
        TypeAndItemRespVo res = new TypeAndItemRespVo();
        List<ItemTypeResultVo> typeVos = testtypeEntities.stream().map(e -> {
            ItemTypeResultVo typeVo = new ItemTypeResultVo();
           typeVo.setTypeName(itemTypeMap.get(e.getItemTypeId()));
            typeVo.setTypeId(e.getItemTypeId());

            // 初始化所有小项（即使无值）
            List<ItemResultVo> itemVos = Optional.ofNullable(typeItemRelateMap.get(e.getItemTypeId()))
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(item -> {
                        ItemResultVo itemVo = new ItemResultVo();
                        itemVo.setItemId(item.getItemId());
						itemVo.setUpperLimit(item.getUpperLimit());
						itemVo.setLowerLimit(item.getLowerLimit());
						itemVo.setStandard(item.getStandard());
                    	itemVo.setItemName(itemMap.get(item.getItemId()));
						itemVo.setHasValue(valueTypeMap.get(item.getItemId()));
                        return itemVo;
                    })
                    .collect(Collectors.toList());
            typeVo.setItemVoList(itemVos);
            return typeVo;
        }).collect(Collectors.toList());
        res.setItemTypeList(typeVos);
        // 4. 回显已填值
        this.inspectResultDetail(req, itemIds, res);
        return res;
    }

    private void inspectResultDetail(TypeAndItemReqVo req, List<Integer> itemIds, TypeAndItemRespVo res) {
        List<GQcSn> gQcSns = gQcSnService.lambdaQuery()
                .eq(GQcSn::getQcLotno, req.getQcLotno())
                .eq(GQcSn::getSerialNumber, req.getSerialNumber())
                .list();
        if (CollectionUtils.isNotEmpty(gQcSns)) {
            // 批量获取详情记录
            List<String> recIds = gQcSns.stream().map(GQcSn::getRecid).collect(Collectors.toList());
            Map<String, List<GSnTestitemDetail>> detailMap = itemDetailService.lambdaQuery()
                    .in(GSnTestitemDetail::getRecid, recIds)
                    .in(GSnTestitemDetail::getItemId, itemIds) // 只查询配置的小项
                    .list()
                    .stream()
                    .collect(Collectors.groupingBy(GSnTestitemDetail::getRecid));

            // 构建大项ID -> GQcSn映射
            Map<Integer, GQcSn> gQcSnMap = gQcSns.stream()
                    .collect(Collectors.toMap(GQcSn::getItemTypeId, Function.identity()));

            // 回显填值（不覆盖未填项）
            res.getItemTypeList().forEach(typeVo -> {
                GQcSn gQcSn = gQcSnMap.get(typeVo.getTypeId());
                if (gQcSn != null) {
                    typeVo.setId(gQcSn.getId());
                    List<GSnTestitemDetail> details = detailMap.getOrDefault(gQcSn.getRecid(), Collections.emptyList());
                    // 按小项ID映射详情值
                    Map<Integer, GSnTestitemDetail> detailValueMap = details.stream()
                            .collect(Collectors.toMap(GSnTestitemDetail::getItemId, Function.identity()));

                    typeVo.getItemVoList().forEach(itemVo -> {
                        GSnTestitemDetail detail = detailValueMap.get(itemVo.getItemId());
                        if (detail != null) {
//                            itemVo.setRecId(detail.getRecid());
                            itemVo.setItemValue(detail.getInspValue());
                            itemVo.setId(detail.getId());
                        }
                    });
                }
            });
        }

        // 5. 回显不良代码
        List<GQcSnDefectRel> rels = gqcSnDefectRelMapper.selectList(
                Wrappers.<GQcSnDefectRel>lambdaQuery()
                        .eq(GQcSnDefectRel::getQcLotno, req.getQcLotno()) // 修正为检验批号
                        .eq(GQcSnDefectRel::getSerialNumber, req.getSerialNumber())
        );
        if (!CollectionUtils.isEmpty(rels)) {
            // 直接关联查询缺陷信息
            List<Integer> defectIds = rels.stream().map(GQcSnDefectRel::getDefectId).collect(Collectors.toList());
            List<SysDefectInfoEntity> defectInfos = sysDefectInfoService.listByIds(defectIds);

            List<DefectRespVo> defectVos = defectInfos.stream().map(e -> {
                DefectRespVo vo = new DefectRespVo();
                vo.setDefectId(e.getId());
                vo.setDefectName(e.getDefectName());
                vo.setDefectLevel(e.getDefectLevel());
                vo.setDefectCode(e.getDefectCode());
                return vo;
            }).collect(Collectors.toList());
            res.setDefectVos(defectVos);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveTypeItemBySn(TypeAndItemSaveReqVo req) {
        List<ItemTypeVo> typeList = req.getItemTypeList();
        GQcLot gQcLot = this.baseMapper.
                selectOne(Wrappers.<GQcLot>lambdaQuery()
                        .eq(GQcLot::getQcLotno, req.getQcLotno())
                        .last("limit 1"));

        List<GQcSn> gQcSns = typeList.stream().map(e -> {
            //保存至g_qc_sn
            GQcSn gQcSn = new GQcSn();
            gQcSn.setQcLotno(req.getQcLotno());
            gQcSn.setPartId(gQcLot.getPartId());
            gQcSn.setWorkOrder(gQcLot.getWorkOrder());
			gQcSn.setQcResult(req.getIsOk());
            gQcSn.setSerialNumber(req.getSerialNumber());
            gQcSn.setInspTime(LocalDateTime.now());
            gQcSn.setInspEmpId(SecurityUtils.getUser().getId().intValue());
            gQcSn.setRecid(gQcLot.getQcLotno() + req.getSerialNumber() + e.getTypeId());
            gQcSn.setItemTypeId(e.getTypeId());
            gQcSn.setId(e.getId());
            return gQcSn;
        }).collect(Collectors.toList());
		String isOk = req.getIsOk();
		log.error("saveTypeItemBySn isok :" +isOk);
		if(null == gQcSns.get(0).getId()){
			if("0".equals(isOk)){
				gQcLotMapper.updatePassQty(req.getQcLotno());
			}else{
				gQcLotMapper.updateFailQty(req.getQcLotno());
			}
		}

        gQcSnService.saveOrUpdateBatch(gQcSns);
        // 小项放入g_sn_testitem_detail

        List<ItemVo> itemVos = req.getItemTypeList().stream().flatMap(e ->
                e.getItemVoList().stream().map(e1 -> {
                    ItemVo itemVo = new ItemVo();
                    itemVo.setItemId(e1.getItemId());
                    itemVo.setItemName(e1.getItemName());
                    itemVo.setItemValue(e1.getItemValue());
                    itemVo.setId(e1.getId());
                    itemVo.setRecId(gQcLot.getQcLotno() +  req.getSerialNumber() + e.getTypeId());
                    return itemVo;
                })).collect(Collectors.toList());

        List<GSnTestitemDetail> detailList = itemVos.stream().map(e -> {
                    GSnTestitemDetail detail = new GSnTestitemDetail();
                    detail.setItemId(e.getItemId());
                    detail.setRecid(e.getRecId());
                    detail.setInspValue(e.getItemValue());
                    detail.setId(e.getId());
                    return detail;
                }
        ).collect(Collectors.toList());
        itemDetailService.saveOrUpdateBatch(detailList);



        //sn对应不良记录在g_qc_sn_defect_rel
        if (CollectionUtils.isEmpty(req.getDefectVos())) {
            return;
        }
        List<GQcSnDefectRel> gQcSnDefectRelS =
                req.getDefectVos().stream().map(e1 -> {
                    GQcSnDefectRel gQcSnDefectRel = new GQcSnDefectRel();
                    gQcSnDefectRel.setDefectId(e1.getDefectId());
                    gQcSnDefectRel.setSerialNumber(req.getSerialNumber());
                    gQcSnDefectRel.setQcLotno(req.getQcLotno());
                    gQcSnDefectRel.setDefectId(e1.getDefectId());
                    gQcSnDefectRel.setDefectLevel(e1.getDefectLevel());
                    return gQcSnDefectRel;
                }).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(gQcSnDefectRelS)) {
            return;
        }
        gqcSnDefectRelMapper.delete(Wrappers.<GQcSnDefectRel>lambdaQuery()
                .eq(GQcSnDefectRel::getSerialNumber, req.getSerialNumber()));
        gqcSnDefectRelMapper.insert(gQcSnDefectRelS);
        //不良记录在g_sn_defect
        //获取当天最新流水号
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
        String endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
        int size = gSnDefectMapper.selectList(Wrappers.<GSnDefect>lambdaQuery().between(GSnDefect::getRecTime, startTime, endTime)).size();
        LocalDate now1 = LocalDate.now();
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyyMMdd");
        String format = dateTimeFormatter1.format(now1);
        String formattedNumber = String.format("%05d", size);
        String qcNo = format + formattedNumber;
        BigDecimal no = new BigDecimal(qcNo);
        //添加记录
        List<GSnDefect> list = new ArrayList<>();
        for (int i = 0; i < req.getDefectVos().size(); i++) {
            GSnDefect gSnDefect = new GSnDefect();
            //流水号生成
            gSnDefect.setRecid(no.add(BigDecimal.valueOf(i)).add(BigDecimal.ONE));
            gSnDefect.setSerialNumber(req.getSerialNumber());
            gSnDefect.setWorkOrder(gQcLot.getWorkOrder());
            gSnDefect.setPartId(gQcLot.getPartId());
            gSnDefect.setRecTime(LocalDateTime.now());
            gSnDefect.setDefectId(req.getDefectVos().get(i).getDefectId());
            gSnDefect.setDefectQty(1);
            list.add(gSnDefect);
        }
        gSnDefectMapper.delete(Wrappers.<GSnDefect>lambdaQuery()
                .eq(GSnDefect::getSerialNumber, req.getSerialNumber()));
        gSnDefectMapper.insert(list);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAcceptable(BatchInspectReqVo req) {
        //免检直接通过
       // GQcLot one = this.lambdaQuery().eq(GQcLot::getQcLotno, req.getLotNo()).last("limit 1").one();
		GQcLot gQcLot = gQcLotMapper.selectOne(Wrappers.lambdaQuery(GQcLot.class)
				.eq(GQcLot::getQcLotno, req.getLotNo())
				.last("LIMIT 1"));

        if (!gQcLot.getSamplingLevel().equals(InspectLevel.EXEMPT.getCode())) {
            //判断所有大项都完成检验了
            this.checkItemTypeComplete(req);

			QueryWrapper<GQcSn> wrapper = new QueryWrapper<>();
			wrapper.select("DISTINCT serial_number")
					.lambda()
					.eq(GQcSn::getQcLotno, req.getLotNo());
			//已经抽检的数量
			Long count = gQcSnService.count(wrapper);
			int size = gQcLot.getSamplingSize();
			if(count <size){
				throw new BusinessException("已检数量小于计划抽检数量！");
			}
        }
//        if (this.checkIsReturn(req)) {
//            throw new BusinessException("不满足允收标准，请检查！");
//        }
        // 走良品过站sjgo
        this.toSJGo(req);
        //抽验规则变更
        //this.changeRule(one, InspectEnum.PASS.getCode());
        //整个批次允收
        this.lambdaUpdate().eq(GQcLot::getQcLotno, req.getLotNo())
                .set(GQcLot::getQcResult, InspectEnum.PASS.getCode())
                .set(GQcLot::getEndTime, LocalDateTime.now()).update();
        //更新g_sn_status
        gSnStatusService.lambdaUpdate()
                .eq(GSnStatus::getQcNo, req.getLotNo())
                .set(GSnStatus::getQcResult, InspectEnum.PASS.getCode()).update();

    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchBatchReturn(BatchInspectReqVo req) {
        //判断所有大项都完成检验了
//        this.checkItemTypeComplete(req);
//        //判断是否符合批退标准
//        if (!this.checkIsReturn(req)) {
//            throw new BusinessException("不满足批退标准，请检查！");
//        }
        //抽验规则变更
       // GQcLot one = this.lambdaQuery().eq(GQcLot::getQcLotno, req.getLotNo()).last("limit 1").one();
       // this.changeRule(one, InspectEnum.REJECT.getCode());
        //整个批次批退
        this.lambdaUpdate().eq(GQcLot::getQcLotno, req.getLotNo())
                .set(GQcLot::getQcResult, InspectEnum.REJECT.getCode())
                .set(GQcLot::getEndTime, LocalDateTime.now()).update();
        //更新g_sn_status
        gSnStatusService.lambdaUpdate()
                .eq(GSnStatus::getQcNo, req.getLotNo())
                .set(GSnStatus::getQcResult, InspectEnum.REJECT.getCode()).update();

    }

    //大项允收
    @Override
    public void typeAcceptable(TypeInspectReqVo req) {
        this.checkNum(req);
        gQcSnService.lambdaUpdate()
                .eq(GQcSn::getItemTypeId, req.getTypeId())
                .eq(GQcSn::getQcLotno, req.getLotNo())
                .set(GQcSn::getQcResult, InspectEnum.PASS.getCode());

    }

    //大项批退
    @Override
    public void typeBatchReturn(TypeInspectReqVo req) {
        this.checkNum(req);
        gQcSnService.lambdaUpdate()
                .eq(GQcSn::getItemTypeId, req.getTypeId())
                .eq(GQcSn::getQcLotno, req.getLotNo())
                .set(GQcSn::getQcResult, InspectEnum.REJECT.getCode());

    }

    @Override
    public List<String> pullDown(String req) {
        return this.lambdaQuery()
                .like(GQcLot::getQcLotno, req).list()
                .stream().map(GQcLot::getQcLotno).distinct().collect(Collectors.toList());
    }

    @Override
    public List<String> pullDownSnByLotNo(String lotNo) {
        return Collections.emptyList();
    }

    /**
     * @return true -满足批退标准
     */
    private boolean checkIsReturn(BatchInspectReqVo req) {
        //检查g_qc_sn_defect_rel表各不良等级有多少个
        List<GQcSnDefectRel> rels = gqcSnDefectRelMapper.selectList(Wrappers.<GQcSnDefectRel>lambdaQuery()
                .eq(GQcSnDefectRel::getQcLotno, req.getLotNo()));
        Map<String, Integer> defectCountMap = rels.stream()
                .collect(Collectors.groupingBy(
                        GQcSnDefectRel::getDefectLevel,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                List::size
                        )
                ));
        //查检验批号绑定的检验计划
        GQcLot one = this.lambdaQuery().eq(GQcLot::getQcLotno, req.getLotNo()).one();
        SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                .eq(SysPartIqcVendorRuleEntity::getPartId, one.getPartId()).last("limit 1"));
        //得到抽验等级，批次数量得到标准
        String samplingLevel = one.getSamplingLevel();
        Integer size = one.getLotSize();
        List<SysQcSamplingPlanDetail> planDetails = planDetailService.lambdaQuery()
                .eq(SysQcSamplingPlanDetail::getSamplingId, ruleEntity.getSamplingId())
                .eq(SysQcSamplingPlanDetail::getSamplingLevel, samplingLevel)
                .list();
        SysQcSamplingPlanDetail detail1 = null;
        for (SysQcSamplingPlanDetail detail : planDetails) {
            if (size >= detail.getMinLotSize() && size <= detail.getMaxLotSize()) {
                //抽样数量比批次数大就全检
                detail1 = detail;//得到唯一计划
                break;
            }
        }
        if (detail1 == null) {
            throw new BusinessException("检验计划未配置正确");
        }
        if (CollectionUtils.isNotEmpty(planDetails)) {
            throw new BusinessException("没有给该物料绑定有效的抽验计划");
        }
        //判断
        if (defectCountMap.get(DefectLevelEnum.CRITICAL.getCode()) >= detail1.getCriticalRejectQty()) {
            //符合重缺
            return true;
        }
        if (defectCountMap.get(DefectLevelEnum.MAJOR.getCode()) >= detail1.getMajorRejectQty()) {
            //符合主缺
            return true;
        }
        if (defectCountMap.get(DefectLevelEnum.MINOR.getCode()) >= detail1.getMinorRejectQty()) {
            //符合次缺
            return true;
        }
        return false;

    }

    private void changeRule(GQcLot one, String code) {
        //找料号绑定的抽验规则
        SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                .eq(SysPartIqcVendorRuleEntity::getPartId, one.getPartId()).last("limit 1"));
        List<SysQcSamplingRuleDetail> ruleDetails = qcSamplingRuleDetailMapper.selectList(Wrappers.<SysQcSamplingRuleDetail>lambdaQuery()
                .eq(SysQcSamplingRuleDetail::getSamplingRuleId, ruleEntity.getSamplingRuleId())
                .eq(SysQcSamplingRuleDetail::getSamplingLevel, one.getSamplingLevel()));
        SysQcSamplingRuleDetail ruleDetail = null;
        if (code.equals(InspectEnum.PASS.getCode())) {
            List<SysQcSamplingRuleDetail> collect = ruleDetails.stream()
                    .filter(e -> e.getPassCnt() != null && e.getPassCnt() > 0)
                    .collect(Collectors.toList());
            ruleDetail = collect.get(0);
        } else if (code.equals(InspectEnum.REJECT.getCode())) {
            //批退
            List<SysQcSamplingRuleDetail> collect = ruleDetails.stream()
                    .filter(e -> e.getPassCnt() != null && e.getRejectCnt() > 0)
                    .collect(Collectors.toList());
            ruleDetail = collect.get(0);
        }
        if (ruleDetail == null) {
            throw new BusinessException("没有给该物料绑定有效的抽验计划");
        }
        long count = this.lambdaQuery()
                .eq(GQcLot::getPartId, one.getPartId())
                .orderByDesc(GQcLot::getEndTime)
                .last("limit " + ruleDetail.getContinueCnt())
                .list().stream()
                .filter(e -> e.getQcResult().equals(code))
                .count();
        if (count >= ruleDetail.getPassCnt() - 1) {//恰好是当前抽验等级加1，才会变更抽验规则
            //只更新该表的抽验等级
            this.lambdaUpdate().eq(GQcLot::getQcLotno, one.getQcLotno())
                    .set(GQcLot::getSamplingLevel, ruleDetail.getNextSamplingLevel()).update();
        }

    }

    private void checkNum(TypeInspectReqVo req) {
        //判断检验数量是否和检验计划数量相一致
        GQcLot gQcLot = this.lambdaQuery().eq(GQcLot::getQcLotno, req.getLotNo()).last("limit 1").one();
        SysPartIqcVendorRuleEntity ruleEntity = vendorRuleMapper.selectOne(Wrappers.<SysPartIqcVendorRuleEntity>lambdaQuery()
                .eq(SysPartIqcVendorRuleEntity::getPartId, gQcLot.getPartId()));
        Integer samplingId = ruleEntity.getSamplingId();
        List<SysQcSamplingPlanDetail> details = planDetailMapper.selectList(Wrappers.lambdaQuery(SysQcSamplingPlanDetail.class)
                .eq(SysQcSamplingPlanDetail::getSamplingId, samplingId));
        int sum = 0;
        Long count = gQcSnService.lambdaQuery()
                .eq(GQcSn::getItemTypeId, req.getTypeId())
                .eq(GQcSn::getQcLotno, req.getLotNo())
                .count();
        Integer size = gQcLot.getLotSize();
        for (SysQcSamplingPlanDetail detail : details) {
            if (size >= detail.getMinLotSize() && size <= detail.getMaxLotSize()) {
                //抽样数量比批次数大就全检
                sum = Math.min(size, detail.getSampleSize());
                break;
            }
        }
        if (count < sum) {
            throw new BusinessException("检验数量不足:" + sum);
        }
    }

    private void checkItemTypeComplete(BatchInspectReqVo req) {
        if (gQcSnService.lambdaQuery()
                .eq(GQcSn::getQcLotno, req.getLotNo()).list().stream()
                .anyMatch(e -> StringUtils.isBlank(e.getQcResult()))) {
            throw new BusinessException("所有大项未检验完成");
        }
    }

    private void toSJGo(BatchInspectReqVo req) {
        Map<String, Object> map = new HashMap<>();
        map.put("tterminalid", req.getTterminalid());
        map.put("temp", SecurityUtils.getUser().getUsername());
        map.put("tenantId", SecurityUtils.getUser().getTenantId());
        gQcSnService.lambdaQuery()
                .eq(GQcSn::getQcLotno, req.getLotNo()).list().stream()
                .map(GQcSn::getSerialNumber).distinct().forEach(serialNumber -> {
                    map.put("tsn", serialNumber);
                    remoteService.sjGo(new JSONObject(map));
                });
    }
}
