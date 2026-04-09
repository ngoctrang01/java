package cn.populartech.popular.mom.service.materials.impl;


import cn.populartech.popular.common.core.util.R;

import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.dto.materials.feeder.*;
import cn.populartech.popular.mom.entity.SysFeeder;
import cn.populartech.popular.mom.entity.SysFeederHt;
import cn.populartech.popular.mom.entity.SysFeederType;
import cn.populartech.popular.mom.enums.EnableEnum;
import cn.populartech.popular.mom.enums.materials.FeederStatusEnum;
import cn.populartech.popular.mom.mapper.SysFeederHtMapper;
import cn.populartech.popular.mom.mapper.SysFeederMapper;
import cn.populartech.popular.mom.mapper.SysFeederTypeMapper;
import cn.populartech.popular.mom.mapper.materials.MaterialCommonMapper;
import cn.populartech.popular.mom.service.materials.FeederService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.populartech.popular.mom.enums.materials.FeederStatusEnum.I;
import static cn.populartech.popular.mom.enums.materials.FeederStatusEnum.C;
import static cn.populartech.popular.mom.enums.materials.FeederStatusEnum.M;
import static cn.populartech.popular.mom.enums.materials.FeederStatusEnum.P;


@Service
@Slf4j
public class FeederServiceImpl implements FeederService {

    @Autowired
    private MaterialCommonMapper materialCommonMapper;
    @Autowired
    private SysFeederHtMapper feederHtMapper;
    @Autowired
    private SysFeederMapper feederMapper;
    @Autowired
    private SysFeederTypeMapper feederTypeMapper;

    @Override
    public R<List<FeederInfoResp>> getFeederInfo(FeederQueryReq req) {
        List<FeederInfoResp> resp = materialCommonMapper.getFeederInfo(req);
        if (CollectionUtils.isEmpty(resp)) {
            return R.ok();
        }
        for (FeederInfoResp feederInfoResp : resp) {
            feederInfoResp.setFeederStatusDesc(FeederStatusEnum.getFeederStatusDesc(feederInfoResp.getFeederStatus()));
        }
        return R.ok(resp);
    }

    @Override
    public R<List<FeederInfoResp>> queryFeederInfo(FeederListReq req) {
        return null;
    }

    @Override
    public R<List<FeederInfoResp>> getFeederMaintainInfo(FeederMaintainQueryReq req) {
        List<FeederInfoResp> resp = materialCommonMapper.getFeederMaintainInfo(req);
        if (CollectionUtils.isEmpty(resp)) {
            return R.ok();
        }
        for (FeederInfoResp feederInfoResp : resp) {
            LambdaQueryWrapper<SysFeederHt> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(SysFeederHt::getFeederNo, feederInfoResp.getFeederNo());
            queryWrapper.eq(SysFeederHt::getFeederStatus, FeederStatusEnum.M.getCode());
            Long count = feederHtMapper.selectCount(queryWrapper);
            feederInfoResp.setMaintainCount(String.valueOf(count));
            feederInfoResp.setFeederStatusDesc(FeederStatusEnum.getFeederStatusDesc(feederInfoResp.getFeederStatus()));
        }
        return R.ok(resp);
    }

    @Override
    @Transactional
    public R<List<FeederInfoResp>> feederProcess(FeederProcessReq req) {

        List<SysFeeder> feeders = null;
        if (CollectionUtils.isNotEmpty(req.getFeederId())) {
            feeders = feederMapper.selectBatchIds(req.getFeederId());
        } else if (CollectionUtils.isNotEmpty(req.getFeederNo())) {
            LambdaQueryWrapper<SysFeeder> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(SysFeeder::getEnabled, EnableEnum.Y.getCode());
            queryWrapper.in(SysFeeder::getFeederNo, req.getFeederNo());
            feeders = feederMapper.selectList(queryWrapper);
        }
        if (CollectionUtils.isEmpty(feeders)) {
            log.info("feeder's collection is empty");
            return R.failed("飞达不存在，请检查编号");
        }
        //状态校验
        String validMsg = this.processValid(req, feeders);
        if (StringUtils.isNotBlank(validMsg)) {
            return R.failed(validMsg);
        }
        PopularUser user = SecurityUtils.getUser();
        for (SysFeeder feeder : feeders) {
            SysFeederHt feederHt = new SysFeederHt();
            BeanUtils.copyProperties(feeder, feederHt);
            feederHtMapper.insert(feederHt);
            feeder.setFeederStatus(req.getStatus());
            feeder.setFeederDesc(req.getDesc());
            feeder.setUpdateUserid(user.getId().intValue());
            feeder.setUpdateTime(LocalDateTime.now());
            if (P.getCode().equals(req.getStatus())) {
                feeder.setUsedCount(feeder.getUsedCount() + 1);
            } else if (FeederStatusEnum.M.getCode().equals(req.getStatus())) {
                feeder.setLastMaintainTime(LocalDateTime.now());
            }
            feederMapper.updateById(feeder);
        }
        return R.ok(buildFeederInfoResp(feeders));
    }

    private String processValid(FeederProcessReq req, List<SysFeeder> feeders) {
        FeederStatusEnum statusEnum = FeederStatusEnum.getStatusEnum(req.getStatus());
        if (Objects.isNull(statusEnum)) {
            return "error status";
        }
        //领用状态校验：只有在库状态可以领用
        //归还状态校验：只有领用状态和清洗状态允许归还
        //清洗状态校验：不是在库的都能清洗
        if (P.equals(statusEnum)) {
            if (!statusValid(feeders, I, FeederStatusEnum.R)) {
//                return "I status error";
                return "当前状态不可领用：" + FeederStatusEnum.getFeederStatusDesc(feeders.get(0).getFeederStatus());
            }
        } else if (FeederStatusEnum.R.equals(statusEnum)) {
            if (!statusValid(feeders, P, C, M)) {
//                return "R status error";
                return "当前状态不可归还：" + FeederStatusEnum.getFeederStatusDesc(feeders.get(0).getFeederStatus());
            }
        } else if (C.equals(statusEnum)) {
            if (statusUnValid(feeders, I)) {
//                return "C status error";
                return "当前状态不可清洗：" + FeederStatusEnum.getFeederStatusDesc(feeders.get(0).getFeederStatus());
            }
        }
        return null;
    }

    private boolean statusValid(List<SysFeeder> feeders, FeederStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(feeders)) {
            log.info("feeder empty");
            return false;
        }
        List<String> codes = Arrays.stream(statusEnum).map(FeederStatusEnum::getCode).collect(Collectors.toList());
        for (SysFeeder feeder : feeders) {
            if (!codes.contains(feeder.getFeederStatus())) {
                log.info("feeder({}) status is {}", feeder.getFeederNo(), feeder.getFeederStatus());
                return false;
            }
        }
        return true;
    }

    private boolean statusUnValid(List<SysFeeder> feeders, FeederStatusEnum... statusEnum) {
        if (CollectionUtils.isEmpty(feeders)) {
            log.info("feeders empty");
            return true;
        }
        List<String> codes = Arrays.stream(statusEnum).map(FeederStatusEnum::getCode).collect(Collectors.toList());
        for (SysFeeder feeder : feeders) {
            if (codes.contains(feeder.getFeederStatus())) {
                log.info("feeders({}) status is {}", feeder.getFeederNo(), feeder.getFeederStatus());
                return true;
            }
        }
        return false;
    }

    private List<FeederInfoResp> buildFeederInfoResp(List<SysFeeder> feeders) {
        FeederQueryReq req = new FeederQueryReq();
        List<String> feederNo = feeders.stream().map(SysFeeder::getFeederNo).collect(Collectors.toList());
        req.setFeederNo(feederNo);
        return this.getFeederInfo(req).getData();
    }

    @Override
    public R<List<FeederTypeResp>> feederTypeList() {
        LambdaQueryWrapper<SysFeederType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysFeederType::getEnabled, EnableEnum.Y.getCode());
        List<SysFeederType> feederTypes = feederTypeMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(feederTypes)) {
            return R.ok();
        }
        List<FeederTypeResp> resp = new ArrayList<>();
        for (SysFeederType feederType : feederTypes) {
            FeederTypeResp tmp = new FeederTypeResp();
            tmp.setFeederType(feederType.getFeederType());
            tmp.setFeederTypeId(feederType.getFeederTypeId());
            tmp.setFeederTypeDesc(feederType.getFeederTypeDesc());
            resp.add(tmp);
        }
        return R.ok(resp);
    }

}
